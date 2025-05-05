package com.kurise.dlyk.controller;

import com.kurise.dlyk.dto.query.PageQueryDto;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.ClueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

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

    /**
     * 线索Excel导入
     * file要与前端的 formData的 name相同 否则接收不到
     * @param file
     * @return
     */
    @PostMapping("/upload")
    public ResponseResult uploadClueExcel(MultipartFile file) throws IOException {
        return clueService.uploadClueExcel(file.getInputStream());
    }
}
