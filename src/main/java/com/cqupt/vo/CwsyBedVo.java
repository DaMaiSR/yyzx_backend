package com.cqupt.vo;

import com.cqupt.pojo.Room;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.List;

/**
 * @Author Esther
 * @Date $2025/6/23 $09:00
 * @Version 1.0
 * @注释
 */

@Data
@EqualsAndHashCode(callSuper = false)
@ApiModel(value = "CwsyBedVo对象", description = "床位使用")
public class CwsyBedVo implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "总床位")
    private Integer zcw;

    @ApiModelProperty(value = "空闲床位")
    private Integer kx;

    @ApiModelProperty(value = "有人床位")
    private Integer yr;

    @ApiModelProperty(value = "外出床位")
    private Integer wc;

    @ApiModelProperty(value = "房间和床位列表")
    private List<Room> roomList;
}
