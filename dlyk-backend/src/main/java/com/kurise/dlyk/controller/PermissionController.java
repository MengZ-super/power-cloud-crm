package com.kurise.dlyk.controller;

import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.PermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/permission")
public class PermissionController {

    @Autowired
    private PermissionService permissionService;

    /**
     * 获取角色权限列表-树形
     */
    @GetMapping("/{userId}")
    public ResponseResult getPermission(@PathVariable Integer userId) {
        return permissionService.getPermission(userId);
    }

    @GetMapping("/tree")
    public ResponseResult getPermissionTree() {
        return ResponseResult.OK(permissionService.getPermissionTree());
    }
}
