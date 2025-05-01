package com.kurise.dlyk.controller;

import com.kurise.dlyk.dto.query.PageQueryDto;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.ClueService;
import com.kurise.dlyk.vo.CluePageQueryVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/clue")
public class ClueController {

    @Autowired
    private ClueService clueService;

    /**
     * 线索管理分页查询
     * @param pageQueryDto
     * @return
     */
    @GetMapping
    public ResponseResult list(PageQueryDto pageQueryDto) {
        return clueService.list(pageQueryDto);
    }
}
