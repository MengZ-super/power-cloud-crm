package com.kurise.dlyk.pojo;

import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 用户角色关系表
 * t_user_role
 */
@Data
@Schema(description = "用户角色关系实体")
public class TUserRole implements Serializable {
    @Schema(description = "主键ID", example = "1")
    private Integer id;

    @Schema(description = "用户ID", example = "1001", required = true)
    private Integer userId;

    @Schema(description = "角色ID", example = "1", required = true)
    private Integer roleId;

    private static final long serialVersionUID = 1L;
}