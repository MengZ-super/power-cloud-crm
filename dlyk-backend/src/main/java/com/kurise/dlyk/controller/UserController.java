package com.kurise.dlyk.controller;

import com.kurise.dlyk.dto.PageQueryDto;
import com.kurise.dlyk.pojo.TUser;
import com.kurise.dlyk.result.PageResponseResult;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping("/list")
    public ResponseResult list(PageQueryDto pageQueryDto) {
        PageResponseResult pageResponseResult = userService.selectPage(pageQueryDto);
        return ResponseResult.OK(pageResponseResult);
    }

    @GetMapping("/{id}")
    public ResponseResult getUserById(@PathVariable("id") Integer id) {
        TUser user = userService.getById(id);
        return ResponseResult.OK(user);
    }
}
