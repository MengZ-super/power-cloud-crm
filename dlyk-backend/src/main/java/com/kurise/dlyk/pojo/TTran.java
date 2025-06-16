package com.kurise.dlyk.pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.kurise.dlyk.excel.converters.tran.TranStageConverter;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 交易表
 * t_tran
 */
@Data
@Schema(description = "交易实体")
public class TTran implements Serializable {
    @Schema(description = "主键，自动增长，交易ID", example = "1")
    private Integer id;

    @Schema(description = "交易流水号", example = "T20231101001", required = true)
    @ExcelProperty(value = "交易流水号")
    private String tranNo;

    @Schema(description = "客户ID", example = "1001", required = true)
    @ExcelProperty(value = "客户ID")
    private Integer customerId;

    @Schema(description = "交易金额(元)", example = "50000.00", required = true)
    @ExcelProperty(value = "交易金额")
    private BigDecimal money;

    @Schema(description = "预计成交日期", example = "2023-12-31", required = true)
    @ExcelProperty(value = "预计成交日期")
    private Date expectedDate;

    @Schema(description = "交易所处阶段(字典值)", example = "2", required = true)
    @ExcelProperty(value = "交易所处阶段", converter = TranStageConverter.class)
    private Integer stage;

    @Schema(description = "交易描述", example = "客户已支付定金")
    @ExcelProperty(value = "交易描述")
    private String description;

    @Schema(description = "下次联系时间", example = "2023-11-15 14:00:00")
    @ExcelProperty(value = "下次联系时间")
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