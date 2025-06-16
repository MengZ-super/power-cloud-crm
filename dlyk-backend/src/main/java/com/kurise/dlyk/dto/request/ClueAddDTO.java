package com.kurise.dlyk.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
@Schema(description = "新增线索DTO")
public class ClueAddDTO implements Serializable {
    @Schema(description = "线索ID（自动增长）", example = "1")
    private Integer id;

    @Schema(description = "线索所属人ID", example = "101", required = true)
    private Integer ownerId;

    @Schema(description = "关联活动ID", example = "5")
    private Integer activityId;

    @Schema(description = "姓名", example = "张三", required = true)
    private String fullName;

    @Schema(description = "称呼（字典值）", example = "1")
    private Integer appellation;

    @Schema(description = "手机号", example = "13800138000", required = true)
    private String phone;

    @Schema(description = "微信号", example = "wx123456")
    private String weixin;

    @Schema(description = "QQ号", example = "123456789")
    private String qq;

    @Schema(description = "邮箱", example = "example@email.com")
    private String email;

    @Schema(description = "年龄", example = "30")
    private Integer age;

    @Schema(description = "职业", example = "工程师")
    private String job;

    @Schema(description = "年收入（万元）", example = "20.5")
    private BigDecimal yearIncome;

    @Schema(description = "地址", example = "北京市朝阳区")
    private String address;

    @Schema(description = "是否需要贷款（0不需要，1需要）", example = "1")
    private Integer needLoan;

    @Schema(description = "意向状态（字典值）", example = "2")
    private Integer intentionState;

    @Schema(description = "意向产品（字典值）", example = "3")
    private Integer intentionProduct;

    @Schema(description = "线索状态（字典值）", example = "1")
    private Integer state;

    @Schema(description = "线索来源（字典值）", example = "4")
    private Integer source;

    @Schema(description = "线索描述", example = "对产品A非常感兴趣")
    private String description;

    @Schema(description = "下次联系时间", example = "2023-12-31 14:00:00")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date nextContactTime;
}