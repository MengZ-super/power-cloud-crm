package com.kurise.dlyk.pojo;

import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 字典值表
 * t_dic_value
 */
@NoArgsConstructor
@Data
@Schema(description = "字典值实体")
public class TDicValue implements Serializable {
    @Schema(description = "主键，自动增长，字典值ID", example = "1")
    private Integer id;

    @Schema(description = "字典类型代码", example = "gender", required = true)
    private String typeCode;

    @Schema(description = "字典值", example = "1", required = true)
    private String typeValue;

    @Schema(description = "排序值", example = "1")
    @TableField("`order`")
    private Integer order;

    @Schema(description = "备注信息", example = "性别-男")
    private String remark;

    private static final long serialVersionUID = 1L;
}