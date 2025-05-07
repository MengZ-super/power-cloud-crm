package com.kurise.dlyk.vo;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class ClueDetailsRespVO implements Serializable {
    /**
     * 主键，自动增长，线索ID
     */
    private Integer id;

    /**
     * 线索所属人ID
     */
    private String owner;
    /**
     * 活动ID
     */
    private String activity;

    /**
     * 姓名
     */
    private String fullName;

    /**
     * 称呼
     */
    private String appellation;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 微信号
     */
    private String weixin;

    /**
     * QQ号
     */
    private String qq;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 年龄
     */
    private Integer age;

    /**
     * 职业
     */
    private String job;

    /**
     * 年收入
     */
    private BigDecimal yearIncome;

    /**
     * 地址
     */
    private String address;
    /**
     * 是否需要贷款（0不需要，1需要）
     */
    private String needLoan;

    /**
     * 意向状态
     */
    private String intentionState;

    /**
     * 意向产品
     */
    private String intentionProduct;

    /**
     * 线索状态
     */
    private String state;

    /**
     * 线索来源
     */
    private String source;

    /**
     * 线索描述
     */
    private String description;

    /**
     * 下次联系时间
     */
    private Date nextContactTime;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 创建人
     */
    private String createBy;

    /**
     * 编辑时间
     */
    private Date editTime;

    /**
     * 编辑人
     */
    private String editBy;

}
