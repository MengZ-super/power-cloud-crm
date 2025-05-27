package com.kurise.dlyk.controller;

import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.pojo.TDicValue;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.DicTypeService;
import com.kurise.dlyk.service.DicValueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 字典值控制器
 */
@RestController
@RequestMapping("/dicValue")
public class DicValueController {

    @Autowired
    private DicTypeService dicTypeService;

    @Autowired
    private DicValueService dicValueService;

    /**
     * 根据字典类型查询对应的字典值，比如 intentionState这个字典类型 有三个值 分别是有意向、无意向、意向不明
     *
     * @param typeCode
     * @return
     */
    @GetMapping("/{typeCode}")
    public ResponseResult getDicValueByName(@PathVariable String typeCode) {
        List<TDicValue> dicValuesByType = dicTypeService.getDicValuesByType(typeCode);
        return ResponseResult.OK(dicValuesByType);
    }

    /**
     * 给定字典代码 查询字典值的所有数据+分页
     * @param typeCode
     * @return
     */
    @GetMapping("/typeCode")
    public ResponseResult getDicValueByTypeCode(String typeCode,BasePageQueryDto dto) {
        return dicValueService.getDicValueByTypeCode(typeCode,dto);
    }


    /**
     * 分页查询
     * @param dto
     * @return
     */
    @GetMapping
    public ResponseResult list(BasePageQueryDto dto) {
        return dicValueService.listByPage(dto);
    }
}
