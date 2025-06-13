package com.kurise.dlyk.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.kurise.dlyk.dto.query.BasePageQueryDto;
import com.kurise.dlyk.dto.request.ProductAddOrUpdateDTO;
import com.kurise.dlyk.pojo.TProduct;
import com.kurise.dlyk.result.ResponseResult;

public interface ProductService extends IService<TProduct> {
    /**
     * 根据产品名称获取产品id
     * @param name
     * @return
     */
    Integer getProductIdByName(String name);

    /**
     * 获取产品名称下拉框数据
     * @return
     */
    ResponseResult getNameOptions();

    ResponseResult listByPage(BasePageQueryDto dto);

    ResponseResult addProduct(ProductAddOrUpdateDTO dto);

    ResponseResult deleteProduct(Integer id);

    ResponseResult updateProduct(ProductAddOrUpdateDTO dto);

    ResponseResult getProductById(Integer id);
}
