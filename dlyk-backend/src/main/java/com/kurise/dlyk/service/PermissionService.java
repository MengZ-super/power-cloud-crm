package com.kurise.dlyk.service;

import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.vo.SysPermissionRespVO;

import java.util.List;

public interface PermissionService {
    ResponseResult getPermission(Integer userId);

    List<SysPermissionRespVO> getPermissionTree();
}
