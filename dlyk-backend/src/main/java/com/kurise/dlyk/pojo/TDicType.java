package com.kurise.dlyk.pojo;

import java.io.Serializable;
import java.util.List;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

/**
 * 字典类型表
 * t_dic_type
 */
@Data
public class TDicType implements Serializable {
    /**
     * 主键，自动增长，字典类型ID
     */
    private Integer id;

    /**
     * 字典类型代码
     */
    private String typeCode;

    /**
     * 字典类型名称
     */
    private String typeName;

    /**
     * 备注
     */
    private String remark;

    /**
     *
     * 字典值集合
     */
    @TableField(exist = false)
    private List<TDicValue> dicValues;

    private static final long serialVersionUID = 1L;
}