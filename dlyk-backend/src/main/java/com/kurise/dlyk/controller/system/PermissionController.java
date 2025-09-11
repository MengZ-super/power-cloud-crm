package com.kurise.dlyk.controller.system;

import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.PermissionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/permission")
@Tag(name = "权限管理")
public class PermissionController {

    @Autowired
    private PermissionService permissionService;

    @GetMapping("/{userId}")
    @Operation(summary = "获取用户权限列表(树形)")
    public ResponseResult getPermission(
            @PathVariable @Parameter(description = "用户ID", example = "1", required = true) Integer userId) {
        return permissionService.getPermission(userId);
    }

    @GetMapping("/tree")
    @Operation(summary = "获取所有权限树形结构")
    public ResponseResult getPermissionTree() {
        return ResponseResult.OK(permissionService.getPermissionTree());
    }
}
