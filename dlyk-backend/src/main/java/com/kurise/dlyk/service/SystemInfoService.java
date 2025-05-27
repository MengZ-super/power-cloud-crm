package com.kurise.dlyk.service;

import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.result.ResponseResult;

public interface SystemInfoService {

    ResponseResult listByPage(BasePageQueryDto dto);
}
