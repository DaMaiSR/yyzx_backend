package com.cqupt.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * @Author Esther
 * @Date $2025/6/21 $16:49
 * @Version 1.0
 * @注释
 */


@Data
@EqualsAndHashCode(callSuper = false)
@ApiModel(value = "CustomerPreference对象", description = "客户偏好信息")
@TableName("customerpreference")
public class CustomerPreference implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "喜好ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "顾客ID")
    private Integer customerId;

    @ApiModelProperty(value = "饮食喜好")
    private String preferences;

    @ApiModelProperty(value = "注意事项")
    private String attention;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "逻辑删除标记（0: 未删除，1: 已删除）")
    private Integer isDeleted;
}