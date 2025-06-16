package com.kurise.dlyk.pojo;

import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 角色表
 * t_role
 */
@Data
@Schema(description = "角色实体")
public class TRole implements Serializable {
    @Schema(description = "角色ID", example = "1")
    @TableId(type = IdType.AUTO)
    private Integer id;

    @Schema(description = "角色标识", example = "admin", required = true)
    @TableField("role")
    private String role;

    @Schema(description = "角色名称", example = "管理员", required = true)
    @TableField("role_name")
    private String roleName;

    @Schema(description = "角色描述", example = "系统管理员角色")
    @TableField("description")
    private String description;

    private static final long serialVersionUID = 1L;
}