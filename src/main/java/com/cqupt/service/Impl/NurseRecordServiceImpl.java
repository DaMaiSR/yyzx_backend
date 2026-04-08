package com.cqupt.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cqupt.dto.NurseRecordDTO;
import com.cqupt.mapper.CustomerNurseItemMapper;
import com.cqupt.mapper.NurseRecordMapper;
import com.cqupt.pojo.CustomerNurseItem;
import com.cqupt.pojo.NurseRecord;
import com.cqupt.service.NurseRecordService;
import com.cqupt.utils.ResultVo;
import com.cqupt.vo.NurseRecordsVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @Author Esther
 * @Date $2025/6/30 $09:08
 * @Version 1.0
 * @注释
 */

@Service
public class NurseRecordServiceImpl extends ServiceImpl<NurseRecordMapper, NurseRecord> implements NurseRecordService {

    @Autowired
    private NurseRecordMapper nurseRecordMapper;

    @Autowired
    private CustomerNurseItemMapper customerNurseItemMapper;

    @Override
    public ResultVo addNurseRecord(NurseRecord nurseRecord) throws Exception {
        // 生成护理记录
        nurseRecord.setIsDeleted(0);    // 默认生效
        boolean temp = save(nurseRecord);
        // 查询当前用户的护理项目数量
        QueryWrapper qw = new QueryWrapper();
        qw.eq("custormer_id", nurseRecord.getCustomerId());
        qw.eq("item_id", nurseRecord.getItemId());
        qw.eq("is_deleted", 0);
        CustomerNurseItem customerNurseItem = customerNurseItemMapper.selectOne(qw);
        // 修改用户护理项目数量
        UpdateWrapper<CustomerNurseItem> uw = new UpdateWrapper<>();
        uw.set("nurse_number", customerNurseItem.getNurseNumber() - nurseRecord.getNursingCount());
        uw.eq("custormer_id", nurseRecord.getCustomerId());
        uw.eq("item_id", nurseRecord.getItemId());
        uw.eq("is_deleted", 0);
        int row = customerNurseItemMapper.update(null, uw);
        if (!(temp && row > 0)) {
            return ResultVo.ok("护理记录生成失败");
        }
        throw new Exception("护理记录生成成功");
    }

    @Override
    public ResultVo<Page<NurseRecordsVo>> queryNurseRecordsVo(NurseRecordDTO nurseRecordDTO) throws Exception {
        Page<NurseRecordsVo> page = new Page<>(nurseRecordDTO.getPageSize(), 6);
        nurseRecordMapper.selectNurseRecordsVo(page, nurseRecordDTO.getCustomerId());
        return ResultVo.ok(page);
    }
}