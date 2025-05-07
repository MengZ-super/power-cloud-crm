package com.kurise.dlyk.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kurise.dlyk.pojo.TUser;

public interface TUserMapper extends BaseMapper<TUser> {
    TUser selectUserWithCreatorAndEditor(Integer id);
}