package com.kurise.dlyk.pojo;

import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 字典值表
 * t_dic_value
 */
@NoArgsConstructor
@Data
public class TDicValue implements Serializable {
    /**
     * 主键，自动增长，字典值ID
     */
    private Integer id;

    /**
     * 字典类型代码
     */
    private String typeCode;

    /**
     * 字典值
     */
    private String typeValue;

    /**
     * 字典值排序
     */
    @TableField("`order`")
    private Integer order;

    /**
     * 备注
     */
    private String remark;

    private static final long serialVersionUID = 1L;
}