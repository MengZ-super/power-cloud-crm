package com.kurise.dlyk.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
@Schema(description = "交易更新请求DTO")
public class TranUpdateReqDTO implements Serializable {
    @Schema(description = "交易ID", example = "1", required = true)
    private Integer id;

    @Schema(description = "交易金额(万元)", example = "50.5", required = true)
    private BigDecimal money;

    @Schema(description = "预计成交日期", example = "2023-12-31", required = true)
    private Date expectedDate;

    @Schema(description = "交易所处阶段(字典值)", example = "2", required = true)
    private Integer stage;

    @Schema(description = "交易描述", example = "客户已支付定金")
    private String description;

    @Schema(description = "下次联系时间", example = "2023-11-15 14:00:00")
    private Date nextContactTime;
}