package com.kurise.dlyk.controller;

import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.dto.request.UserAddOrUpdateDTO;
import com.kurise.dlyk.dto.request.UserPasswordUpdateDTO;
import com.kurise.dlyk.pojo.TUser;
import com.kurise.dlyk.result.PageResponseResult;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.UserService;
import org.springframework.beans.BeanUtils;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * 获取用户信息
     *
     * @param authentication
     * @return
     */
    @GetMapping("/info")
    public ResponseResult getUserInfo(Authentication authentication) {
        // 返回的是 SecurityContext 中缓存的用户信息（登录时存储的副本），不会实时查询数据库。
        TUser principal = (TUser) authentication.getPrincipal();

        // 2. 从数据库重新查询最新数据 不可以直接拷贝全部 否则丢失部分数据
        TUser latestUser = userService.getById(principal.getId());
        principal.setLoginAct(latestUser.getLoginAct());
        principal.setLoginPwd(latestUser.getLoginPwd());
        principal.setName(latestUser.getName());
        principal.setPhone(latestUser.getPhone());
        principal.setEmail(latestUser.getEmail());

        return ResponseResult.OK(principal);
    }

    /**
     * 免密登录
     *
     * @return
     */
    @GetMapping("/freeLogin")
    public ResponseResult freeLogin() {
        return ResponseResult.OK();
    }

    /**
     * 注销登录
     *
     * @return
     */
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

    /**
     * 根据id查询用户
     *
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public ResponseResult getUserById(@PathVariable("id") Integer id) {
        TUser tuser = userService.getById(id);
        return ResponseResult.OK(tuser);
    }

    /**
     * 添加用户
     *
     * @param userAddOrUpdateDto
     * @return
     */
    @PostMapping
    public ResponseResult addUser(@RequestBody UserAddOrUpdateDTO userAddOrUpdateDto) {
        userService.addUser(userAddOrUpdateDto);
        return ResponseResult.OK("添加成功");
    }

    /**
     * 更新用户
     *
     * @return
     */
    @PutMapping
    public ResponseResult updateUser(@RequestBody UserAddOrUpdateDTO userAddOrUpdateDto) {
        boolean isCriticalUpdate = userService.updateUser(userAddOrUpdateDto);
        // 201 Created状态码表示服务器已成功处理了请求，并且创建了新的资源
        return isCriticalUpdate ? ResponseResult.OK(201, "需要重新登录") : ResponseResult.OK("更新成功");
    }

    /**
     * 单个删除用户
     *
     * @return
     */
    @DeleteMapping("/{id}")
    public ResponseResult deleteUser(@PathVariable("id") Integer id) {
        userService.deleteUserById(id);
        return ResponseResult.OK("删除成功");
    }

    /**
     * 批量删除
     *
     * @return
     */
    @DeleteMapping("/batchDelete")
    public ResponseResult batchDeleteUser(@RequestBody List<Integer> ids) {
        return userService.batchDelUser(ids);
    }

    /**
     * 更新密码
     *
     * @return
     */
    @PutMapping("/pwd")
    public ResponseResult updatePwd(@RequestBody UserPasswordUpdateDTO dto) {
        return userService.updatePwd(dto);
    }
}
