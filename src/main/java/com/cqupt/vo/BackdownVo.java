package com.cqupt.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * @Author Esther
 * @Date $2025/6/23 $10:03
 * @Version 1.0
 * @注释
 */


@Data
@EqualsAndHashCode(callSuper = false)
@ApiModel(value = "BackdownVo对象", description = "退住登记")
public class BackdownVo implements Serializable {

    @ApiModelProperty(value = "主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "备注")
    private String remarks;

    @ApiModelProperty(value = "逻辑删除标记（0：显示；1：隐藏）")
    private Integer isDeleted;

    @ApiModelProperty(value = "客户ID")
    private Integer customerId;

    @ApiModelProperty(value = "退住时间")
    private Date retreatTime;

    @ApiModelProperty(value = "退住类型（0-正常退住，1-死亡退住，2-保留床位）")
    private Integer retreatType;

    @ApiModelProperty(value = "退住原因")
    private String retreatReason;

    @ApiModelProperty(value = "审批状态（0-已提交，1-同意，2-拒绝）")
    private Integer auditStatus;

    @ApiModelProperty(value = "审批人")
    private String auditPerson;

    @ApiModelProperty(value = "审批时间")
    private Date auditTime;

    // bed
    @ApiModelProperty(value = "床位详情")
    private String bedDetails;

    @ApiModelProperty(value = "床位ID")
    private Integer bedId;

    // customer
    @ApiModelProperty(value = "客户姓名")
    private String customerName;

    @ApiModelProperty(value = "入住时间")
    private Date checkinDate;
}