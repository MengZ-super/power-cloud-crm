package com.kurise.dlyk.controller.statistic;

import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.StatisticService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/statistic")
@Tag(name = "数据统计")
public class StatisticController {
    @Autowired
    private StatisticService statisticService;

    @GetMapping("/summary")
    @Operation(summary = "获取概览数据")
    public ResponseResult getSummary() {
        return statisticService.getSummary();
    }

    @GetMapping("/saleFunnelData")
    @Operation(summary = "获取销售漏斗数据")
    public ResponseResult getSaleFunnelData() {
        return statisticService.getSaleFunnelData();
    }

    @GetMapping("/clueSourcePieData")
    @Operation(summary = "获取线索来源饼图数据")
    public ResponseResult getClueSourceData() {
        return statisticService.getClueSourceData();
    }

    @GetMapping("/marketActivityBarData")
    @Operation(summary = "获取市场活动柱状图数据")
    public ResponseResult getMarketActivityBarData() {
        return statisticService.getMarketActivityBarData();
    }

    @GetMapping("/clueLineChartData")
    @Operation(summary = "获取线索折线图数据")
    public ResponseResult getClueLineChartData(
            @RequestParam @Parameter(description = "年月(格式:YYYY-MM)", example = "2023-01", required = true)
            String yearMonth) {
        return statisticService.getClueLineChartData(yearMonth);
    }

    @GetMapping("/customerBarChartData")
    @Operation(summary = "获取客户柱状图数据")
    public ResponseResult getCustomerBarChartData() {
        return statisticService.getCustomerBarChartData();
    }

    @GetMapping("/tranBarChartData")
    @Operation(summary = "获取交易条形图数据")
    public ResponseResult getTranBarChartData() {
        return statisticService.getTranBarChartData();
    }
}