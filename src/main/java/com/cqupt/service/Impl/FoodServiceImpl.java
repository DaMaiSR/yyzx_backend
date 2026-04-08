package com.cqupt.service.Impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cqupt.mapper.FoodMapper;
import com.cqupt.pojo.Food;
import com.cqupt.service.FoodService;
import org.springframework.stereotype.Service;
/**
 * @Author Esther
 * @Date $2025/6/26 $09:12
 * @Version 1.0
 * @注释
 */


@Service
public class FoodServiceImpl extends ServiceImpl<FoodMapper, Food> implements FoodService {

}