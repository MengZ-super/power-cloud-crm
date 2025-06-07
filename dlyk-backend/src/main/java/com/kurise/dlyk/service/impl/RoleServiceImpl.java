package com.kurise.dlyk.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.dto.request.RoleAddDTO;
import com.kurise.dlyk.enums.CodeEnum;
import com.kurise.dlyk.mapper.TRoleMapper;
import com.kurise.dlyk.mapper.TRolePermissionMapper;
import com.kurise.dlyk.pojo.TRole;
import com.kurise.dlyk.pojo.TRolePermission;
import com.kurise.dlyk.result.PageResponseResult;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.RoleService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.apache.commons.lang3.StringUtils;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private TRoleMapper roleMapper;

    @Autowired
    private TRolePermissionMapper rolePermissionMapper;

    /**
     * 分页查询
     *
     * @param dto
     * @return
     */
    @Override
    public ResponseResult listByPage(BasePageQueryDto dto) {
        if (dto == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        dto.checkParam();
        Page<TRole> page = roleMapper.selectPage(new Page<>(dto.getPage(), dto.getPageSize()), null);
        PageResponseResult result = new PageResponseResult();
        result.setCurrentPage(page.getCurrent());
        result.setPageSize(page.getSize());
        result.setTotal(page.getTotal());
        result.setRecords(page.getRecords());

        return ResponseResult.OK(result);
    }

    /**
     * 新增角色
     *
     * @param dto
     * @return
     */
    @Override
    @Transactional
    public ResponseResult addRole(RoleAddDTO dto) {
        if (dto == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        if (StringUtils.isAnyBlank(dto.getRoleName(), dto.getRole())){
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }

        TRole tRole = new TRole();
        BeanUtils.copyProperties(dto, tRole);
        // 新增角色
        roleMapper.insert(tRole);

        List<Integer> permissionIds = dto.getPermissionIds();
        permissionIds.forEach(permissionId -> {
            TRolePermission rolePermission = new TRolePermission();
            rolePermission.setRoleId(tRole.getId());
            rolePermission.setPermissionId(permissionId);
            // 新增角色-权限关系
            rolePermissionMapper.insert(rolePermission);
        });

        return ResponseResult.OK();
    }
}
