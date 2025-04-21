package com.kurise.dlyk.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kurise.dlyk.dto.PageQueryDto;
import com.kurise.dlyk.dto.UserDto;
import com.kurise.dlyk.enums.CodeEnum;
import com.kurise.dlyk.mapper.TUserMapper;
import com.kurise.dlyk.pojo.TUser;
import com.kurise.dlyk.result.PageResponseResult;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.UserService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private TUserMapper tUserMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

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
        return tUser;
    }

    /**
     * 用户分页查询
     *
     * @param pageQueryDto
     * @return
     */
    @Override
    public PageResponseResult selectPage(PageQueryDto pageQueryDto) {
        if (pageQueryDto == null) {
            throw new RuntimeException(CodeEnum.PAGE_IS_EMPTY.getMsg());
        }
        pageQueryDto.checkParam();

        Page<TUser> tUserPage = new Page<>(pageQueryDto.getPage(), pageQueryDto.getPageSize());
        Page<TUser> paged = tUserMapper.selectPage(tUserPage, null);
        PageResponseResult result = new PageResponseResult();

        result.setCurrentPage(paged.getCurrent());
        result.setRecords(paged.getRecords());
        result.setPageSize(paged.getSize());
        result.setTotal(paged.getTotal());

        return result;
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
    public void addUser(UserDto userDto) {
        if (userDto == null) {
            throw new RuntimeException(CodeEnum.PARAMS_IS_EMPTY.getMsg());
        }
        // 防止主键重复
        userDto.setId(null);
        TUser tUser = new TUser();
        BeanUtils.copyProperties(userDto, tUser);
        tUser.setLoginPwd(passwordEncoder.encode(tUser.getLoginPwd()));
        int insert = tUserMapper.insert(tUser);
        if (insert != 1) {
            throw new RuntimeException(CodeEnum.DATA_ACCESS_EXCEPTION.getMsg());
        }
    }

    @Override
    public void updateUser(UserDto userDto) {
        if (userDto == null) {
            throw new RuntimeException(CodeEnum.PARAMS_IS_EMPTY.getMsg());
        }
        TUser tUser = new TUser();
        BeanUtils.copyProperties(userDto, tUser);
        int update = tUserMapper.updateById(tUser);
        if (update != 1) {
            throw new RuntimeException(CodeEnum.DATA_ACCESS_EXCEPTION.getMsg());
        }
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
    public ResponseResult batchDelUser(List<Integer> ids) {
        ids.forEach(id -> {
            TUser tUser = tUserMapper.selectById(id);
            if (tUser.getAccountEnabled() == 1) {
                ResponseResult.FAIL(CodeEnum.ACCOUNT_IS_ENABLE_NOT_DELETE);
            }
        });
        // 批量删除
        int i = tUserMapper.deleteByIds(ids);
        if (i == 0) {
            return ResponseResult.FAIL(CodeEnum.DATA_ACCESS_EXCEPTION);
        }
        return ResponseResult.OK();
    }

}
