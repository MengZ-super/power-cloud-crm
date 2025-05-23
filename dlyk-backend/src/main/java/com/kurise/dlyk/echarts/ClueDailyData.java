package com.kurise.dlyk.echarts;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClueDailyData {

    private Integer month;
    /**
     * 月份
     */
    private List<Integer> days;

    /**
     * 线索每日数量
     */
    private List<Integer> counts;


}
