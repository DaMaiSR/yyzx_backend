package com.cqupt.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * @Author Esther
 * @Date $2025/6/23 $14:23
 * @Version 1.0
 * @注释
 */

@Data
@EqualsAndHashCode(callSuper = false)
@ApiModel(value="BedDetailsDTO-床位管理查询条件", description="")
public class BedDetailsDTO {
    @ApiModelProperty(value = "客户姓名")
    private String customerName;
    @ApiModelProperty(value = "页码")
    private Integer pageSize;
    @ApiModelProperty(value = "查询类型 0-生效床位信息 1-失效床位信息(历史记录)")
    private Integer isDeleted;
    @ApiModelProperty(value = "开始时间")
    private Date startDate;
    @ApiModelProperty(value = "结束时间")
    private Date endDate;
}
