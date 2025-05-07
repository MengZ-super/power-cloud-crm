package com.kurise.dlyk.service;

import com.kurise.dlyk.dto.query.ActivityRemarkPageQueryDto;
import com.kurise.dlyk.dto.request.ActivityRemarkDTO;
import com.kurise.dlyk.pojo.TActivityRemark;
import com.kurise.dlyk.result.ResponseResult;

public interface ActivityRemarkService {

    /**
     * 添加活动备注
     *
     * @param activityRemark
     * @return
     */
    ResponseResult addActivityRemark(TActivityRemark activityRemark);

    /**
     * 分页查询活动备注列表
     *
     * @param pageQueryDto
     * @return
     */
    ResponseResult getActivityRemarkList(ActivityRemarkPageQueryDto dto);

    /**
     * 根据备注id查询活动备注
     *
     * @param id
     * @return
     */
    ResponseResult getActivityRemarkById(Integer id);

    /**
     * 修改活动备注
     * @param dto
     * @return
     */
    ResponseResult updateActivityRemark(ActivityRemarkDTO dto);
    /**
     * 删除活动备注
     * @param id
     * @return
     */
    ResponseResult deleteActivityRemark(Integer id);
}
