package com.kurise.dlyk.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kurise.dlyk.dto.PageQueryDto;
import com.kurise.dlyk.enums.CodeEnum;
import com.kurise.dlyk.mapper.TUserMapper;
import com.kurise.dlyk.pojo.TUser;
import com.kurise.dlyk.result.PageResponseResult;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private TUserMapper tUserMapper;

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
        return tUserMapper.selectById(id);
    }

}
