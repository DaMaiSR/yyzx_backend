package com.cqupt.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.models.auth.In;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * @Author Esther
 * @Date $2025/6/23 $14:49
 * @Version 1.0
 * @注释
 */

@Data
@EqualsAndHashCode(callSuper = false)
@ApiModel(value = "ExchangeDTO-床位调换参数", description = "客户信息数据传输对象")
public class ExchangeDTO {
    @ApiModelProperty(value = "床位详情编号")
    private Integer id;

    @ApiModelProperty(value = "客户编号")
    private Integer customerId;

    @ApiModelProperty(value = "新楼号")
    private String buildingNo;

    @ApiModelProperty(value = "新房间号")
    private String newRoomNo;

    @ApiModelProperty(value = "新床位编号")
    private Integer newBedId;

    @ApiModelProperty(value = "旧床位编号")
    private Integer oldBedId;

    @ApiModelProperty(value = "床位使用结束时间")
    private Date endDate;

}
