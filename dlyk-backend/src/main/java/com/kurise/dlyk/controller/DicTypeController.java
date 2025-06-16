package com.kurise.dlyk.controller;

import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.DicTypeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/dicType")
@Tag(name = "字典类型管理")
public class DicTypeController {
    @Autowired
    private DicTypeService dicTypeService;

    @GetMapping
    @Operation(summary = "分页查询字典类型")
    public ResponseResult list(
            @Parameter(description = "分页查询参数", required = true) BasePageQueryDto dto) {
        return dicTypeService.listByPage(dto);
    }

    @GetMapping("/typeName")
    @Operation(summary = "获取所有字典类型名称")
    public ResponseResult getDicTypeName() {
        return dicTypeService.getDicTypeName();
    }
}