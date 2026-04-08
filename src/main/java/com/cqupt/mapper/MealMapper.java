package com.cqupt.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cqupt.pojo.Meal;
import com.cqupt.vo.MealVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @Author Esther
 * @Date $2025/6/25 $16:06
 * @Version 1.0
 * @注释
 */

public interface MealMapper extends BaseMapper<Meal> {
    List<MealVo> selectMealVo(@Param("page") Page<MealVo> page,
                              @Param("weekDay") String weekDay,
                              @Param("mealType") Integer mealType) throws Exception;

    List<MealVo> selectMealVoList(@Param("weekDay") String weekDay,
                                  @Param("mealType") Integer mealType) throws Exception;
}