package com.kurise.dlyk.controller;

import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    /**
     * 获取产品名称下拉框数据
     * @return
     */
    @GetMapping("/nameOptions")
    public ResponseResult getNameOptions(){
        return productService.getNameOptions();
    }

    /**
     * 分页查询
     * @return
     */
    @GetMapping
    public ResponseResult list(BasePageQueryDto dto){
        return productService.listByPage(dto);
    }
}
