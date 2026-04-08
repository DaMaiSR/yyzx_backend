package com.cqupt.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cqupt.dto.NurseRecordDTO;
import com.cqupt.pojo.NurseRecord;
import com.cqupt.utils.ResultVo;
import com.cqupt.vo.NurseRecordsVo;

/**
 * @Author Esther
 * @Date $2025/6/30 $08:48
 * @Version 1.0
 * @注释
 */

public interface NurseRecordService extends IService<NurseRecord> {
    ResultVo addNurseRecord(NurseRecord nurseRecord) throws Exception;
    ResultVo<Page<NurseRecordsVo>> queryNurseRecordsVo(NurseRecordDTO nurseRecordDTO) throws Exception;
}
