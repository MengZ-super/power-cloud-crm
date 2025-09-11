package com.kurise.dlyk.controller.clue;

import com.kurise.dlyk.dto.query.ClueRemarkPageQueryDTO;
import com.kurise.dlyk.dto.request.ClueRemarkAddDTO;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.ClueRemarkService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clue/remark")
@Tag(name = "线索跟踪记录管理")
public class ClueRemarkController {

    @Autowired
    private ClueRemarkService clueRemarkService;

    @PostMapping
    @Operation(summary = "添加线索跟踪记录")
    public ResponseResult addClueRemark(
            @RequestBody @Parameter(description = "线索跟踪记录信息", required = true) ClueRemarkAddDTO dto) {
        return clueRemarkService.addClueRemark(dto);
    }

    @GetMapping
    @Operation(summary = "分页查询线索跟踪记录")
    public ResponseResult getClueRemarkList(
            @Parameter(description = "分页查询参数", required = true) ClueRemarkPageQueryDTO dto) {
        return clueRemarkService.getClueRemarkList(dto);
    }
}
