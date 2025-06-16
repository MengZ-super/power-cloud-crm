package com.kurise.dlyk.echarts;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "线索来源统计数据")
public class ClueSourceData {
    @Schema(description = "来源名称", example = "线上广告", required = true)
    private String name;

    @Schema(description = "线索数量", example = "120", required = true)
    private Integer value;
}