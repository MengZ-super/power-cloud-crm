package com.kurise.dlyk.controller.customer;

import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.dto.request.CustomerRemarkAddOrUpdateDTO;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.CustomerRemarkService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customerRemark")
@Tag(name = "客户备注管理")
public class CustomerRemarkController {

    @Autowired
    private CustomerRemarkService customerRemarkService;

    @GetMapping
    @Operation(summary = "分页查询客户备注")
    public ResponseResult list(
            @Parameter(description = "客户ID", example = "1", required = true) Integer customerId,
            @Parameter(description = "分页查询参数", required = true) BasePageQueryDto dto) {
        return customerRemarkService.listByPage(customerId, dto);
    }

    @PostMapping
    @Operation(summary = "新增客户备注")
    public ResponseResult add(
            @RequestBody @Parameter(description = "客户备注信息", required = true) CustomerRemarkAddOrUpdateDTO dto) {
        return customerRemarkService.add(dto);
    }

    @PutMapping
    @Operation(summary = "修改客户备注")
    public ResponseResult update(
            @RequestBody @Parameter(description = "客户备注信息", required = true) CustomerRemarkAddOrUpdateDTO dto) {
        return customerRemarkService.update(dto);
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询客户备注")
    public ResponseResult getById(
            @PathVariable @Parameter(description = "备注ID", example = "1", required = true) Integer id) {
        return customerRemarkService.getById(id);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除单个客户备注")
    public ResponseResult deleteById(
            @PathVariable @Parameter(description = "备注ID", example = "1", required = true) Integer id) {
        return customerRemarkService.deleteById(id);
    }

    @DeleteMapping
    @Operation(summary = "批量删除客户备注")
    public ResponseResult deleteBatch(
            @RequestBody @Parameter(description = "备注ID列表", example = "[1,2,3]", required = true) List<Integer> ids) {
        return customerRemarkService.deleteBatch(ids);
    }
}