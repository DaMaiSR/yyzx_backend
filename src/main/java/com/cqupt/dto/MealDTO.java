package com.cqupt.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @Author Esther
 * @Date $2025/6/23 $15:52
 * @Version 1.0
 * @注释
 */


@Data
@EqualsAndHashCode(callSuper = false)
@ApiModel(value = "MealDTO-食谱日历查询条件", description = "")
public class MealDTO {

    @ApiModelProperty(value = "食谱编号")
    private Integer mealId;

    @ApiModelProperty(value = "星期")
    private String weekDay;

    @ApiModelProperty(value = "页码")
    private Integer pageSize;

    @ApiModelProperty(value = "餐饮类型（1:早餐; 2:午餐; 3:晚餐）")
    private Integer mealType;

}
