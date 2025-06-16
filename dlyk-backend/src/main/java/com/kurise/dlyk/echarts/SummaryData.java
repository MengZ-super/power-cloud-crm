package com.kurise.dlyk.echarts;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
@Schema(description = "系统概览统计数据")
public class SummaryData {
    @Schema(description = "有效的市场活动总数", example = "50", required = true)
    private Integer effectiveActivityCount;

    @Schema(description = "总的市场活动数", example = "100", required = true)
    private Integer totalActivityCount;

    @Schema(description = "线索总数", example = "200", required = true)
    private Integer totalClueCount;

    @Schema(description = "客户总数", example = "80", required = true)
    private Integer totalCustomerCount;

    @Schema(description = "成功的交易额(万元)", example = "500.50", required = true)
    private BigDecimal successTranAmount;

    @Schema(description = "总的交易额(万元)", example = "800.00", required = true)
    private BigDecimal totalTranAmount;
}
