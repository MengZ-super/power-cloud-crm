package com.kurise.dlyk.echarts;

import lombok.Data;

import java.util.List;

/**
 * 交易数据
 */
@Data
public class TranBarData {
    /**
     * 交易数据的年月份
     */
    private List<String> yearMonths;
    /**
     * 对应年月份的成交数量
     */
    private List<Integer> successCounts;
    /**
     * 对应年月份的总交易数
     */
    private List<Integer> totalCounts;
}
