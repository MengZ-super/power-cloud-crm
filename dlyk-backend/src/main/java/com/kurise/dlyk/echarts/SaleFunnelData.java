package com.kurise.dlyk.echarts;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@Schema(description = "销售漏斗图数据")
public class SaleFunnelData {
    @Schema(description = "数值", example = "100", required = true)
    private Integer value;

    @Schema(description = "阶段", example = "线索、客户、交易、成交", required = true)
    private String name;
}