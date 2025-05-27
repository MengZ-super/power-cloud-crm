package com.kurise.dlyk.controller;

import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.DicTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 字典类型控制器
 */
@RestController
@RequestMapping("/dicType")
public class DicTypeController {
    @Autowired
    private DicTypeService dicTypeService;

    /**
     * 分页查询
     * @param dto
     * @return
     */
    @GetMapping
    public ResponseResult list(BasePageQueryDto dto) {
       return dicTypeService.listByPage(dto);
    }

    /**
     * 获取所有字典类型名称
     * @return
     */
    @GetMapping("/typeName")
    public ResponseResult getDicTypeName() {
        return dicTypeService.getDicTypeName();
    }
}
