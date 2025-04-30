package com.kurise.dlyk.pojo;

import java.io.Serializable;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import lombok.Data;

/**
 * 市场活动备注表
 * t_activity_remark
 */
@Data
public class TActivityRemark implements Serializable {
    /**
     * 主键，自动增长，活动备注ID
     */
    private Integer id;

    /**
     * 活动ID
     */
    private Integer activityId;

    /**
     * 备注内容
     */
    private String noteContent;

    /**
     * 备注创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 备注创建人
     */
    @TableField(fill = FieldFill.INSERT)
    private Integer createBy;

    /**
     * 备注编辑时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date editTime;

    /**
     * 备注编辑人
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Integer editBy;

    /**
     * 逻辑删除
     * 删除状态（0或者null正常，1删除）
     */
    @TableLogic
    private Integer deleted;

    private static final long serialVersionUID = 1L;
}