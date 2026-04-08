package com.cqupt.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cqupt.pojo.Bed;
import com.cqupt.vo.CwsyBedVo;

/**
 * @Author Esther
 * @Date $2025/6/24 $08:35
 * @Version 1.0
 * @注释
 */

public interface BedMapper extends BaseMapper<Bed> {
    CwsyBedVo selectBedCount();
}
