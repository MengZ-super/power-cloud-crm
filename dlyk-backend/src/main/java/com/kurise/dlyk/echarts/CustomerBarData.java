package com.kurise.dlyk.echarts;

import lombok.Data;

import java.util.List;

/**
 * 客户柱状图
 * @author admin
 */
@Data
public class CustomerBarData {
    /**
     * 年份-月份
     */
    private List<String> yearMonths;
    /**
     * 数量
     */
    private List<Integer> counts;
}
