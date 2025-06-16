package com.kurise.dlyk.echarts;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "客户数量统计柱状图数据")
public class CustomerBarData {
    @Schema(description = "年月列表(格式:YYYY-MM)", example = "[\"2023-01\",\"2023-02\"]", required = true)
    private List<String> yearMonths;

    @Schema(description = "每月客户数量", example = "[10,20]", required = true)
    private List<Integer> counts;
}