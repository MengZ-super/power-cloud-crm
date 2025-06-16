package com.kurise.dlyk.pojo;

import java.io.Serializable;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 客户表
 * t_customer
 */
@Data
@NoArgsConstructor
@Schema(description = "客户实体")
public class TCustomer implements Serializable {
    @Schema(description = "主键，自动增长，客户ID", example = "1")
    private Integer id;

    @Schema(description = "关联的线索ID", example = "1001")
    private Integer clueId;

    @Schema(description = "选购产品ID", example = "2001", required = true)
    private Integer product;

    @Schema(description = "客户描述", example = "高净值客户，意向强烈")
    private String description;

    @Schema(description = "下次联系时间", example = "2023-12-31 14:00:00")
    private Date nextContactTime;

    @Schema(description = "创建时间", example = "2023-01-01 12:00:00")
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    @Schema(description = "创建人ID", example = "1001")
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