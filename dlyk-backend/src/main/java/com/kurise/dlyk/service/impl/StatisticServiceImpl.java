package com.kurise.dlyk.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kurise.dlyk.mapper.*;
import com.kurise.dlyk.pojo.TActivity;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.StatisticService;
import com.kurise.dlyk.statistics.SummaryData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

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

        // 查询成功交易数量
        Integer successTranCount = tranMapper.selectBySuccessTranAmount();

        // 查询总交易数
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
}
