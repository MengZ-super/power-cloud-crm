package com.kurise.dlyk.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@Schema(description = "产品新增/修改DTO")
public class ProductAddOrUpdateDTO implements Serializable {
    @Schema(description = "产品ID（新增时不传，修改时必传）", example = "1")
    private Integer id;

    @Schema(description = "产品名称", example = "豪华SUV", required = true)
    private String name;

    @Schema(description = "官方指导起始价（万元）", example = "30.5", required = true)
    private BigDecimal guidePriceS;

    @Schema(description = "官方指导最高价（万元）", example = "45.8", required = true)
    private BigDecimal guidePriceE;

    @Schema(description = "经销商报价（万元）", example = "42.0")
    private BigDecimal quotation;

    @Schema(description = "产品状态（0在售，1售罄）", example = "0", required = true)
    private Integer state;
}