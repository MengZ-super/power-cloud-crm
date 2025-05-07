package com.kurise.dlyk.pojo;

import java.io.Serializable;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import lombok.Data;

/**
 * 线索跟踪记录表
 * t_clue_remark
 */
@Data
public class TClueRemark implements Serializable {
    /**
     * 主键，自动增长，线索备注ID
     */
    private Integer id;

    /**
     * 线索ID
     */
    private Integer clueId;

    /**
     * 跟踪方式
     */
    private Integer noteWay;

    /**
     * 跟踪内容
     */
    private String noteContent;

    /**
     * 跟踪时间
     */
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 跟踪人
     */
    @TableField(fill = FieldFill.INSERT)
    private Integer createBy;

    /**
     * 编辑时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date editTime;

    /**
     * 编辑人
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Integer editBy;

    /**
     * 删除状态（0正常，1删除）
     */
    @TableLogic
    private Integer deleted;

    private static final long serialVersionUID = 1L;
}