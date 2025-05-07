package com.kurise.dlyk.controller;

import com.kurise.dlyk.dto.query.ClueRemarkPageQueryDTO;
import com.kurise.dlyk.dto.request.ClueRemarkAddDTO;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.ClueRemarkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clue/remark")
public class ClueRemarkController {

    @Autowired
    private ClueRemarkService clueRemarkService;

    /**
     * 添加线索跟踪记录
     * @param dto
     * @return
     */
    @PostMapping
    public ResponseResult addClueRemark(@RequestBody ClueRemarkAddDTO dto) {
        return clueRemarkService.addClueRemark(dto);
    }

    /**
     * 获取当前的线索跟踪记录-分页查询
     * @param clueId
     * @return
     */
    @GetMapping
    public ResponseResult getClueRemarkList(ClueRemarkPageQueryDTO dto) {
        return clueRemarkService.getClueRemarkList(dto);
    }
}
