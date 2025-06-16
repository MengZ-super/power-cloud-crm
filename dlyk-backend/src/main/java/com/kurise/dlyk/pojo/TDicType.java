package com.kurise.dlyk.pojo;

import java.io.Serializable;
import java.util.List;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 字典类型表
 * t_dic_type
 */
@Data
@Schema(description = "字典类型实体")
public class TDicType implements Serializable {
    @Schema(description = "主键，自动增长，字典类型ID", example = "1")
    private Integer id;

    @Schema(description = "字典类型代码", example = "gender", required = true)
    private String typeCode;

    @Schema(description = "字典类型名称", example = "性别", required = true)
    private String typeName;

    @Schema(description = "备注信息", example = "性别字典类型")
    private String remark;

    @Schema(description = "关联的字典值集合")
    @TableField(exist = false)
    private List<TDicValue> dicValues;

    private static final long serialVersionUID = 1L;
}