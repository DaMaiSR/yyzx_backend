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
 * @Date $2025/6/28 $10:21
 * @Version 1.0
 * @注释
 */

@Data
@EqualsAndHashCode(callSuper = false) //自动生成equals和hashCode方法
@ApiModel(value = "NurseLevelItem对象", description = "这是NurseLevelItem实体对象")
@TableName("nurselevelitem")
public class NurseLevelItem extends NurseLevel implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "主键")
    @TableId(value = "id",type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "关联护理级别")
    private Integer levelId;

    @ApiModelProperty(value = "关联护理项目")
    private Integer itemId;

}