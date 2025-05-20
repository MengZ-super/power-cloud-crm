package com.kurise.dlyk.vo;

import com.kurise.dlyk.pojo.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@NoArgsConstructor
@Data
public class CustomerPageQueryVO implements Serializable {

    /**
     * 客户信息
     */
    private TCustomer customer;
    /**
     * 客户的线索信息
     */
    private TClue clue;
    /**
     * 客户的市场活动信息
     */
    private TActivity activity;
    /**
     * 意向产品
     */
    private TProduct product;
    /**
     * 用户信息
     */
    private TUser user;
    /**
     * 称呼
     */
    private TDicValue appellation;
    /**
     * 是否需要贷款
     */
    private TDicValue needLoan;
    /**
     * 意向状态
     */
    private TDicValue intentionState;
    /**
     * 线索状态
     */
    private TDicValue state;
    /**
     * 线索来源
     */
    private TDicValue source;

}
