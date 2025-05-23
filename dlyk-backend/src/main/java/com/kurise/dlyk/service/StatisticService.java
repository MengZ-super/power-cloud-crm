package com.kurise.dlyk.service;

import com.kurise.dlyk.result.ResponseResult;

public interface StatisticService  {


    /**
     * 获取统计数据
     * @return
     */
    ResponseResult getSummary();

    /**
     * 获取销售漏斗图数据
     * @return
     */
    ResponseResult getSaleFunnelData();
    /**
     * 获取线索来源数据
     *
     * @return
     */
    ResponseResult getClueSourceData();
    /**
     * 获取市场活动数据
     *
     * @return
     */
    ResponseResult getMarketActivityBarData();
    /**
     * 获取线索折线图数据
     *
     * @return
     */
    ResponseResult getClueLineChartData(String yearMonth);
    /**
     * 获取客户数据柱状图数据
     *
     * @return
     */
    ResponseResult getCustomerBarChartData();
    /**
     * 获取交易数据条形图数据
     *
     * @return
     */
    ResponseResult getTranBarChartData();
}
