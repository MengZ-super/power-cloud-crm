package com.kurise.dlyk.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kurise.dlyk.pojo.TUserRole;
import org.apache.ibatis.annotations.Select;

public interface TUserRoleMapper extends BaseMapper<TUserRole> {
    int deleteByPrimaryKey(Integer id);

    int insert(TUserRole record);

    int insertSelective(TUserRole record);

    TUserRole selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(TUserRole record);

    int updateByPrimaryKey(TUserRole record);

    @Select("select t_user_role.role_id from t_user_role where user_id = #{id}")
    Integer selectRoleByUserId(Integer id);
}