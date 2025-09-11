package com.kurise.dlyk.controller.activity;

import com.kurise.dlyk.dto.request.ActivityAddOrUpdateDTO;
import com.kurise.dlyk.dto.query.ActivityPageQueryDto;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.ActivityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/activity")
@Tag(name = "活动管理", description = "管理市场活动")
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
    @Operation(summary = "活动列表分页查询")
    public ResponseResult list(@Parameter(description = "分页查询参数") ActivityPageQueryDto pageQueryDto) {
        return activityService.list(pageQueryDto);
    }

    /**
     * 获取负责人列表
     *
     * @return
     */
    @GetMapping("/owner")
    @Operation(summary = "获取负责人列表")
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
    @Operation(summary = "录入市场活动")
    public ResponseResult addActivity(
            @Parameter(description = "活动信息", required = true)
            @RequestBody ActivityAddOrUpdateDTO activityDto) {
        return activityService.addActivity(activityDto);
    }

    /**
     * 根据活动Id查询活动详情
     *
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询活动详情")
    public ResponseResult getActivityById(
            @Parameter(description = "活动ID", required = true)
            @PathVariable Integer id) {
        return activityService.getActivityById(id);
    }

    /**
     * 更新活动信息
     *
     * @param activityDto
     * @return
     */
    @PutMapping
    @Operation(summary = "更新活动信息")
    public ResponseResult updateActivity(
            @Parameter(description = "活动信息", required = true)
            @RequestBody ActivityAddOrUpdateDTO activityDto) {
        return activityService.updateActivity(activityDto);
    }

    /**
     * 批量删除活动
     *
     * @param ids
     * @return
     */
    @DeleteMapping("/batch")
    @Operation(summary = "批量删除活动")
    public ResponseResult batchDeleteActivity(
            @Parameter(description = "活动ID列表", required = true,example = "1,2,3")
            @RequestBody List<Integer> ids) {
        return activityService.batchDeleteActivity(ids);
    }

    /**
     * 根据活动Id删除活动
     *
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "根据ID删除活动")
    public ResponseResult deleteActivity(
            @Parameter(description = "活动ID", required = true)
            @PathVariable Integer id) {
        return activityService.deleteActivity(id);
    }

    /**
     * 获取活动负责人的下拉选项（id，name）
     *
     * @return
     */
    @GetMapping("/nameOptions")
    @Operation(summary = "获取活动负责人下拉选项")
    public ResponseResult getActivityNameOptions() {
        return activityService.getActivityNameOptions();
    }
    // /**
    //  * 获取负责人列表
    //  *
    //  * @return
    //  */
    // @GetMapping("/owner")
    // @Operation(summary = "获取负责人列表")
    // public ResponseResult getOwnerList() {
    //     return activityService.getOwnerList();
    // }
    //
    // /**
    //  * 录入市场活动
    //  *
    //  * @param activityDto
    //  * @return
    //  */
    // @PostMapping
    // @Operation(summary = "录入市场活动")
    // public ResponseResult addActivity(@RequestBody ActivityAddOrUpdateDTO activityDto) {
    //     return activityService.addActivity(activityDto);
    // }
    //
    // /**
    //  * 根据活动Id查询活动详情
    //  *
    //  * @param id
    //  * @return
    //  */
    // @GetMapping("/{id}")
    // public ResponseResult getActivityById(@PathVariable Integer id) {
    //     return activityService.getActivityById(id);
    // }
    //
    // /**
    //  * 更新活动信息
    //  *
    //  * @param activityDto
    //  * @return
    //  */
    // @PutMapping
    // public ResponseResult updateActivity(@RequestBody ActivityAddOrUpdateDTO activityDto) {
    //     return activityService.updateActivity(activityDto);
    // }
    //
    // /**
    //  * 批量删除活动
    //  *
    //  * @param ids
    //  * @return
    //  */
    // @DeleteMapping("/batch")
    // public ResponseResult batchDeleteActivity(@RequestBody List<Integer> ids) {
    //     return activityService.batchDeleteActivity(ids);
    // }
    //
    // /**
    //  * 根据活动Id删除活动
    //  *
    //  * @param id
    //  * @return
    //  */
    // @DeleteMapping("/{id}")
    // public ResponseResult deleteActivity(@PathVariable Integer id) {
    //     return activityService.deleteActivity(id);
    // }
    //
    //
    // /**
    //  * 获取活动负责人的下拉选项（id，name）
    //  *
    //  * @return
    //  */
    // @GetMapping("/nameOptions")
    // public ResponseResult getActivityNameOptions() {
    //     return activityService.getActivityNameOptions();
    // }
}
