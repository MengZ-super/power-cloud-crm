package com.kurise.dlyk.service;

import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.dto.request.RoleAddDTO;
import com.kurise.dlyk.dto.request.RoleUpdateDTO;
import com.kurise.dlyk.result.ResponseResult;

public interface RoleService {
    /**
     * 分页查询
     * @param dto
     * @return
     */
    ResponseResult listByPage(BasePageQueryDto dto);
    /**
     * 新增角色
     */
    ResponseResult addRole(RoleAddDTO dto);
    /**
     * 修改角色
     */
    ResponseResult updateRoleById(RoleUpdateDTO dto);

    /**
     * 根据id查询角色
     * @param id
     * @return
     */
    ResponseResult getById(Integer id);
    /**
     * 删除角色
     * @param id
     * @return
     */
    ResponseResult deleteById(Integer id);
}
