package com.kurise.dlyk.echarts;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
@Schema(description = "市场活动统计柱状图数据")
public class MarketActivityBarData implements Serializable {
    @Schema(description = "年月列表(格式:YYYY-MM)", example = "[\"2023-01\",\"2023-02\"]", required = true)
    private List<String> yearMonths;

    @Schema(description = "每月市场活动数量", example = "[5,8]", required = true)
    private List<Integer> counts;
}