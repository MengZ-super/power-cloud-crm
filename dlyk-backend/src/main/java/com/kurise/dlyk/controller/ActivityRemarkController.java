package com.kurise.dlyk.controller;

import com.kurise.dlyk.dto.query.ActivityRemarkPageQueryDto;
import com.kurise.dlyk.dto.request.ActivityRemarkDto;
import com.kurise.dlyk.pojo.TActivityRemark;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.ActivityRemarkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// todo 2025年4月30日 添加逻辑删除
@RestController
@RequestMapping("/activity/remark")
public class ActivityRemarkController {

    @Autowired
    private ActivityRemarkService activityRemarkService;

    /**
     * 添加活动备注
     *
     * @param activityRemark
     * @return
     */
    @PostMapping
    public ResponseResult addActivityRemark(@RequestBody TActivityRemark activityRemark) {
        return activityRemarkService.addActivityRemark(activityRemark);
    }

    /**
     * 分页查询活动备注列表
     *
     * @param dto
     * @return 只能看到当前活动的备注 且只能查看自己的备注（即当前登录用户 备注人是当前登录用户）
     */
    @GetMapping
    public ResponseResult getActivityRemarkList(ActivityRemarkPageQueryDto dto) {
        return activityRemarkService.getActivityRemarkList(dto);
    }

    /**
     * 根据备注id查询活动备注
     *
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public ResponseResult getActivityRemarkById(@PathVariable("id") Integer id) {
        return activityRemarkService.getActivityRemarkById(id);
    }

    /**
     * 修改活动备注
     * @param dto
     * @return
     */
    @PutMapping
    public ResponseResult updateActivityRemark(@RequestBody ActivityRemarkDto dto) {
        return activityRemarkService.updateActivityRemark(dto);
    }

    /**
     * 删除活动备注
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public ResponseResult deleteActivityRemark(@PathVariable("id") Integer id) {
        return activityRemarkService.deleteActivityRemark(id);
    }

}
