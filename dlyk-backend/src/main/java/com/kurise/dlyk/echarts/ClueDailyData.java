package com.kurise.dlyk.echarts;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "线索每日数据统计")
public class ClueDailyData {
    @Schema(description = "月份(1-12)", example = "6", required = true)
    private Integer month;

    @Schema(description = "该月的日期列表(1-31)", example = "[1,2,3,...,30]", required = true)
    private List<Integer> days;

    @Schema(description = "每日线索数量统计", example = "[5,10,8,...]", required = true)
    private List<Integer> counts;
}
