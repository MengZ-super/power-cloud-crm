package com.kurise.dlyk.dto.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "每日数量统计DTO")
public class DailyCountDTO {
    @Schema(description = "日期(1-31)", example = "15", required = true)
    private Integer day;

    @Schema(description = "当日数量", example = "10", required = true)
    private Integer count;
}