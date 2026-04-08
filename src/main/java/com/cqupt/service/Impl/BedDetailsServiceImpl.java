package com.cqupt.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cqupt.dto.BedDetailsDTO;
import com.cqupt.dto.ExchangeDTO;
import com.cqupt.mapper.BedDetailsMapper;
import com.cqupt.mapper.BedMapper;
import com.cqupt.mapper.CustomerMapper;
import com.cqupt.pojo.Bed;
import com.cqupt.pojo.BedDetails;
import com.cqupt.pojo.Customer;
import com.cqupt.service.BedDetailsService;
import com.cqupt.utils.ResultVo;
import com.cqupt.vo.BedDetailsVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

/**
 * @Author Esther
 * @Date $2025/6/24 $15:24
 * @Version 1.0
 * @注释
 */


@Service
public class BedDetailsServiceImpl extends ServiceImpl<BedDetailsMapper, BedDetails> implements BedDetailsService {

    @Autowired
    private BedDetailsMapper bedDetailsMapper;

    @Autowired
    private BedMapper bedMapper;

    @Autowired
    private CustomerMapper customerMapper;

    @Override
    public ResultVo<Page<BedDetailsVo>> listBedDetailsVoPage(BedDetailsDTO bedDetailsDTO) throws Exception {
        Page<BedDetailsVo> page = new Page<>(bedDetailsDTO.getPageSize(), 6);
        bedDetailsMapper.selectBedDetailsVo(page, bedDetailsDTO);
        return ResultVo.ok(page);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public ResultVo exchangeBed(ExchangeDTO exchangeDTO) throws Exception {
        // 查询床位是否可用
        QueryWrapper qw = new QueryWrapper();
        Bed bed = bedMapper.selectById(exchangeDTO.getOldBedId());
        if (bed.getBedStatus() != 1) {
            return ResultVo.fail("该床位已有人");
        }

        // ①修改客户旧床位详情信息：is_deleted为1 床位只有结束时间为当前日期
        BedDetails bedDetails = new BedDetails();
        bedDetails.setId(exchangeDTO.getId());//获取旧床位的Id
        bedDetails.setIsDeleted(1);// 将旧床的is_deleter属性设置为1，隐藏
        bedDetails.setEndDate(new Date());// 设置结束的时间为当前时间
        int row1 = bedDetailsMapper.updateById(bedDetails);// 修改旧床的记录
        //3.添加新的床位记录(beddetails)
        BedDetails newBedDetails = new BedDetails();// 不用管id. id是平键自增
        newBedDetails.setIsDeleted(0); // 新的床的is_deleted属性设置为0，显示
        newBedDetails.setCustomerId(exchangeDTO.getCustomerId());// 设置新的床的顾客id
        newBedDetails.setBedId(exchangeDTO.getNewBedId());// 设置新的床的床位id
        newBedDetails.setStartDate(new Date());// 设置新的床的开始时间为当前时间
        newBedDetails.setEndDate(exchangeDTO.getEndDate());// 设置新的床的结束日期
        newBedDetails.setBedDetails(exchangeDTO.getBuildingNo() + "#" + bed.getBedNo());//606#1001
        int row2 = bedDetailsMapper.insert(newBedDetails);
        //4.修改床位的状态为空闲(bed)，bed_status=1
        Bed oldBed = new Bed();
        oldBed.setId(exchangeDTO.getOldBedId());
        oldBed.setBedStatus(1);
        int row3 = bedMapper.updateById(oldBed);
        //5.设置新床位为有人的状态(bed)，bed_status=2
        Bed newBed = new Bed();
        newBed.setId(exchangeDTO.getNewBedId());
        newBed.setBedStatus(2);
        int row4 = bedMapper.updateById(newBed);
        //6.修改客户的床位信息(customer),新的房间号 新床位号 楼号
        Customer customer = new Customer();
        customer.setId(exchangeDTO.getCustomerId());
        customer.setBedId(exchangeDTO.getNewBedId());
        customer.setBuildingNo(exchangeDTO.getBuildingNo());
        customer.setRoomNo(exchangeDTO.getNewRoomNo());

        int row5 = customerMapper.updateById(customer);
        if (row1 > 0 && row2 > 0 && row3 > 0 && row4 > 0 && row5 > 0) {
            return ResultVo.ok("换房成功");
        }
        return ResultVo.fail("换房失败");
    }
}