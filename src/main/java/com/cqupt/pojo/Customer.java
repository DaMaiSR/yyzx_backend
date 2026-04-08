package com.cqupt.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * @Author Esther
 * @Date $2025/6/21 $10:56
 * @Version 1.0
 * @注释
 */


@Data
@EqualsAndHashCode(callSuper = false)
@ApiModel(value = "Customer对象", description = "Customer实体")
public class Customer implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "逻辑删除标记（0：显示；1：隐藏）")
    @TableField("is_deleted")
    private Integer isDeleted;

    @ApiModelProperty(value = "客户姓名")
    @TableField("customer_name")
    private String customerName;

    @ApiModelProperty(value = "年龄")
    @TableField("customer_age")
    private Integer customerAge;

    @ApiModelProperty(value = "性别  0：男  1：女")
    @TableField("customer_sex")
    private Integer customerSex;

    @ApiModelProperty(value = "身份证号")
    @TableField("idcard")
    private String idcard;

    @ApiModelProperty(value = "房间号")
    @TableField("room_no")
    private String roomNo;

    @ApiModelProperty(value = "所属楼房")
    @TableField("building_no")
    private String buildingNo;

    @ApiModelProperty(value = "入住时间")
    @TableField("checkin_date")
    private Date checkinDate;

    @ApiModelProperty(value = "合同到期时间")
    @TableField("expiration_date")
    private Date expirationDate;

    @ApiModelProperty(value = "联系电话")
    @TableField("contact_tel")
    private String contactTel;

    @ApiModelProperty(value = "床号")
    @TableField("bed_id")
    private Integer bedId;

    @ApiModelProperty(value = "身心状况")
    @TableField("psychosomatic_state")
    private String psychosomaticState;

    @ApiModelProperty(value = "注意事项")
    @TableField("attention")
    private String attention;

    @ApiModelProperty(value = "出生日期")
    @TableField("birthday")
    private Date birthday;

    @ApiModelProperty(value = "身高")
    @TableField("height")
    private String height;

    @ApiModelProperty(value = "体重")
    @TableField("weight")
    private String weight;

    @ApiModelProperty(value = "血型")
    @TableField("blood_type")
    private String bloodType;

    @ApiModelProperty(value = "头像路径")
    @TableField("filepath")
    private String filepath;

    @ApiModelProperty(value = "关联系统健康管家(护工)  无管家设置  -1")
    @TableField("user_id")
    private Integer userId;

    @ApiModelProperty(value = "护理等级")
    @TableField("level_id")
    private Integer levelId;

    @ApiModelProperty(value = "家属")
    @TableField("family_member")
    private String familyMember;

}
