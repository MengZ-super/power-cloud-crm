package com.kurise.dlyk.pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.kurise.dlyk.excel.converters.tran.TranStageConverter;
import lombok.Data;

/**
 * 交易表
 * t_tran
 */
@Data
public class TTran implements Serializable {
    /**
     * 主键，自动增长，交易ID
     */
    private Integer id;

    /**
     * 交易流水号
     */
    @ExcelProperty(value = "交易流水号")
    private String tranNo;

    /**
     * 客户ID
     */
    @ExcelProperty(value = "客户ID")
    private Integer customerId;

    /**
     * 交易金额
     */
    @ExcelProperty(value = "交易金额")
    private BigDecimal money;

    /**
     * 预计成交日期
     */
    @ExcelProperty(value = "预计成交日期")
    private Date expectedDate;

    /**
     * 交易所处阶段
     */
    @ExcelProperty(value = "交易所处阶段",converter = TranStageConverter.class)
    private Integer stage;

    /**
     * 交易描述
     */
    @ExcelProperty(value = "交易描述")
    private String description;

    /**
     * 下次联系时间
     */
    @ExcelProperty(value = "下次联系时间")
    private Date nextContactTime;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 创建人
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

    @TableLogic
    private Integer deleted;

    private static final long serialVersionUID = 1L;
}