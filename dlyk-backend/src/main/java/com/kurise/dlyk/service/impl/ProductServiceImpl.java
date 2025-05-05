package com.kurise.dlyk.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kurise.dlyk.mapper.TProductMapper;
import com.kurise.dlyk.pojo.TProduct;
import com.kurise.dlyk.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private TProductMapper productMapper;

    /**
     * 根据产品名称获取产品id
     * @param name
     * @return
     */
    @Override
    public Integer getProductIdByName(String name) {
        LambdaQueryWrapper<TProduct> eq = new LambdaQueryWrapper<>(TProduct.class)
                .eq(TProduct::getName, name);
        TProduct tProduct = productMapper.selectOne(eq);
        // Excel中有产品名称，但是数据库中没有找到，返回null
        if (tProduct == null){
            return null;
        }
        return tProduct.getId();
    }
}
