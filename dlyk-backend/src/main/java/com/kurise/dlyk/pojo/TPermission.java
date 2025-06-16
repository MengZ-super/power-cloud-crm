package com.kurise.dlyk.pojo;

import java.io.Serializable;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 权限表
 * t_permission
 */
@Data
@Schema(description = "权限实体")
public class TPermission implements Serializable {
    @Schema(description = "权限ID", example = "1")
    private Integer id;

    @Schema(description = "权限名称", example = "用户管理", required = true)
    private String name;

    @Schema(description = "权限编码", example = "user:manage", required = true)
    private String code;

    @Schema(description = "权限URL", example = "/user/**")
    private String url;

    @Schema(description = "权限类型(menu/button)", example = "menu", required = true)
    private String type;

    @Schema(description = "父权限ID", example = "0")
    private Integer parentId;

    @Schema(description = "排序序号", example = "1")
    private Integer orderNo;

    @Schema(description = "菜单图标", example = "el-icon-user")
    private String icon;

    @Schema(description = "Vue组件名称", example = "UserManage")
    private String component;

    @Schema(description = "子权限列表")
    private List<TPermission> subPermissionList;

    private static final long serialVersionUID = 1L;
}