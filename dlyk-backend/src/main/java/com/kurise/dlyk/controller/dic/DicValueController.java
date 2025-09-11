package com.kurise.dlyk.controller.dic;

import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.pojo.TDicValue;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.DicTypeService;
import com.kurise.dlyk.service.DicValueService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dicValue")
@Tag(name = "字典值管理")
public class DicValueController {

    @Autowired
    private DicTypeService dicTypeService;

    @Autowired
    private DicValueService dicValueService;

    @GetMapping("/{typeCode}")
    @Operation(summary = "根据字典类型查询字典值")
    public ResponseResult getDicValueByName(
            @PathVariable @Parameter(description = "字典类型代码", example = "intentionState", required = true)
            String typeCode) {
        List<TDicValue> dicValuesByType = dicTypeService.getDicValuesByType(typeCode);
        return ResponseResult.OK(dicValuesByType);
    }

    @GetMapping("/typeCode")
    @Operation(summary = "根据字典代码分页查询字典值")
    public ResponseResult getDicValueByTypeCode(
            @Parameter(description = "字典类型代码", example = "intentionState", required = true)
            String typeCode,
            @Parameter(description = "分页查询参数", required = true)
            BasePageQueryDto dto) {
        return dicValueService.getDicValueByTypeCode(typeCode, dto);
    }

    @GetMapping
    @Operation(summary = "分页查询所有字典值")
    public ResponseResult list(
            @Parameter(description = "分页查询参数", required = true)
            BasePageQueryDto dto) {
        return dicValueService.listByPage(dto);
    }
}