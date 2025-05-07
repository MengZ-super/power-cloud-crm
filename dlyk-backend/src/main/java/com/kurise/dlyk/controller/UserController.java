package com.kurise.dlyk.controller;

import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.dto.request.UserAddOrUpdateDTO;
import com.kurise.dlyk.pojo.TUser;
import com.kurise.dlyk.result.PageResponseResult;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/info")
    public ResponseResult getUserInfo(Authentication authentication) {
        TUser principal = (TUser) authentication.getPrincipal();
        return ResponseResult.OK(principal);
    }

    @GetMapping("/freeLogin")
    public ResponseResult freeLogin() {
        return ResponseResult.OK();
    }

    @GetMapping("/logout")
    public ResponseResult logout() {
        return ResponseResult.OK("注销登录");
    }

    /**
     * 分页查询用户列表
     *
     * @param pageQueryDto
     * @return
     */
    @GetMapping("/list")
    public ResponseResult list(BasePageQueryDto pageQueryDto) {
        PageResponseResult pageResponseResult = userService.selectPage(pageQueryDto);
        return ResponseResult.OK(pageResponseResult);
    }

    @GetMapping("/{id}")
    public ResponseResult getUserById(@PathVariable("id") Integer id) {
        TUser tuser = userService.getById(id);
        return ResponseResult.OK(tuser);
    }

    @PostMapping
    public ResponseResult addUser(@RequestBody UserAddOrUpdateDTO userAddOrUpdateDto) {
        userService.addUser(userAddOrUpdateDto);
        return ResponseResult.OK("添加成功");
    }

    @PutMapping
    public ResponseResult updateUser(@RequestBody UserAddOrUpdateDTO userAddOrUpdateDto) {
        userService.updateUser(userAddOrUpdateDto);
        return ResponseResult.OK("修改成功");
    }

    @DeleteMapping("/{id}")
    public ResponseResult deleteUser(@PathVariable("id") Integer id) {
        userService.deleteUserById(id);
        return ResponseResult.OK("删除成功");
    }

    @DeleteMapping("/batchDelete")
    public ResponseResult batchDeleteUser(@RequestBody List<Integer> ids) {
        return userService.batchDelUser(ids);
    }
}
