package com.kurise.dlyk.controller;

import com.kurise.dlyk.dto.request.ActivityAddOrUpdateDTO;
import com.kurise.dlyk.dto.query.ActivityPageQueryDto;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/activity")
public class ActivityController {

    @Autowired
    private ActivityService activityService;

    /**
     * 活动列表分页查询
     *
     * @param pageQueryDto
     * @return
     */
    @GetMapping
    public ResponseResult list(ActivityPageQueryDto pageQueryDto) {
        return activityService.list(pageQueryDto);
    }

    /**
     * 获取负责人列表
     *
     * @return
     */
    @GetMapping("/owner")
    public ResponseResult getOwnerList() {
        return activityService.getOwnerList();
    }

    /**
     * 录入市场活动
     *
     * @param activityDto
     * @return
     */
    @PostMapping
    public ResponseResult addActivity(@RequestBody ActivityAddOrUpdateDTO activityDto) {
        return activityService.addActivity(activityDto);
    }

    /**
     * 根据活动Id查询活动详情
     *
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public ResponseResult getActivityById(@PathVariable Integer id) {
        return activityService.getActivityById(id);
    }

    /**
     * 更新活动信息
     *
     * @param activityDto
     * @return
     */
    @PutMapping
    public ResponseResult updateActivity(@RequestBody ActivityAddOrUpdateDTO activityDto) {
        return activityService.updateActivity(activityDto);
    }

    /**
     * 批量删除活动
     *
     * @param ids
     * @return
     */
    @DeleteMapping("/batch")
    public ResponseResult batchDeleteActivity(@RequestBody List<Integer> ids) {
        return activityService.batchDeleteActivity(ids);
    }
    /**
     * 根据活动Id删除活动
     *
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public ResponseResult deleteActivity(@PathVariable Integer id) {
        return activityService.deleteActivity(id);
    }


    /**
     * 获取活动负责人的下拉选项（id，name）
     * @return
     */
    @GetMapping("/nameOptions")
    public ResponseResult getActivityNameOptions(){
        return activityService.getActivityNameOptions();
    }
}
