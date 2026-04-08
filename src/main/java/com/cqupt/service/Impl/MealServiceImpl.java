package com.cqupt.service.Impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cqupt.dto.MealDTO;
import com.cqupt.mapper.MealMapper;
import com.cqupt.pojo.Meal;
import com.cqupt.service.MealService;
import com.cqupt.utils.ResultVo;
import com.cqupt.vo.MealVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author Esther
 * @Date $2025/6/25 $16:20
 * @Version 1.0
 * @注释
 */


@Service
public class MealServiceImpl extends ServiceImpl<MealMapper, Meal> implements MealService {

    @Autowired
    private MealMapper mealMapper;

    @Override
    public ResultVo<Page<MealVo>> listMealVoPage(MealDTO mealDTO) throws Exception {
        // 暂时不使用分页，直接查询所有数据
        System.out.println("查询参数 - weekDay: " + mealDTO.getWeekDay() + ", mealType: " + mealDTO.getMealType());
        // 传递正常参数
        List<MealVo> list = mealMapper.selectMealVoList(mealDTO.getWeekDay(), mealDTO.getMealType());
        System.out.println("查询结果数量: " + (list != null ? list.size() : "null"));
        if (list != null && !list.isEmpty()) {
            System.out.println("第一条记录: " + list.get(0));
        }
        Page<MealVo> page = new Page<>(1, 10);
        page.setRecords(list != null ? list : new ArrayList<>());
        page.setTotal(list != null ? list.size() : 0);
        return ResultVo.ok(page);
    }
}