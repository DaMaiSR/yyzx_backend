package com.cqupt.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * @Author Esther
 * @Date $2025/6/23 $15:29
 * @Version 1.0
 * @注释
 */


@Data
@EqualsAndHashCode(callSuper = false)
@ApiModel(value = "NurseRecordDTO-客户护理记录查询条件", description = "护理记录数据传输对象")
public class NurseRecordDTO {

    @ApiModelProperty(value = "客户编号")
    private Integer customerId;

    @ApiModelProperty(value = "页码")
    private Integer pageSize;
}