package com.kurise.dlyk.pojo;

import java.io.Serializable;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 市场活动备注表
 * t_activity_remark
 */
@Data
@Schema(description = "市场活动备注实体")
public class TActivityRemark implements Serializable {
    @Schema(description = "主键，自动增长，活动备注ID", example = "1")
    private Integer id;

    @Schema(description = "关联的活动ID", example = "1001", required = true)
    private Integer activityId;

    @Schema(description = "备注内容", example = "需要重点跟进该活动", required = true)
    private String noteContent;

    @Schema(description = "备注创建时间", example = "2023-01-01 12:00:00")
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    @Schema(description = "备注创建人ID", example = "1001")
    @TableField(fill = FieldFill.INSERT)
    private Integer createBy;

    @Schema(description = "备注编辑时间", example = "2023-01-02 14:30:00")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date editTime;

    @Schema(description = "备注编辑人ID", example = "1002")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Integer editBy;

    @Schema(description = "逻辑删除标志(0-未删除,1-已删除)", example = "0")
    @TableLogic
    private Integer deleted;

    private static final long serialVersionUID = 1L;
}