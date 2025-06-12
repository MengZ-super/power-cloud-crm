package com.kurise.dlyk.service;


import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.dto.request.TranUpdateReqDTO;
import com.kurise.dlyk.result.ResponseResult;

import java.io.InputStream;
import java.util.List;

public interface TransactionService {

    ResponseResult list(BasePageQueryDto dto);

    ResponseResult getById(Integer id) throws Exception;

    ResponseResult addExcel(InputStream inputStream);

    ResponseResult update(TranUpdateReqDTO dto);

    ResponseResult deleteById(Integer id);

    ResponseResult deleteBatch(List<Integer> ids);
}
