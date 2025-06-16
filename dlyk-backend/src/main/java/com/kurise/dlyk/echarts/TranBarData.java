package com.kurise.dlyk.echarts;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "交易数据统计")
public class TranBarData {
    @Schema(description = "年月列表(格式:YYYY-MM)", example = "[\"2023-01\",\"2023-02\"]", required = true)
    private List<String> yearMonths;

    @Schema(description = "每月成交数量", example = "[5,10]", required = true)
    private List<Integer> successCounts;

    @Schema(description = "每月总交易数", example = "[8,15]", required = true)
    private List<Integer> totalCounts;
}