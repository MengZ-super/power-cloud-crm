package com.kurise.dlyk.echarts;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class MarketActivityBarData implements Serializable {
    /**
     * 年份-月份
     */
    private List<String> yearMonths;
    /**
     * 数量
     */
    private List<Integer> counts;
}
