package com.kurise.dlyk.pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 市场活动表
 * t_activity
 */
@Data
@NoArgsConstructor
@Schema(description = "市场活动实体", name = "市场活动实体")
public class TActivity implements Serializable {
    @Schema(description = "主键，自动增长，活动ID", example = "1")
    private Integer id;

    @Schema(description = "活动所属人ID", example = "1001", required = true)
    private Integer ownerId;

    @Schema(description = "活动名称", example = "双十一促销活动", required = true)
    private String name;

    @Schema(description = "活动开始时间", example = "2023-11-11 00:00:00", required = true)
    private Date startTime;

    @Schema(description = "活动结束时间", example = "2023-11-11 23:59:59", required = true)
    private Date endTime;

    @Schema(description = "活动预算(元)", example = "5000.00")
    private BigDecimal cost;

    @Schema(description = "活动描述", example = "年度最大促销活动，全场5折起")
    private String description;

    @Schema(description = "活动创建时间", example = "2023-01-01 12:00:00")
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    @Schema(description = "活动创建人ID", example = "1001")
    @TableField(fill = FieldFill.INSERT)
    private Integer createBy;

    @Schema(description = "活动编辑时间", example = "2023-01-02 14:30:00")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date editTime;

    @Schema(description = "活动编辑人ID", example = "1002")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Integer editBy;

    @Schema(description = "活动负责人姓名", example = "张三")
    @TableField(exist = false)
    private String owner;

    @Schema(description = "逻辑删除标志(0-未删除,1-已删除)", example = "0")
    @TableLogic
    private Integer deleted;

    private static final long serialVersionUID = 1L;
}