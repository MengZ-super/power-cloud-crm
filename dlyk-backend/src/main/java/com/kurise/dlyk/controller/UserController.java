package com.kurise.dlyk.controller;

import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.dto.request.UserAddOrUpdateDTO;
import com.kurise.dlyk.dto.request.UserPasswordUpdateDTO;
import com.kurise.dlyk.pojo.TUser;
import com.kurise.dlyk.result.PageResponseResult;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.BeanUtils;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@Tag(name = "用户管理")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/info")
    @Operation(summary = "获取当前用户信息")
    public ResponseResult getUserInfo(Authentication authentication) {
        TUser principal = (TUser) authentication.getPrincipal();
        TUser latestUser = userService.getById(principal.getId());
        principal.setLoginAct(latestUser.getLoginAct());
        principal.setLoginPwd(latestUser.getLoginPwd());
        principal.setName(latestUser.getName());
        principal.setPhone(latestUser.getPhone());
        principal.setEmail(latestUser.getEmail());
        return ResponseResult.OK(principal);
    }

    @GetMapping("/freeLogin")
    @Operation(summary = "免密登录")
    public ResponseResult freeLogin() {
        return ResponseResult.OK();
    }

    @GetMapping("/logout")
    @Operation(summary = "注销登录")
    public ResponseResult logout() {
        return ResponseResult.OK("注销登录");
    }

    @GetMapping("/list")
    @Operation(summary = "分页查询用户列表")
    public ResponseResult list(
            @Parameter(description = "分页查询参数", required = true) BasePageQueryDto pageQueryDto) {
        PageResponseResult pageResponseResult = userService.selectPage(pageQueryDto);
        return ResponseResult.OK(pageResponseResult);
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询用户")
    public ResponseResult getUserById(
            @PathVariable("id") @Parameter(description = "用户ID", example = "1", required = true) Integer id) {
        TUser tuser = userService.getById(id);
        return ResponseResult.OK(tuser);
    }

    @PostMapping
    @Operation(summary = "添加用户")
    public ResponseResult addUser(
            @RequestBody @Parameter(description = "用户信息", required = true) UserAddOrUpdateDTO userAddOrUpdateDto) {
        userService.addUser(userAddOrUpdateDto);
        return ResponseResult.OK("添加成功");
    }

    @PutMapping
    @Operation(summary = "更新用户信息")
    public ResponseResult updateUser(
            @RequestBody @Parameter(description = "用户信息", required = true) UserAddOrUpdateDTO userAddOrUpdateDto) {
        boolean isCriticalUpdate = userService.updateUser(userAddOrUpdateDto);
        return isCriticalUpdate ? ResponseResult.OK(201, "需要重新登录") : ResponseResult.OK("更新成功");
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除用户")
    public ResponseResult deleteUser(
            @PathVariable("id") @Parameter(description = "用户ID", example = "1", required = true) Integer id) {
        userService.deleteUserById(id);
        return ResponseResult.OK("删除成功");
    }

    @DeleteMapping("/batchDelete")
    @Operation(summary = "批量删除用户")
    public ResponseResult batchDeleteUser(
            @RequestBody @Parameter(description = "用户ID列表", example = "[1,2,3]", required = true) List<Integer> ids) {
        return userService.batchDelUser(ids);
    }

    @PutMapping("/pwd")
    @Operation(summary = "修改密码")
    public ResponseResult updatePwd(
            @RequestBody @Parameter(description = "密码修改信息", required = true) UserPasswordUpdateDTO dto) {
        return userService.updatePwd(dto);
    }
}
