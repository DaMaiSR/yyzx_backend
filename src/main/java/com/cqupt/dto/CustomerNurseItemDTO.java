package com.cqupt.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @Author Esther
 * @Date $2025/6/23 $14:47
 * @Version 1.0
 * @注释
 */

@Data
@EqualsAndHashCode(callSuper = false)
@ApiModel(value="CustomerNurseItemDTO-顾客护理项目查询条件", description="")
public class CustomerNurseItemDTO {
    @ApiModelProperty(value = "客户编号")
    private Integer customerId;
    @ApiModelProperty(value = "页码")
    private Integer pageSize;
}