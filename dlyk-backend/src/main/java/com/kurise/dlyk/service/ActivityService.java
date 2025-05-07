package com.kurise.dlyk.service;

import com.kurise.dlyk.dto.request.ActivityAddOrUpdateDTO;
import com.kurise.dlyk.dto.query.ActivityPageQueryDto;
import com.kurise.dlyk.result.ResponseResult;

import java.util.List;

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
    ResponseResult addActivity(ActivityAddOrUpdateDTO activityDto);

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
    ResponseResult updateActivity(ActivityAddOrUpdateDTO activityDto);
    /**
     * 批量删除活动
     * @param ids
     * @return
     */
    ResponseResult batchDeleteActivity(List<Integer> ids);
    /**
     * 根据活动Id删除活动
     *
     * @param id
     * @return
     */
    ResponseResult deleteActivity(Integer id);

    /**
     * 获取活动负责人的下拉选项（id，name）
     * @return
     */
    ResponseResult getActivityNameOptions();
}
