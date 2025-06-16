package com.kurise.dlyk.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Data
@Schema(description = "角色更新DTO")
public class RoleUpdateDTO implements Serializable {
    @Schema(description = "角色ID", example = "1", required = true)
    private Integer id;

    @Schema(description = "角色名称", example = "管理员", required = true)
    private String roleName;

    @Schema(description = "角色标识", example = "admin", required = true)
    private String role;

    @Schema(description = "角色描述", example = "系统管理员角色")
    private String description;
}