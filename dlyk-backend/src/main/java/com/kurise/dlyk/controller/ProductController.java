package com.kurise.dlyk.controller;

import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.dto.request.ProductAddOrUpdateDTO;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    /**
     * 获取产品名称下拉框数据
     *
     * @return
     */
    @GetMapping("/nameOptions")
    public ResponseResult getNameOptions() {
        return productService.getNameOptions();
    }

    /**
     * 分页查询
     *
     * @return
     */
    @GetMapping
    public ResponseResult list(BasePageQueryDto dto) {
        return productService.listByPage(dto);
    }

    /**
     * 根据Id单个查询
     *
     * @return
     */
    @GetMapping("/{id}")
    public ResponseResult getById(@PathVariable Integer id) {
        return productService.getProductById(id);
    }

    /**
     * 新增产品
     *
     * @return
     */
    @PostMapping
    public ResponseResult add(@RequestBody ProductAddOrUpdateDTO dto) {
        return productService.addProduct(dto);
    }

    /**
     * 单个删除产品
     *
     * @return
     */
    @DeleteMapping("/{id}")
    public ResponseResult delete(@PathVariable Integer id) {
        return productService.deleteProduct(id);
    }

    /**
     * 更新产品信息
     *
     * @return
     */
    @PutMapping
    public ResponseResult update(@RequestBody ProductAddOrUpdateDTO dto) {
        return productService.updateProduct(dto);
    }
}
