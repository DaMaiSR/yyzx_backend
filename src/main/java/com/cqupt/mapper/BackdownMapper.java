package com.cqupt.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cqupt.pojo.Backdown;
import com.cqupt.vo.BackdownVo;
import com.cqupt.vo.NurseRecordsVo;
import org.apache.ibatis.annotations.Param;

/**
 * @Author Esther
 * @Date $2025/6/30 $11:23
 * @Version 1.0
 * @注释
 */
public interface BackdownMapper extends BaseMapper<Backdown> {
    Page<BackdownVo> selectBackdownVo(@Param("page") Page<BackdownVo> page,
                                      @Param("userId") Integer userId);
}
