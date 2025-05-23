package com.kurise.dlyk.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kurise.dlyk.constants.Constants;
import com.kurise.dlyk.dto.query.DailyCountDTO;
import com.kurise.dlyk.mapper.*;
import com.kurise.dlyk.pojo.TActivity;
import com.kurise.dlyk.pojo.TTran;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.StatisticService;
import com.kurise.dlyk.echarts.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Service
public class StatisticServiceImpl implements StatisticService {

    @Autowired
    private TTranMapper tranMapper;

    @Autowired
    private TCustomerMapper customerMapper;

    @Autowired
    private TActivityMapper activityMapper;

    @Autowired
    private TClueMapper clueMapper;

    /**
     * 获取概览数据
     *
     * @return
     */
    @Override
    public ResponseResult getSummary() {

        LambdaQueryWrapper<TActivity> wrapper = new LambdaQueryWrapper<>(TActivity.class)
                .lt(TActivity::getStartTime, LocalDate.now())
                .gt(TActivity::getEndTime, LocalDate.now());
        List<TActivity> selectList = activityMapper.selectList(wrapper);
        // 查询有效市场活动数
        Integer effectiveActivityCount = selectList.size();

        // 查询市场活动总数
        Long totalActivityCount = activityMapper.selectCount(null);

        // 查询客户数量
        Long customerCount = customerMapper.selectCount(null);

        // 查询成功交易金额
        Integer successTranCount = tranMapper.selectBySuccessTranAmount();

        // 查询总交易金额
        Integer totalTranCount = tranMapper.selectByTotalTranAmount();

        // 查询线索总数
        Long totalClueCount = clueMapper.selectCount(null);

        // 封装概览数据
        SummaryData summaryData = SummaryData.builder()
                .effectiveActivityCount(effectiveActivityCount)
                .totalActivityCount(totalActivityCount.intValue())
                .totalClueCount(totalClueCount.intValue())
                .totalCustomerCount(customerCount.intValue())
                .successTranAmount(new BigDecimal(successTranCount))
                .totalTranAmount(new BigDecimal(totalTranCount))
                .build();

        return ResponseResult.OK(summaryData);
    }

    /**
     * 获取销售漏斗图数据
     *
     * @return
     */
    @Override
    public ResponseResult getSaleFunnelData() {

        // 查询线索总数
        Long totalClueCount = clueMapper.selectCount(null);

        // 查询客户数量
        Long customerCount = customerMapper.selectCount(null);

        // 查询总交易数
        Long totalTranCount = tranMapper.selectCount(null);

        // 查询成功交易(成交)数量
        Long successTranCount = tranMapper.selectCount(new LambdaQueryWrapper<>(TTran.class)
                .eq(TTran::getStage, 42));

        SaleFunnelData clueData = SaleFunnelData.builder()
                .name(Constants.CLUE)
                .value(totalClueCount.intValue())
                .build();

        SaleFunnelData customerData = SaleFunnelData.builder()
                .name(Constants.CUSTOMER)
                .value(customerCount.intValue())
                .build();

        SaleFunnelData dealData = SaleFunnelData.builder()
                .name(Constants.DEAL)
                .value(successTranCount.intValue())
                .build();

        SaleFunnelData tranData = SaleFunnelData.builder()
                .name(Constants.TRANSACTION)
                .value(totalTranCount.intValue())
                .build();

        List<SaleFunnelData> saleFunnelDataList = Arrays.asList(clueData, customerData, dealData, tranData);

        return ResponseResult.OK(saleFunnelDataList);
    }

    /**
     * 获取线索来源数据
     *
     * @return
     */
    @Override
    public ResponseResult getClueSourceData() {
        List<ClueSourceData> clueSourceData = clueMapper.selectClueSourceData();
        return ResponseResult.OK(clueSourceData);
    }

    /**
     * 获取市场活动数据
     *
     * @return
     */
    @Override
    public ResponseResult getMarketActivityBarData() {
        List<Map<String, Object>> rawData = activityMapper.selectMarketActivityByYearMonth();
        MarketActivityBarData chartData = new MarketActivityBarData();
        List<String> categories = new ArrayList<>();
        List<Integer> series = new ArrayList<>();
        for (Map<String, Object> row : rawData) {
            categories.add((String) row.get("year_month"));
            series.add(((Long) row.get("count")).intValue());
        }
        chartData.setYearMonths(categories);
        chartData.setCounts(series);
        return ResponseResult.OK(chartData);
    }

    /**
     * 获取每日线索折线图数据
     *
     * @return
     */
    @Override
    public ResponseResult getClueLineChartData(String yearMonth) {
        // 1. 参数校验
        YearMonth ym = YearMonth.parse(yearMonth);

        // 2. 获取当月天数范围
        LocalDate startDate = ym.atDay(1);
        LocalDate endDate = ym.atEndOfMonth();
        int daysInMonth = endDate.getDayOfMonth();
        // 3. 查询数据库
        List<DailyCountDTO> dbResults = clueMapper.selectDailyCounts(
                startDate.atStartOfDay(),
                endDate.atTime(23, 59, 59)
        );
        // 4. 转换为目标结构
        return ResponseResult.OK(convertToMonthlyData(ym.getMonthValue(), daysInMonth, dbResults));
    }

    /**
     * 获取客户数据柱状图数据
     *
     * @return
     */
    @Override
    public ResponseResult getCustomerBarChartData() {
        List<Map<String, Object>> rawData = customerMapper.selectCustomerBarChartData();
        CustomerBarData chartData = new CustomerBarData();

        List<String> yearMonths = new ArrayList<>();
        List<Integer> counts = new ArrayList<>();

        for (Map<String, Object> row : rawData) {
            yearMonths.add((String) row.get("year_month"));
            counts.add(((Long) row.get("count")).intValue());
        }
        chartData.setYearMonths(yearMonths);
        chartData.setCounts(counts);
        return ResponseResult.OK(chartData);
    }

    /**
     * 获取交易数据条形图数据
     *
     * @return
     */
    @Override
    public ResponseResult getTranBarChartData() {
        // 使用map则可以存储多个数组
        List<Map<String, Object>> maps = tranMapper.selectTranBarChartData();
        TranBarData tranBarData = new TranBarData();
        List<String> yearMonths = new ArrayList<>();
        List<Integer> successCounts = new ArrayList<>();
        List<Integer> totalCounts = new ArrayList<>();

        for (Map<String, Object> map : maps) {
            yearMonths.add((String) map.get("year_month"));
            successCounts.add(((Long) map.get("success_count")).intValue());
            totalCounts.add(((Long) map.get("total_count")).intValue());
        }

        tranBarData.setYearMonths(yearMonths);
        tranBarData.setSuccessCounts(successCounts);
        tranBarData.setTotalCounts(totalCounts);

        return ResponseResult.OK(tranBarData);
    }


    private ClueDailyData convertToMonthlyData(
            int month,
            int daysInMonth,
            List<DailyCountDTO> dbResults
    ) {
        // 创建日期->数量的映射
        Map<Integer, Integer> dayCountMap = dbResults.stream()
                .collect(Collectors.toMap(
                        DailyCountDTO::getDay,
                        DailyCountDTO::getCount
                ));

        // 生成完整日期序列（1-31）
        List<Integer> days = IntStream.rangeClosed(1, daysInMonth)
                .boxed()
                .collect(Collectors.toList());

        // 填充每日数量（没有数据的日期补0）
        List<Integer> counts = days.stream()
                .map(day -> dayCountMap.getOrDefault(day, 0))
                .collect(Collectors.toList());

        return new ClueDailyData(month, days, counts);
    }
}
