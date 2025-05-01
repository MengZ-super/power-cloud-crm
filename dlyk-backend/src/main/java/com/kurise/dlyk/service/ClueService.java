package com.kurise.dlyk.service;

import com.kurise.dlyk.dto.query.PageQueryDto;
import com.kurise.dlyk.result.ResponseResult;

public interface ClueService {
    /**
     * 线索管理分页查询
     * @param pageQueryDto
     * @return
     */
    ResponseResult list(PageQueryDto pageQueryDto);
}
