package com.kurise.dlyk.controller;

import com.kurise.dlyk.pojo.TDicValue;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.DicTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dicValue")
public class DicValueController {

    @Autowired
    private DicTypeService dicTypeService;

    /**
     * 根据字典类型查询对应的字典值，比如 intentionState这个字典类型 有三个值 分别是有意向、无意向、意向不明
     * @param typeCode
     * @return
     */
    @GetMapping("/{typeCode}")
    public ResponseResult getDicValueByName(@PathVariable String typeCode) {
        // todo
        List<TDicValue> dicValuesByType = dicTypeService.getDicValuesByType(typeCode);
        return ResponseResult.OK(dicValuesByType);
    }
}
