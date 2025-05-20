package com.kurise.dlyk.dto.request;

import lombok.Data;

import java.util.Date;

/**
 * 线索转换客户DTO
 */
@Data
public class ClueToCustomerDTO {
    /**
     * 线索Id
     */
    private Integer clueId;
    /**
     * 意向产品编号
     */
    private Integer product;
    /**
     * 客户描述
     */
    private String description;
    /**
     * 下次联系时间
     */
    private Date nextContactTime;
}
