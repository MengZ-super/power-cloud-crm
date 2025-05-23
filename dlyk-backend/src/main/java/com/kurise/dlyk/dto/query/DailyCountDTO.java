package com.kurise.dlyk.dto.query;

import lombok.Data;

/**
 * 用于统计每日线索数量
 */
@Data
public class DailyCountDTO {
    /**
     * 日期（1-31）
     */
    private Integer day;
    /**
     * 当日数量
     */
    private Integer count;
}