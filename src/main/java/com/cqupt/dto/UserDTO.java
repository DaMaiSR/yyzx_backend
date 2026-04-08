package com.cqupt.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @Author Esther
 * @Date $2025/6/23 $14:17
 * @Version 1.0
 * @注释
 */

@Data
@EqualsAndHashCode(callSuper = false)
@ApiModel(value = "UserDTO", description = "用户数据传输对象")
public class UserDTO {

    @ApiModelProperty(value = "系统角色 1：管理员；2：健康管家")
    private Integer roleId;

    @ApiModelProperty(value = "页码")
    private Integer pageSize;

    @ApiModelProperty(value = "用户真实姓名")
    private String nickname;

}