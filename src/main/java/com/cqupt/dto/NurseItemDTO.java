package com.cqupt.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @Author Esther
 * @Date $2025/6/23 $15:26
 * @Version 1.0
 * @注释
 */

@Data
@EqualsAndHashCode(callSuper = false)
@ApiModel(value = "NurseItemDTO-护理项目查询条件", description = "护理项目数据传输对象")
public class NurseItemDTO {

    @ApiModelProperty(value = "状态 1:启用; 2:停用")
    private Integer status;

    @ApiModelProperty(value = "页码")
    private Integer pageSize;

    @ApiModelProperty(value = "名称")
    private String itemName;
}