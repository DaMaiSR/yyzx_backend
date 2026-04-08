package com.cqupt.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @Author Esther
 * @Date $2025/6/23 $14:48
 * @Version 1.0
 * @注释
 */

@Data
@EqualsAndHashCode(callSuper = false)
@ApiModel(value = "KhxxDTO-客户信息查询条件", description = "")
public class KhxxDTO {

    @ApiModelProperty(value = "客户姓名")
    private String customerName;

//    @ApiModelProperty(value = "客户编号")
//    private Integer UserId;

    @ApiModelProperty(value = "页码")
    private Integer pageSize;

    @ApiModelProperty(value = "老人的类型 1-自理老人 2-护理老人 3-无管家")
    private Integer manType;

    @ApiModelProperty(value = "系统健康管家（护工）")
    private Integer UserId;

}
