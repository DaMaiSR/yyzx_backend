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
 * @Date $2025/6/23 $09:08
 * @Version 1.0
 * @注释
 */


@Data
@EqualsAndHashCode(callSuper = false)
@ApiModel(value = "KhxxCustomerVo对象", description = "客户信息")
public class KhxxCustomerVo implements Serializable {

    @ApiModelProperty(value = "主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "逻辑删除标记（0：显示；1：隐藏）")
    private Integer isDeleted;

    @ApiModelProperty(value = "客户姓名")
    private String customerName;

    @ApiModelProperty(value = "年龄")
    private Integer customerAge;

    @ApiModelProperty(value = "性别（0：男；1：女）")
    private Integer customerSex;

    @ApiModelProperty(value = "身份证号")
    private String idcard;

    @ApiModelProperty(value = "房间号")
    private String roomNo;

    @ApiModelProperty(value = "所属楼号")
    private String buildingNo;

    @ApiModelProperty(value = "入住时间")
    private Date checkinDate;

    @ApiModelProperty(value = "合同到期时间")
    private Date expirationDate;

    @ApiModelProperty(value = "联系电话")
    private String contactTel;

    @ApiModelProperty(value = "床号")
    private Integer bedId;

    @ApiModelProperty(value = "身心状况")
    private String psychosomaticState;

    @ApiModelProperty(value = "注意事项")
    private String attention;

    @ApiModelProperty(value = "出生日期")
    private Date birthday;

    @ApiModelProperty(value = "身高")
    private String height;

    @ApiModelProperty(value = "体重")
    private String weight;

    @ApiModelProperty(value = "血型")
    private String bloodType;

    @ApiModelProperty(value = "头像路径")
    private String filePath;

    @ApiModelProperty(value = "关联系统健康管家（护工）")
    private Integer userId;

    @ApiModelProperty(value = "护理等级")
    private Integer levelId;

    @ApiModelProperty(value = "家属")
    private String familyMember;

    // User - 管家信息
    @ApiModelProperty(value = "护工姓名")
    private String nickname;

    // NurseLevel - 护理信息
    @ApiModelProperty(value = "护理级别")
    private String levelName;

    // bed - 床号
    @ApiModelProperty(value = "床号")
    private String bedNo;
}