package com.cqupt.service.Impl;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cqupt.dto.KhxxDTO;
import com.cqupt.mapper.BedDetailsMapper;
import com.cqupt.mapper.BedMapper;
import com.cqupt.mapper.CustomerMapper;
import com.cqupt.pojo.Bed;
import com.cqupt.pojo.BedDetails;
import com.cqupt.pojo.Customer;
import com.cqupt.service.CustomerService;
import com.cqupt.utils.ResultVo;
import com.cqupt.vo.KhxxCustomerVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @Author Esther
 * @Date $2025/6/26 $10:21
 * @Version 1.0
 * @注释
 */


@Service
public class CustomerServiceImpl extends ServiceImpl<CustomerMapper, Customer> implements CustomerService {

    @Autowired
    private BedDetailsMapper bedDetailsMapper;

    @Autowired
    private CustomerMapper customerMapper;

    @Autowired
    private BedMapper bedMapper;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public ResultVo addCustomer(Customer customer) throws Exception {

        // 1、查询床位是否可用 bed
        Bed bed = bedMapper.selectById(customer.getBedId());
        if (bed.getBedStatus() != 1) {
            return ResultVo.fail("该床位已使用");
        }
        // 2、生成客户信息 customer
        customer.setIsDeleted(0);
        customer.setUserId(-1);
        int row1 = customerMapper.insert(customer);
        // 3、生成入住详细信息 bedDetails
        BedDetails bedDetails = new BedDetails();
        bedDetails.setBedId(customer.getBedId());//设置床位ID
        bedDetails.setIsDeleted(0);//设置显示
        bedDetails.setCustomerId(customer.getId());//顾客Id
        bedDetails.setStartDate(customer.getCheckinDate());//入住时间
        bedDetails.setEndDate(customer.getExpirationDate());//退住时间
        bedDetails.setBedDetails(customer.getBuildingNo() + "#" + customer.getRoomNo());  // 床位详情
        int row2 = bedDetailsMapper.insert(bedDetails);  // 插入床位详情记录

        // 4、修改床位状态 bed
        Bed bed1 = new Bed();
        bed1.setId(customer.getBedId());
        bed1.setBedStatus(2);
        int row3 = bedMapper.updateById(bed1);

        // 5、判断是否入住成功
        if (row1 > 0 && row2 > 0 && row3 > 0) {
            return ResultVo.ok("入住成功");
        }
        throw new Exception("入住失败");

    }

    @Override
    public ResultVo<Page<KhxxCustomerVo>> khxxFindCustomer(KhxxDTO khxxDTO) throws Exception {
        Page<KhxxCustomerVo> page = new Page<>(khxxDTO.getPageSize(),6); // 第一参数为当前有人，第二个参数为页包含多少数据
        customerMapper.selectPageVo(page,khxxDTO.getCustomerName(),khxxDTO.getManType(),khxxDTO.getUserId());
        return ResultVo.ok(page);

    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public ResultVo removeCustomer(Integer id, Integer bedId) throws Exception {
        // 修改用户is_deleted=1 不显示 成为历史老人
        Customer customer = new Customer();
        customer.setId(id);
        customer.setIsDeleted(1);
        int row1 = customerMapper.updateById(customer);

        // 修改床位为空闲 1
        Bed bed = new Bed();
        bed.setId(bedId);
        bed.setBedStatus(1);
        int row2 = bedMapper.updateById(bed);

        // 修改床位详细信息为is_deleted=1 不显示（可能会有多个床位信息，只修改is_deleted为0的） 成为历史信息
        BedDetails bedDetails = new BedDetails();
        bedDetails.setIsDeleted(1);
        UpdateWrapper<BedDetails> uw = new UpdateWrapper<>();
        uw.eq("customer_id", id);
        uw.eq("bed_id", bedId);
        uw.eq("is_deleted", 0);
        int row3 = bedDetailsMapper.update(bedDetails, uw);
        if (!(row1 > 0 && row2 > 0 && row3 > 0)) {
            throw new Exception("删除失败");
        }
        return ResultVo.ok("删除成功");
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public ResultVo editCustomer(Customer customer) throws Exception{
        // 编辑客户信息
        int row1 = customerMapper.updateById(customer);

        // 如果合同到期时间发生改变，更新用户01当前生效的床位信息的退住时间为改变的合同日期
        if (customer.getExpirationDate() != null) {
            BedDetails bedDetails = new BedDetails();
            bedDetails.setEndDate(customer.getExpirationDate());

            UpdateWrapper uw = new UpdateWrapper();
            uw.eq("customer_id", customer.getId());
            uw.eq("is_deleted", 0);
            int row2 = bedDetailsMapper.update(bedDetails, uw);

            if (!(row1 > 0 && row2 > 0)) {
                throw new Exception("编辑失败");
            }
        }
        return ResultVo.ok("编辑成功");
    }
}