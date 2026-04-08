package com.cqupt.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * @Author Esther
 * @Date $2025/6/23 $10:05
 * @Version 1.0
 * @注释
 */


@Data
@EqualsAndHashCode(callSuper = false)
@ApiModel(value = "CustomerPreferenceVo对象", description = "客户喜好")
public class CustomerPreferenceVo implements Serializable {

    @ApiModelProperty(value = "主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "客户ID")
    private Integer customerId;

    @ApiModelProperty(value = "饮食喜好")
    private String preferences;

    @ApiModelProperty(value = "注意事项")
    private String attention;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "逻辑删除标记（0: 显示，1: 隐藏）")
    private Integer isDeleted;

    // customer
    @ApiModelProperty(value = "客户姓名")
    private String customerName;

    @ApiModelProperty(value = "客户年龄")
    private Integer customerAge;

    @ApiModelProperty(value = "客户性别")
    private Integer customerSex;
}