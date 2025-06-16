package com.kurise.dlyk.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
@Schema(description = "角色新增DTO")
public class RoleAddDTO implements Serializable {
    @Schema(description = "角色ID（新增时不传）", example = "1")
    private Integer id;

    @Schema(description = "角色名称", example = "管理员", required = true)
    private String roleName;

    @Schema(description = "角色标识", example = "admin", required = true)
    private String role;

    @Schema(description = "角色描述", example = "系统管理员角色")
    private String description;

    @Schema(description = "权限ID数组", example = "[1,2,3]", required = true)
    private List<Integer> permissionIds;
}
