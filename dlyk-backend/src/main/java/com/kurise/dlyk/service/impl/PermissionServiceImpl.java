package com.kurise.dlyk.service.impl;

import com.kurise.dlyk.mapper.TPermissionMapper;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.PermissionService;
import com.kurise.dlyk.vo.RolePermissionRespVO;
import com.kurise.dlyk.vo.SysPermissionRespVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class PermissionServiceImpl implements PermissionService {

    @Autowired
    private TPermissionMapper permissionMapper;

    /**
     * @param userId
     * @return
     */
    @Override
    public ResponseResult getPermission(Integer userId) {
        List<RolePermissionRespVO> respVOS = permissionMapper.selectPermissionByUserId(userId);
        return null;
    }

    /**
     * 获取完整的权限树
     */
    public List<SysPermissionRespVO> getPermissionTree() {
        // 1. 获取所有权限数据
        List<SysPermissionRespVO> allPermissions = permissionMapper.findAll();

        // 2. 构建树形结构
        return buildPermissionTree(allPermissions);
    }

    /**
     * 构建权限树
     */
    private List<SysPermissionRespVO> buildPermissionTree(List<SysPermissionRespVO> permissions) {
        // 存储顶级节点
        List<SysPermissionRespVO> rootNodes = new ArrayList<>();

        // 按parentId分组

        /*
        根据parentId分组
        {
            0: [系统管理(1)],
            1: [用户管理(2), 角色管理(5)],
            2: [添加用户(3), 删除用户(4)]
        }
        |- 系统管理
        |- 用户管理
           |- 添加用户
           |- 删除用户
        |- 角色管理
         */
        Map<Integer, List<SysPermissionRespVO>> permissionMap = permissions.stream()
                .collect(Collectors.groupingBy(SysPermissionRespVO::getParentId));

        // 设置根节点
        rootNodes.addAll(permissionMap.getOrDefault(0, Collections.emptyList()));

        // 递归设置子节点
        rootNodes.forEach(root -> setChildren(root, permissionMap));

        return rootNodes;
    }

    /**
     * 递归设置子节点
     */
    private void setChildren(SysPermissionRespVO parent, Map<Integer, List<SysPermissionRespVO>> permissionMap) {
        List<SysPermissionRespVO> children = permissionMap.get(parent.getId());
        if (children != null && !children.isEmpty()) {
            parent.setChildren(children);
            children.forEach(child -> setChildren(child, permissionMap));
        }
    }
}
