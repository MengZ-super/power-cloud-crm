package com.kurise.dlyk.service;

import com.kurise.dlyk.dto.request.ActivityAddOrUpdateDto;
import com.kurise.dlyk.dto.query.ActivityPageQueryDto;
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

    /**
     * 录入市场活动
     * @param activityDto
     * @return
     */
    ResponseResult addActivity(ActivityAddOrUpdateDto activityDto);

    /**
     * 查询活动详情
     * @param id
     * @return
     */
    ResponseResult getActivityById(Integer id);

    /**
     * 更新活动信息
     * @param activityDto
     * @return
     */
    ResponseResult updateActivity(ActivityAddOrUpdateDto activityDto);
}
