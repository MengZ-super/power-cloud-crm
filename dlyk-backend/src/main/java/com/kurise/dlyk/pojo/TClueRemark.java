package com.kurise.dlyk.pojo;

import java.io.Serializable;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 线索跟踪记录表
 * t_clue_remark
 */
@Data
@Schema(description = "线索跟踪记录实体")
public class TClueRemark implements Serializable {
    @Schema(description = "主键，自动增长，线索备注ID", example = "1")
    private Integer id;

    @Schema(description = "关联的线索ID", example = "1001", required = true)
    private Integer clueId;

    @Schema(description = "跟踪方式(字典值)", example = "1", required = true)
    private Integer noteWay;

    @Schema(description = "跟踪内容", example = "客户表示对产品很感兴趣，下周约面谈", required = true)
    private String noteContent;

    @Schema(description = "跟踪时间", example = "2023-01-01 12:00:00")
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    @Schema(description = "跟踪人ID", example = "1001")
    @TableField(fill = FieldFill.INSERT)
    private Integer createBy;

    @Schema(description = "编辑时间", example = "2023-01-02 14:30:00")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date editTime;

    @Schema(description = "编辑人ID", example = "1002")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Integer editBy;

    @Schema(description = "逻辑删除标志(0-未删除,1-已删除)", example = "0")
    @TableLogic
    private Integer deleted;

    private static final long serialVersionUID = 1L;
}