package com.kurise.dlyk.controller.trans;

import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.dto.request.TranUpdateReqDTO;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.TransactionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/tran")
@Tag(name = "交易管理")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @GetMapping
    @Operation(summary = "分页查询交易列表")
    public ResponseResult list(
            @Parameter(description = "分页查询参数", required = true) BasePageQueryDto dto) {
        return transactionService.list(dto);
    }

    @GetMapping("/{id}")
    @Operation(summary = "查询交易详情")
    public ResponseResult getById(
            @PathVariable @Parameter(description = "交易ID", example = "1", required = true) Integer id) throws Exception {
        return transactionService.getById(id);
    }

    @PostMapping
    @Operation(summary = "导入交易Excel")
    public ResponseResult addExcel(
            @Parameter(description = "Excel文件", required = true) MultipartFile file) throws IOException {
        return transactionService.addExcel(file.getInputStream());
    }

    @PutMapping
    @Operation(summary = "更新交易信息")
    public ResponseResult update(
            @RequestBody @Parameter(description = "交易更新信息", required = true) TranUpdateReqDTO dto) {
        return transactionService.update(dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除单个交易")
    public ResponseResult deleteById(
            @PathVariable @Parameter(description = "交易ID", example = "1", required = true) Integer id) {
        return transactionService.deleteById(id);
    }

    @DeleteMapping
    @Operation(summary = "批量删除交易")
    public ResponseResult deleteBatch(
            @RequestBody @Parameter(description = "交易ID列表", example = "[1,2,3]", required = true) List<Integer> ids) {
        return transactionService.deleteBatch(ids);
    }
}