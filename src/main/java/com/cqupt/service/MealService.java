package com.cqupt.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cqupt.dto.MealDTO;
import com.cqupt.pojo.Meal;
import com.cqupt.utils.ResultVo;
import com.cqupt.vo.MealVo;

import java.util.List;

/**
 * @Author Esther
 * @Date $2025/6/25 $16:19
 * @Version 1.0
 * @注释
 */
public interface MealService extends IService<Meal> {
    ResultVo<Page<MealVo>> listMealVoPage(MealDTO mealDTO) throws Exception;
}
