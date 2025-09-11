package com.kurise.dlyk.controller.system;

import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.SystemInfoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/system")
@Tag(name = "系统信息管理")
public class SystemInfoController {
    @Autowired
    private SystemInfoService systemInfoService;

    @GetMapping
    @Operation(summary = "分页查询系统信息")
    public ResponseResult list(
            @Parameter(description = "分页查询参数", required = true) BasePageQueryDto dto) {
        return systemInfoService.listByPage(dto);
    }
}