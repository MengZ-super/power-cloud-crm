package com.kurise.dlyk.vo;

import com.kurise.dlyk.pojo.TClue;
import lombok.Data;

// todo 不要使用继承！！！！！
@Data
public class CluePageQueryVO extends TClue {

    /**
     * 负责人
     */
    private String owner;

    /**
     * 所属活动
     */
    private String activityName;

    /**
     * 称呼
     */
    private String appellationName;

    /**
     * 意向状态名称
     */
    private String intentionStateName;

    /**
     * 意向产品名称
     */
    private String intentionProductName;

    /**
     * 线索来源名称
     */
    private String sourceName;

    /**
     * 意向状态名称
     */
    private String stateName;

    /**
     * 需求贷款名称
     */
    private String needLoanName;
}
