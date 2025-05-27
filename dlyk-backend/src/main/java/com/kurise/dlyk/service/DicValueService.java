package com.kurise.dlyk.service;

import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.result.ResponseResult;

public interface DicValueService {
    ResponseResult listByPage(BasePageQueryDto dto);

    /**
     * 给定字典代码 查询字典值的所有数据
     *
     * @param typeCode
     * @param dto
     * @return
     */
    ResponseResult getDicValueByTypeCode(String typeCode, BasePageQueryDto dto);
}
