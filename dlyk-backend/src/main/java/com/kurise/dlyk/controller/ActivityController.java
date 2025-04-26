package com.kurise.dlyk.controller;

import com.kurise.dlyk.dto.ActivityPageQueryDto;
import com.kurise.dlyk.dto.PageQueryDto;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/activity")
public class ActivityController {

    @Autowired
    private ActivityService activityService;

    /**
     * 活动列表分页查询
     * @param pageQueryDto
     * @return
     */
    @GetMapping
    public ResponseResult list(ActivityPageQueryDto pageQueryDto) {
        return activityService.list(pageQueryDto);
    }

    /**
     * 获取负责人列表
     * @return
     */
    @GetMapping("/owner")
    public ResponseResult getOwnerList() {
        return activityService.getOwnerList();
    }
}
