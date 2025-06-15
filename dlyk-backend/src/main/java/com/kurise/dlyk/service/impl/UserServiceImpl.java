package com.kurise.dlyk.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.dto.request.UserAddOrUpdateDTO;
import com.kurise.dlyk.dto.request.UserPasswordUpdateDTO;
import com.kurise.dlyk.enums.CodeEnum;
import com.kurise.dlyk.mapper.TPermissionMapper;
import com.kurise.dlyk.mapper.TRoleMapper;
import com.kurise.dlyk.mapper.TUserMapper;
import com.kurise.dlyk.mapper.TUserRoleMapper;
import com.kurise.dlyk.pojo.TPermission;
import com.kurise.dlyk.pojo.TRole;
import com.kurise.dlyk.pojo.TUser;
import com.kurise.dlyk.result.PageResponseResult;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.UserService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.apache.commons.lang3.StringUtils;


import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private TUserMapper tUserMapper;

    @Autowired
    private TUserRoleMapper tUserRoleMapper;

    @Autowired
    private TRoleMapper tRoleMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private TPermissionMapper permissionMapper;

    /**
     * 根据用户名查询用户信息
     *
     * @param loginAct
     * @return
     * @throws UsernameNotFoundException
     */
    @Override
    public UserDetails loadUserByUsername(String loginAct) throws UsernameNotFoundException {
        LambdaQueryWrapper<TUser> wrapper = new LambdaQueryWrapper<TUser>().eq(TUser::getLoginAct, loginAct);
        TUser tUser = tUserMapper.selectOne(wrapper);
        if (tUser == null) {
            throw new UsernameNotFoundException("登录账号不存在");
        }

        // 1. 查询当前用户的角色
        Integer roleId = tUserRoleMapper.selectRoleByUserId(tUser.getId());
        // 1.1 查询角色列表
        List<TRole> tRoleList = tRoleMapper.selectList(new LambdaQueryWrapper<>(TRole.class)
                .eq(TRole::getId, roleId));
        // 1.2 角色名称字符串列表
        List<String> roleNameList = tRoleList.stream().map(TRole::getRoleName).toList();
        tUser.setRoleList(roleNameList);

        // 2. 查询当前用户的菜单权限
        List<TPermission> menuPermissionList = permissionMapper.selectMenuPermissionsByUserId(tUser.getId());
        // List<String> permissionNameList = menuPermissionList.stream().map(TPermission::getName).toList();
        // tUser.setPermissionList(permissionNameList);
        tUser.setMenuPermissionList(menuPermissionList);

        // 3. 查询当前用户的功能权限（也就是按钮）
        List<TPermission> buttonPermissionList = permissionMapper.selectButtonPermissionByUserId(tUser.getId());
        List<String> stringsButton = buttonPermissionList.stream().map(TPermission::getCode).toList();
        tUser.setPermissionList(stringsButton);

        return tUser;
    }

    /**
     * 用户分页查询
     *
     * @param pageQueryDto
     * @return
     */
    @Override
    @Cacheable(
            value = "user:list:page",
            key = "'page:' + #pageQueryDto.page + ':size:' + #pageQueryDto.pageSize"
    )
    public PageResponseResult selectPage(BasePageQueryDto pageQueryDto) {
        if (pageQueryDto == null) {
            throw new RuntimeException(CodeEnum.PAGE_IS_EMPTY.getMsg());
        }
        pageQueryDto.checkParam();

        // 分页参数
        Page<TUser> tUserPage = new Page<>(pageQueryDto.getPage(), pageQueryDto.getPageSize());

        // 从SpringSecurity上下文中获取当前登录用户信息
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        TUser user = (TUser) authentication.getPrincipal();

        LambdaQueryWrapper<TUser> queryWrapper = new LambdaQueryWrapper<>();

        // 如果不是管理员则查询自己的信息;
        if (!isAdmin(user)) {
            queryWrapper.eq(TUser::getId, user.getId());
        }
        // 分页查询
        Page<TUser> paged = tUserMapper.selectPage(tUserPage, queryWrapper);
        PageResponseResult result = new PageResponseResult();

        result.setCurrentPage(paged.getCurrent());
        result.setRecords(paged.getRecords());
        result.setPageSize(paged.getSize());
        result.setTotal(paged.getTotal());

        return result;
    }

    private boolean isAdmin(TUser user) {
        Integer roleId = tUserRoleMapper.selectRoleByUserId(user.getId());
        return tRoleMapper.selectById(roleId).getRole().equals("admin");
    }

    @Override
    public TUser getById(Integer id) {
        if (id == null) {
            throw new RuntimeException(CodeEnum.PARAMS_IS_EMPTY.getMsg());
        }
        TUser tUser = tUserMapper.selectById(id);
        if (tUser == null) {
            throw new RuntimeException(CodeEnum.DATA_ACCESS_EXCEPTION.getMsg());
        }
        tUser = tUserMapper.selectUserWithCreatorAndEditor(id);
        return tUser;
    }

    @Override
    public void addUser(UserAddOrUpdateDTO userAddOrUpdateDto) {
        if (userAddOrUpdateDto == null) {
            throw new RuntimeException(CodeEnum.PARAMS_IS_EMPTY.getMsg());
        }
        // 防止主键重复
        userAddOrUpdateDto.setId(null);
        TUser tUser = new TUser();
        BeanUtils.copyProperties(userAddOrUpdateDto, tUser);
        tUser.setLoginPwd(passwordEncoder.encode(tUser.getLoginPwd()));
        int insert = tUserMapper.insert(tUser);
        if (insert != 1) {
            throw new RuntimeException(CodeEnum.DATA_ACCESS_EXCEPTION.getMsg());
        }
    }

    @Override
    @CacheEvict(value = "user:list:page", allEntries = true)
    public boolean updateUser(UserAddOrUpdateDTO dto) {
        if (dto == null || dto.getId() == null) {
            throw new RuntimeException(CodeEnum.PARAMS_IS_EMPTY.getMsg());
        }

        // 2. 获取原始用户数据
        TUser originalUser = tUserMapper.selectById(dto.getId());
        if (originalUser == null) {
            throw new RuntimeException(CodeEnum.DATA_NOT_EXIST.getMsg());
        }

        // 3. 检查敏感字段(账号和密码)变更
        boolean isCriticalUpdate =
                !StringUtils.equals(dto.getLoginAct(), originalUser.getLoginAct()) ||
                        !StringUtils.equals(dto.getLoginPwd(), originalUser.getLoginPwd());

        BeanUtils.copyProperties(dto, originalUser);

        int update = tUserMapper.updateById(originalUser);
        if (update <= 0) {
            throw new RuntimeException(CodeEnum.DATA_ACCESS_EXCEPTION.getMsg());
        }
        return isCriticalUpdate;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteUserById(Integer id) {
        if (id == null) {
            throw new RuntimeException(CodeEnum.PARAMS_IS_EMPTY.getMsg());
        }
        TUser tUser = tUserMapper.selectById(id);
        if (Optional.ofNullable(tUser).isPresent()) {
            tUserMapper.deleteById(tUser.getId());
        } else {
            throw new RuntimeException(CodeEnum.DATA_ACCESS_EXCEPTION.getMsg());
        }
    }

    /**
     * 批量删除用户
     *
     * @param ids
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @CacheEvict(value = "user:list:page", allEntries = true)
    public ResponseResult batchDelUser(List<Integer> ids) {
        ids.forEach(id -> {
            TUser tUser = tUserMapper.selectById(id);
            if (tUser.getAccountEnabled() == 1) {
                ResponseResult.FAIL(CodeEnum.ACCOUNT_IS_ENABLE_NOT_DELETE);
            }
        });
        // 批量删除
        int i = tUserMapper.deleteByIds(ids);
        if (i != ids.size()) {
            return ResponseResult.FAIL(CodeEnum.DATA_ACCESS_EXCEPTION);
        }
        return ResponseResult.OK();
    }

    /**
     * 更新密码
     *
     * @param dto
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public ResponseResult updatePwd(UserPasswordUpdateDTO dto) {

        String oldPassword = dto.getOldPassword();

        // 去空格处理
        String newPassword = dto.getNewPassword().trim();
        String confirmPassword = dto.getConfirmPassword().trim();

        // 1. 参数校验
        if (StringUtils.isAnyBlank(oldPassword, newPassword, confirmPassword)) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }

        // 2. 获取当前用户信息
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        TUser tUser = (TUser) authentication.getPrincipal();
        if (tUser == null) {
            return ResponseResult.FAIL(CodeEnum.DATA_NOT_EXIST);
        }

        // 3. 校验旧密码是否正确（与数据库对比）
        if (!passwordEncoder.matches(oldPassword, tUser.getLoginPwd())) {
            return ResponseResult.FAIL(CodeEnum.OLD_PASSWORD_IS_ERROR);
        }

        // 4. 校验新旧密码是否相同
        if (passwordEncoder.matches(newPassword, tUser.getLoginPwd())) {
            return ResponseResult.FAIL(CodeEnum.NEW_PASSWORD_SAME_AS_OLD);
        }

        // 5. 校验新密码与确认密码是否一致
        if (!newPassword.equals(confirmPassword)) {
            return ResponseResult.FAIL(CodeEnum.N_C_PASSWORD_IS_NOT_SAME);
        }
        // 6. 只更新密码
        tUser.setLoginPwd(passwordEncoder.encode(newPassword));
        LambdaUpdateWrapper<TUser> wrapper = new LambdaUpdateWrapper<TUser>().eq(TUser::getId, tUser.getId())
                .set(TUser::getLoginPwd, tUser.getLoginPwd());

        return tUserMapper.update(tUser, wrapper) > 0
                ? ResponseResult.OK()
                : ResponseResult.FAIL(CodeEnum.DATA_ACCESS_EXCEPTION);
    }

}
