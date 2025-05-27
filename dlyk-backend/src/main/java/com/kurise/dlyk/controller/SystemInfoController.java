package com.kurise.dlyk.controller;

import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.SystemInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 系统信息控制器
 */
@RestController
@RequestMapping("/system")
public class SystemInfoController {
    @Autowired
    private SystemInfoService systemInfoService;

    /**
     * 分页查询
     * @param dto
     * @return
     */
    @GetMapping
    public ResponseResult list(BasePageQueryDto dto) {
        return systemInfoService.listByPage(dto);
    }
}
