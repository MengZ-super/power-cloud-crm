package com.kurise.dlyk.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Data
@Schema(description = "客户备注新增/修改DTO")
public class CustomerRemarkAddOrUpdateDTO implements Serializable {
    @Schema(description = "备注ID（新增时不传，修改时必传）", example = "1")
    private Integer id;

    @Schema(description = "客户ID", example = "1001", required = true)
    private Integer customerId;

    @Schema(description = "跟踪方式ID", example = "2", required = true)
    private Integer noteWayId;

    @Schema(description = "跟踪内容", example = "客户对产品A表示满意，考虑购买", required = true)
    private String noteContent;
}