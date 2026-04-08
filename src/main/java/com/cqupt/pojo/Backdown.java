package com.cqupt.pojo;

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
 * @Date $2025/6/21 $15:58$
 * @Version 1.0
 * @注释
 */

@Data
@EqualsAndHashCode(callSuper = false)
@ApiModel(value = "Backdown对象", description = "退住登记实体")
public class Backdown implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "备注信息")
    private String remarks;

    @ApiModelProperty(value = "逻辑删除标记（0：显示；1：隐藏）")
    private Integer isDeleted;

    @ApiModelProperty(value = "客户ID")
    private Integer customerId;

    @ApiModelProperty(value = "退住时间")
    private Date retreatTime;

    @ApiModelProperty(value = "退住类型（0-正常退住 1-死亡退住 2-保留床位）")
    private Integer retreatType;

    @ApiModelProperty(value = "退住原因")
    private String retreatReason;

    @ApiModelProperty(value = "审批状态（0-已提交 1-同意 2-拒绝）")
    private Integer auditStatus;

    @ApiModelProperty(value = "审批人")
    private String auditPerson;

    @ApiModelProperty(value = "审批时间")
    private Date auditTime;
}
