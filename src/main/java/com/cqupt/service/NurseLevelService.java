package com.cqupt.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cqupt.pojo.NurseLevel;

import com.cqupt.utils.ResultVo;

/**
 * @Author Esther
 * @Date $2025/6/28 $10:37
 * @Version 1.0
 * @注释
 */

public interface NurseLevelService extends IService<NurseLevel> {
    ResultVo addNurseLevel(NurseLevel nurseLevel) throws Exception;

    ResultVo updateNurseLevel(NurseLevel nurseLevel) throws Exception;

    ResultVo delNurseLevel(Integer id) throws Exception;

//    ResultVo  save(NurseLevelItem nurseLevelItem) throws Exception;
}
