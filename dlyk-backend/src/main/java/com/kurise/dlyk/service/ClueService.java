package com.kurise.dlyk.service;

import com.kurise.dlyk.dto.query.PageQueryDto;
import com.kurise.dlyk.result.ResponseResult;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;

public interface ClueService {
    /**
     * 线索管理分页查询
     * @param pageQueryDto
     * @return
     */
    ResponseResult list(PageQueryDto pageQueryDto);
    /**
     * 线索Excel导入
     * @param file
     * @return
     */
    ResponseResult uploadClueExcel(InputStream inputStream);
}
