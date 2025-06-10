package com.kurise.dlyk.service;

import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.dto.request.CustomerRemarkAddOrUpdateDTO;
import com.kurise.dlyk.result.ResponseResult;

import java.util.List;

public interface CustomerRemarkService {
    /**
     * 分页查询
     * @param dto
     * @return
     */
    ResponseResult listByPage(Integer customerId,BasePageQueryDto dto);
    /**
     * 新增
     * @param dto
     * @return
     */
    ResponseResult add(CustomerRemarkAddOrUpdateDTO dto);
    /**
     * 修改
     * @param dto
     * @return
     */
    ResponseResult update(CustomerRemarkAddOrUpdateDTO dto);
    /**
     * 根据Id查询客户备注
     * @param id
     * @return
     */
    ResponseResult getById(Integer id);
    /**
     * 单个删除
     * @param id
     * @return
     */
    ResponseResult deleteById(Integer id);
    /**
     * 批量删除
     * @param ids
     * @return
     */
    ResponseResult deleteBatch(List<Integer> ids);
}
