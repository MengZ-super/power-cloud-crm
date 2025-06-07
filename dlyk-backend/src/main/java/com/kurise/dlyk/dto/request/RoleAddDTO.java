package com.kurise.dlyk.dto.request;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class RoleAddDTO implements Serializable {
    /**
     * 主键
     */
    private Integer id;
    /**
     * 角色名称
     */
    private String roleName;
    /**
     * 角色标识
     */
    private String role;
    /**
     * 角色描述
     */
    private String description;
    /**
     * 权限ID数组
     */
    private List<Integer> permissionIds;
}
