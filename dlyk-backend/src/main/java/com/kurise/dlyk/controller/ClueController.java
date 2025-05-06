package com.kurise.dlyk.controller;

import com.kurise.dlyk.dto.query.PageQueryDto;
import com.kurise.dlyk.dto.request.ClueAddDto;
import com.kurise.dlyk.pojo.TClue;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.ClueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/clue")
public class ClueController {

    @Autowired
    private ClueService clueService;

    /**
     * 线索管理分页查询
     *
     * @param pageQueryDto
     * @return
     */
    @GetMapping
    public ResponseResult list(PageQueryDto pageQueryDto) {
        return clueService.list(pageQueryDto);
    }

    /**
     * 线索Excel导入
     * file要与前端的 formData的 name相同 否则接收不到
     *
     * @param file
     * @return
     */
    @PostMapping("/upload")
    public ResponseResult uploadClueExcel(MultipartFile file) throws IOException {
        return clueService.uploadClueExcel(file.getInputStream());
    }

    /**
     * 手机好是否已经录入过
     *
     * @param phone
     */
    @GetMapping("/phone")
    public ResponseResult phoneExist(String phone) {
        return clueService.phoneExist(phone);
    }

    /**
     * 录入线索
     *
     * @param dto
     */
    @PostMapping
    public ResponseResult addClue(@RequestBody ClueAddDto dto) {
        return clueService.addClue(dto);
    }

}
