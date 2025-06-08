package com.kurise.dlyk.controller;

import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.dto.request.RoleAddDTO;
import com.kurise.dlyk.dto.request.RoleUpdateDTO;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/role")
public class RoleController {

    @Autowired
    private RoleService roleService;

    /**
     * 角色列表分页查询
     * @param dto
     * @return
     */
    @GetMapping
    public ResponseResult list(BasePageQueryDto dto) {
        return roleService.listByPage(dto);
    }

    /**
     * 新增角色
     */
    @PostMapping("/add")
    public ResponseResult add(@RequestBody RoleAddDTO dto) {
        return roleService.addRole(dto);
    }

    /**
     * 修改角色
     */
    @PutMapping
    public ResponseResult update(@RequestBody RoleUpdateDTO dto) {
        return roleService.updateRoleById(dto);
    }

    /**
     * 根据id查询角色
     */
    @GetMapping("/{id}")
    public ResponseResult getRoleById(@PathVariable Integer id) {
        return roleService.getById(id);
    }

    /**
     * 删除角色
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public ResponseResult delete(@PathVariable Integer id) {
        return roleService.deleteById(id);
    }

}
