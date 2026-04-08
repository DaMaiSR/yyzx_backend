package com.cqupt.controller;

import com.cqupt.pojo.Food;
import com.cqupt.service.FoodService;
import com.cqupt.utils.ResultVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @Author Esther
 * @Date $2025/6/26 $09:55
 * @Version 1.0
 * @注释
 */


@RestController
@RequestMapping("/food")
@CrossOrigin
@Api(tags = "食品管理")
public class FoodController {

    @Autowired
    private FoodService foodService;

    @GetMapping("/ListFood")
    @ApiOperation("查询所有食品列表")
    public ResultVo<List<Food>> listFood() {
        return ResultVo.ok(foodService.list());
    }
}




