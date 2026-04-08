package com.cqupt.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cqupt.dto.BedDetailsDTO;
import com.cqupt.pojo.Bed;
import com.cqupt.pojo.BedDetails;
import com.cqupt.vo.BedDetailsVo;
import com.cqupt.vo.CwsyBedVo;
import org.apache.ibatis.annotations.Param;

/**
 * @Author Esther
 * @Date $2025/6/24 $15:00
 * @Version 1.0
 * @注释
 */

public interface BedDetailsMapper extends BaseMapper<BedDetails> {
    //分页查询
    Page<BedDetailsVo> selectBedDetailsVo(@Param("page") Page<BedDetailsVo> page,
                                          @Param("bedDetailsDTO") BedDetailsDTO bedDetailsDTO);
}