package com.kurise.dlyk.controller.activity;

import com.kurise.dlyk.dto.query.ActivityRemarkPageQueryDto;
import com.kurise.dlyk.dto.request.ActivityRemarkDTO;
import com.kurise.dlyk.pojo.TActivityRemark;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.ActivityRemarkService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/activity/remark")
@Tag(name = "活动备注管理")
public class ActivityRemarkController {

    @Autowired
    private ActivityRemarkService activityRemarkService;

    @PostMapping
    @Operation(summary = "添加活动备注")
    public ResponseResult addActivityRemark(
            @RequestBody @Parameter(description = "活动备注信息", required = true) TActivityRemark activityRemark) {
        return activityRemarkService.addActivityRemark(activityRemark);
    }

    @GetMapping
    @Operation(summary = "分页查询活动备注列表",
            description = "只能看到当前活动的备注且只能查看自己的备注（即当前登录用户 备注人是当前登录用户）")
    public ResponseResult getActivityRemarkList(
            @Parameter(description = "分页查询参数", required = true) ActivityRemarkPageQueryDto dto) {
        return activityRemarkService.getActivityRemarkList(dto);
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据备注ID查询活动备注")
    public ResponseResult getActivityRemarkById(
            @PathVariable("id") @Parameter(description = "备注ID", required = true) Integer id) {
        return activityRemarkService.getActivityRemarkById(id);
    }

    @PutMapping
    @Operation(summary = "修改活动备注")
    public ResponseResult updateActivityRemark(
            @RequestBody @Parameter(description = "活动备注信息", required = true) ActivityRemarkDTO dto) {
        return activityRemarkService.updateActivityRemark(dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除活动备注")
    public ResponseResult deleteActivityRemark(
            @PathVariable("id") @Parameter(description = "备注ID", required = true) Integer id) {
        return activityRemarkService.deleteActivityRemark(id);
    }
}