package com.kurise.dlyk.service;

import com.kurise.dlyk.dto.ActivityPageQueryDto;
import com.kurise.dlyk.dto.PageQueryDto;
import com.kurise.dlyk.result.ResponseResult;

public interface ActivityService {
    /**
     * 活动列表分页查询
     * @param pageQueryDto
     * @return
     */
    ResponseResult list(ActivityPageQueryDto pageQueryDto);

    /**
     * 获取负责人列表
     * @return
     */
    ResponseResult getOwnerList();
}
