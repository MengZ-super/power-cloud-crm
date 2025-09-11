package com.kurise.dlyk.controller.system;

import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.dto.request.RoleAddDTO;
import com.kurise.dlyk.dto.request.RoleUpdateDTO;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.RoleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/role")
@Tag(name = "角色管理")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @GetMapping
    @Operation(summary = "角色分页查询")
    public ResponseResult list(
            @Parameter(description = "分页查询参数", required = true) BasePageQueryDto dto) {
        return roleService.listByPage(dto);
    }

    @PostMapping("/add")
    @Operation(summary = "新增角色")
    public ResponseResult add(
            @RequestBody @Parameter(description = "角色信息", required = true) RoleAddDTO dto) {
        return roleService.addRole(dto);
    }

    @PutMapping
    @Operation(summary = "修改角色")
    public ResponseResult update(
            @RequestBody @Parameter(description = "角色信息", required = true) RoleUpdateDTO dto) {
        return roleService.updateRoleById(dto);
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询角色")
    public ResponseResult getRoleById(
            @PathVariable @Parameter(description = "角色ID", example = "1", required = true) Integer id) {
        return roleService.getById(id);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除角色")
    public ResponseResult delete(
            @PathVariable @Parameter(description = "角色ID", example = "1", required = true) Integer id) {
        return roleService.deleteById(id);
    }
}