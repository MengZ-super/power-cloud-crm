package com.kurise.dlyk.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.kurise.dlyk.dto.query.PageQueryDto;
import com.kurise.dlyk.dto.request.ClueAddDto;
import com.kurise.dlyk.pojo.TClue;
import com.kurise.dlyk.result.ResponseResult;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;

public interface ClueService extends IService<TClue> {
    /**
     * 线索管理分页查询
     * @param pageQueryDto
     * @return
     */
    ResponseResult list(PageQueryDto pageQueryDto);
    /**
     * 线索Excel导入
     * @param inputStream
     * @return
     */
    ResponseResult uploadClueExcel(InputStream inputStream);
    /**
     * 手机号是否已经录入过
     *
     * @param phone
     */
    ResponseResult phoneExist(String phone);
    /**
     * 录入线索
     *
     * @param dto
     */
    ResponseResult addClue(ClueAddDto dto);
}
