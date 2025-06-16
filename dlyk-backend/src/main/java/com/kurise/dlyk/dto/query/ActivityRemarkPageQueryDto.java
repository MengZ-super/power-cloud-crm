package com.kurise.dlyk.dto.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "活动备注分页查询参数DTO")
public class ActivityRemarkPageQueryDto extends BasePageQueryDto {
    // 活动备注Id
    @Schema(description = "活动Id", example = "1")
    private Integer activityId;
}
