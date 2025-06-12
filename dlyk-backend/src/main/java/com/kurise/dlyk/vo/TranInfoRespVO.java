package com.kurise.dlyk.vo;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class TranInfoRespVO implements Serializable {
    /**
     * 主键，自动增长，交易ID
     */
    private Integer id;

    /**
     * 交易流水号
     */
    private String tranNo;

    /**
     * 客户
     */
    private String customer;

    /**
     * 交易金额
     */
    private BigDecimal money;

    /**
     * 预计成交日期
     */
    private Date expectedDate;

    /**
     * 交易所处阶段 名称
     */
    private Integer stage;

    /**
     * 交易描述
     */
    private String description;

    /**
     * 下次联系时间
     */
    private Date nextContactTime;
}
