package com.kurise.dlyk.pojo;

import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 角色权限关系表
 * t_role_permission
 */
@Data
@Schema(description = "角色权限关系实体")
public class TRolePermission implements Serializable {
    @Schema(description = "主键ID", example = "1")
    private Integer id;

    @Schema(description = "角色ID", example = "1", required = true)
    private Integer roleId;

    @Schema(description = "权限ID", example = "2", required = true)
    private Integer permissionId;

    private static final long serialVersionUID = 1L;
}