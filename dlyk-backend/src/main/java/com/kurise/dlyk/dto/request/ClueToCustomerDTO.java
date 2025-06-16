package com.kurise.dlyk.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

@Data
@Schema(description = "线索转换客户DTO")
public class ClueToCustomerDTO {
    @Schema(description = "线索ID", example = "1", required = true)
    private Integer clueId;

    @Schema(description = "意向产品编号", example = "1001", required = true)
    private Integer product;

    @Schema(description = "客户描述", example = "高净值客户，意向强烈")
    private String description;

    @Schema(description = "下次联系时间", example = "2023-12-31 14:00:00")
    private Date nextContactTime;
}