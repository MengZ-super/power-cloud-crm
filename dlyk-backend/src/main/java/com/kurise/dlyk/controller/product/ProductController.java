package com.kurise.dlyk.controller.product;

import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.dto.request.ProductAddOrUpdateDTO;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product")
@Tag(name = "产品管理")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/nameOptions")
    @Operation(summary = "获取产品名称下拉选项")
    public ResponseResult getNameOptions() {
        return productService.getNameOptions();
    }

    @GetMapping
    @Operation(summary = "分页查询产品列表")
    public ResponseResult list(
            @Parameter(description = "分页查询参数", required = true) BasePageQueryDto dto) {
        return productService.listByPage(dto);
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据ID获取产品详情")
    public ResponseResult getById(
            @PathVariable @Parameter(description = "产品ID", example = "1", required = true) Integer id) {
        return productService.getProductById(id);
    }

    @PostMapping
    @Operation(summary = "新增产品")
    public ResponseResult add(
            @RequestBody @Parameter(description = "产品信息", required = true) ProductAddOrUpdateDTO dto) {
        return productService.addProduct(dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除产品")
    public ResponseResult delete(
            @PathVariable @Parameter(description = "产品ID", example = "1", required = true) Integer id) {
        return productService.deleteProduct(id);
    }

    @PutMapping
    @Operation(summary = "更新产品信息")
    public ResponseResult update(
            @RequestBody @Parameter(description = "产品信息", required = true) ProductAddOrUpdateDTO dto) {
        return productService.updateProduct(dto);
    }
}