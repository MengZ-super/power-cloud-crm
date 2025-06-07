package com.kurise.dlyk.vo;


import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 角色权限返回 VO
 */
@Data
public class RolePermissionRespVO implements Serializable {
    Integer id;
    String name;
    String type;
    String icon;
    List<RolePermissionRespVO> children;
}
