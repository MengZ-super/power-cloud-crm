package com.kurise.dlyk.controller;

import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.StatisticService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 概览数据Controller
 *
 * @author admin
 */
@RestController
@RequestMapping("/statistic")
public class StatisticController {
    @Autowired
    private StatisticService statisticService;

    /**
     * 获取概览数据
     *
     * @return
     */
    @GetMapping("/summary")
    public ResponseResult getSummary() {
        return statisticService.getSummary();
    }

    /**
     * 获取销售漏斗数据
     *
     * @return
     */
    @GetMapping("/saleFunnelData")
    public ResponseResult getSaleFunnelData() {
        return statisticService.getSaleFunnelData();
    }

    /**
     * 获取线索来源数据饼状图
     *
     * @return
     */
    @GetMapping("/clueSourcePieData")
    public ResponseResult getClueSourceData() {
        return statisticService.getClueSourceData();
    }

    /**
     * 获取市场活动柱状图数据
     *
     * @return
     */
    @GetMapping("/marketActivityBarData")
    public ResponseResult getMarketActivityBarData() {
        return statisticService.getMarketActivityBarData();
    }

    /**
     * 获取线索折线图数据
     *
     * @return
     */
    @GetMapping("/clueLineChartData")
    public ResponseResult getClueLineChartData(@RequestParam("yearMonth") String yearMonth) {
        return statisticService.getClueLineChartData(yearMonth);
    }

    /**
     * 获取客户数据柱状图数据
     *
     * @return
     */
    @GetMapping("/customerBarChartData")
    public ResponseResult getCustomerBarChartData() {
        return statisticService.getCustomerBarChartData();
    }

    /**
     * 获取交易数据条形图数据
     *
     * @return
     */
    @GetMapping("/tranBarChartData")
    public ResponseResult getTranBarChartData() {
        return statisticService.getTranBarChartData();
    }
}
