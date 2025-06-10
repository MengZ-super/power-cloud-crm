package com.kurise.dlyk.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.excel.CustomerExcel;
import com.kurise.dlyk.pojo.TCustomer;
import com.kurise.dlyk.result.ResponseResult;

import java.util.List;

public interface CustomerService extends IService<TCustomer> {
    /**
     * 客户列表分页查询
     * @return
     */
    ResponseResult getList(BasePageQueryDto dto);

    /**
     * 查询数据库映射到 Excel文件的表头
     * @return
     */
    List<CustomerExcel> selectCustomerByExcel(List<String> idList);
    /**
     * 根据id客户信息查询
     * @param id
     * @return
     */
    ResponseResult getCustomerById(Integer id);
}
