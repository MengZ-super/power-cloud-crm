package com.kurise.dlyk.dto.request;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class ProductAddOrUpdateDTO implements Serializable {
    /**
     * 主键，自动增长，线索ID
     */
    private Integer id;

    /**
     * 产品名称
     */
    private String name;

    /**
     * 官方指导起始价
     */
    private BigDecimal guidePriceS;

    /**
     * 官方指导最高价
     */
    private BigDecimal guidePriceE;

    /**
     * 经销商报价
     */
    private BigDecimal quotation;

    /**
     * 状态 0在售 1售罄
     */
    private Integer state;
}
