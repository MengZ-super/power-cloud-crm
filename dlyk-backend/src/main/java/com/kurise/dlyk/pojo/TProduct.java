package com.kurise.dlyk.pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 产品表
 * t_product
 */
@NoArgsConstructor
@Data
@Schema(description = "产品实体")
public class TProduct implements Serializable {
    @Schema(description = "主键，自动增长，产品ID", example = "1")
    private Integer id;

    @Schema(description = "产品名称", example = "豪华SUV", required = true)
    private String name;

    @Schema(description = "官方指导起始价(万元)", example = "30.5", required = true)
    private BigDecimal guidePriceS;

    @Schema(description = "官方指导最高价(万元)", example = "45.8", required = true)
    private BigDecimal guidePriceE;

    @Schema(description = "经销商报价(万元)", example = "42.0")
    private BigDecimal quotation;

    @Schema(description = "产品状态(0-在售,1-售罄)", example = "0", required = true)
    private Integer state;

    @Schema(description = "创建时间", example = "2023-01-01 12:00:00")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date createTime;

    @Schema(description = "创建人ID", example = "1001")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Integer createBy;

    @Schema(description = "编辑时间", example = "2023-01-02 14:30:00")
    @TableField(fill = FieldFill.UPDATE)
    private Date editTime;

    @Schema(description = "编辑人ID", example = "1002")
    @TableField(fill = FieldFill.UPDATE)
    private Integer editBy;

    private static final long serialVersionUID = 1L;
}