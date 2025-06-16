package com.kurise.dlyk.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Data
@Schema(description = "线索跟踪记录DTO")
public class ClueRemarkAddDTO implements Serializable {
    @Schema(description = "线索ID", example = "1", required = true)
    private Integer clueId;

    @Schema(description = "跟踪方式（字典值）", example = "1", required = true)
    private Integer noteWay;

    @Schema(description = "跟踪内容", example = "客户表示对产品很感兴趣，下周约面谈", required = true)
    private String noteContent;
}
