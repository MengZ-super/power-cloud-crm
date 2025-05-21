package com.kurise.dlyk.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.dto.request.ClueAddDTO;
import com.kurise.dlyk.dto.request.ClueToCustomerDTO;
import com.kurise.dlyk.pojo.TClue;
import com.kurise.dlyk.result.ResponseResult;

import java.io.InputStream;

public interface ClueService extends IService<TClue> {
    /**
     * 线索管理分页查询
     *
     * @param pageQueryDto
     * @return
     */
    ResponseResult list(BasePageQueryDto pageQueryDto);

    /**
     * 线索Excel导入
     *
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
    ResponseResult addClue(ClueAddDTO dto);

    /**
     * 根据线索Id查询详情
     *
     * @param id
     * @return
     */
    ResponseResult getClueById(Integer id);

    /**
     * 线索转客户
     *
     * @param dto
     * @return
     */
    ResponseResult transToCustomer(ClueToCustomerDTO dto);
    /**
     * 根据线索Id删除线索
     * @param id
     * @return
     */
    ResponseResult deleteClueById(Integer id);
}
