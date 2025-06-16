package com.kurise.dlyk.controller;

import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.dto.request.ClueAddDTO;
import com.kurise.dlyk.dto.request.ClueToCustomerDTO;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.ClueService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/clue")
@Tag(name = "线索管理")
public class ClueController {

    @Autowired
    private ClueService clueService;

    @PreAuthorize("hasAuthority('clue:list')")
    @GetMapping
    @Operation(summary = "线索分页查询")
    public ResponseResult list(
            @Parameter(description = "分页查询参数", required = true) BasePageQueryDto pageQueryDto) {
        return clueService.list(pageQueryDto);
    }

    @PreAuthorize("hasAuthority('clue:import')")
    @PostMapping("/upload")
    @Operation(summary = "导入线索Excel")
    public ResponseResult uploadClueExcel(
            @Parameter(description = "Excel文件", required = true) MultipartFile file) throws IOException {
        return clueService.uploadClueExcel(file.getInputStream());
    }

    @GetMapping("/phone")
    @Operation(summary = "验证手机号是否存在")
    public ResponseResult phoneExist(
            @Parameter(description = "手机号码", example = "13800138000", required = true) String phone) {
        return clueService.phoneExist(phone);
    }

    @PreAuthorize(value = "hasAuthority('clue:add')")
    @PostMapping
    @Operation(summary = "新增线索")
    public ResponseResult addClue(
            @RequestBody @Parameter(description = "线索信息", required = true) ClueAddDTO dto) {
        return clueService.addClue(dto);
    }

    @PreAuthorize(value = "hasAuthority('clue:view')")
    @GetMapping("/{id}")
    @Operation(summary = "获取线索详情")
    public ResponseResult getClueById(
            @PathVariable @Parameter(description = "线索ID", example = "1", required = true) Integer id) {
        return clueService.getClueById(id);
    }

    @PostMapping("/transToCustomer")
    @Operation(summary = "线索转客户")
    public ResponseResult transToCustomer(
            @RequestBody @Parameter(description = "转换参数", required = true) ClueToCustomerDTO dto) {
        return clueService.transToCustomer(dto);
    }

    @PreAuthorize("hasAuthority('clue:delete')")
    @DeleteMapping("/{id}")
    @Operation(summary = "删除线索")
    public ResponseResult deleteClueById(
            @PathVariable @Parameter(description = "线索ID", example = "1", required = true) Integer id) {
        return clueService.removeById(id) ? ResponseResult.OK() : ResponseResult.FAIL();
    }
}
