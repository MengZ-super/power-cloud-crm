package com.kurise.dlyk.mapper;

import com.kurise.dlyk.pojo.TPermission;

import java.util.List;

public interface TPermissionMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(TPermission record);

    int insertSelective(TPermission record);

    TPermission selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(TPermission record);

    int updateByPrimaryKey(TPermission record);

    /**
     * 查询当前角色权限
     * @param userId
     * @return
     */
    List<TPermission> selectMenuPermissionsByUserId(Integer userId);

    /**
     * 查询当前角色按钮权限
     * @param userId
     * @return
     */
    List<TPermission> selectButtonPermissionByUserId(Integer userId);
}