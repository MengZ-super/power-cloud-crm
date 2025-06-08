package com.kurise.dlyk.mapper;

import com.kurise.dlyk.pojo.TPermission;
import com.kurise.dlyk.vo.RolePermissionRespVO;
import com.kurise.dlyk.vo.SysPermissionRespVO;
import org.apache.ibatis.annotations.Select;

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

    List<RolePermissionRespVO> selectPermissionByUserId(Integer userId);

    // 查询所有权限
    @Select("SELECT * FROM t_permission ORDER BY order_no ")
    List<SysPermissionRespVO> findAll();

    // 根据父ID查询子权限
    @Select("SELECT * FROM t_permission WHERE parent_id = #{parentId} ORDER BY order_no")
    List<SysPermissionRespVO> findByParentId(Integer parentId);
}