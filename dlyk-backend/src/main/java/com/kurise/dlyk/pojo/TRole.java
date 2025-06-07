package com.kurise.dlyk.pojo;

import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

/**
 * 角色表
 * t_role
 */
@Data
public class TRole implements Serializable {
    @TableId(type = IdType.AUTO)
    private Integer id;

    @TableField("role")
    private String role;

    @TableField("role_name")
    private String roleName;

    @TableField("description")
    private String description;

    private static final long serialVersionUID = 1L;
}