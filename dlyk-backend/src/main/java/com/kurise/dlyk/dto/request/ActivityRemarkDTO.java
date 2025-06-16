package com.kurise.dlyk.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Data
@Schema(description = "活动备注DTO")
public class ActivityRemarkDTO implements Serializable {
    @Schema(description = "备注ID", example = "1")
    private Integer id;

    @Schema(description = "备注内容", example = "需要重点跟进该客户", required = true)
    private String noteContent;
}