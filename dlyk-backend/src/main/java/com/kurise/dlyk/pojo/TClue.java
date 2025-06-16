package com.kurise.dlyk.pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.kurise.dlyk.excel.converters.clue.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 线索表
 * t_clue
 */
@Data
@NoArgsConstructor
@Schema(description = "线索实体")
@ExcelIgnoreUnannotated
public class TClue implements Serializable {
    @Schema(description = "主键，自动增长，线索ID", example = "1")
    private Integer id;

    @Schema(description = "线索所属人ID", example = "1001", required = true)
    @ExcelProperty(value = "负责人")
    private Integer ownerId;

    @Schema(description = "关联活动ID", example = "2001")
    @ExcelProperty(value = "所属活动")
    private Integer activityId;

    @Schema(description = "姓名", example = "张三", required = true)
    @ExcelProperty(value = "姓名")
    private String fullName;

    @Schema(description = "称呼(字典值)", example = "1")
    @ExcelProperty(value = "称呼", converter = AppellationConverter.class)
    private Integer appellation;

    @Schema(description = "手机号", example = "13800138000", required = true)
    @ExcelProperty(value = "手机号")
    private String phone;

    @Schema(description = "微信号", example = "wx123456")
    @ExcelProperty(value = "微信号")
    private String weixin;

    @Schema(description = "QQ号", example = "123456789")
    @ExcelProperty(value = "QQ号")
    private String qq;

    @Schema(description = "邮箱", example = "example@email.com")
    @ExcelProperty(value = "邮箱")
    private String email;

    @Schema(description = "年龄", example = "30")
    @ExcelProperty(value = "年龄")
    private Integer age;

    @Schema(description = "职业", example = "工程师")
    @ExcelProperty(value = "职业")
    private String job;

    @Schema(description = "年收入(万元)", example = "20.5")
    @ExcelProperty(value = "年收入")
    private BigDecimal yearIncome;

    @Schema(description = "地址", example = "北京市朝阳区")
    @ExcelProperty(value = "地址")
    private String address;

    @Schema(description = "是否需要贷款(0不需要,1需要)", example = "1")
    @ExcelProperty(value = "是否贷款", converter = NeedLoanConverter.class)
    private Integer needLoan;

    @Schema(description = "意向状态(字典值)", example = "2")
    @ExcelProperty(value = "意向状态", converter = IntentionStateConverter.class)
    private Integer intentionState;

    @Schema(description = "意向产品(字典值)", example = "3")
    @ExcelProperty(value = "意向产品", converter = IntentionProductConverter.class)
    private Integer intentionProduct;

    @Schema(description = "线索状态(字典值)", example = "1")
    @ExcelProperty(value = "线索状态", converter = StateConverter.class)
    private Integer state;

    @Schema(description = "线索来源(字典值)", example = "4")
    @ExcelProperty(value = "线索来源", converter = SourceConverter.class)
    private Integer source;

    @Schema(description = "线索描述", example = "对产品A非常感兴趣")
    @ExcelProperty(value = "线索描述")
    private String description;

    @Schema(description = "下次联系时间", example = "2023-12-31 14:00:00")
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