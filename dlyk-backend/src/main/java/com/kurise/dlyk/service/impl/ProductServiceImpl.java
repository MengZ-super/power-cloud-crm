package com.kurise.dlyk.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.kurise.dlyk.mapper.TProductMapper;
import com.kurise.dlyk.pojo.TProduct;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl extends ServiceImpl<TProductMapper, TProduct> implements ProductService {
    @Autowired
    private TProductMapper productMapper;

    /**
     * 根据产品名称获取产品id
     *
     * @param name
     * @return
     */
    @Override
    public Integer getProductIdByName(String name) {
        LambdaQueryWrapper<TProduct> eq = new LambdaQueryWrapper<>(TProduct.class)
                .eq(TProduct::getName, name);
        TProduct tProduct = productMapper.selectOne(eq);
        // Excel中有产品名称，但是数据库中没有找到，返回null
        if (tProduct == null) {
            return null;
        }
        return tProduct.getId();
    }

    /**
     * 获取产品名称下拉框数据
     *
     * @return
     */
    @Override
    public ResponseResult getNameOptions() {
        List<TProduct> tProducts = productMapper
                .selectList(new LambdaQueryWrapper<>(TProduct.class)
                        .select(TProduct::getId, TProduct::getName)
                        .orderByAsc(TProduct::getId));
        return ResponseResult.OK(tProducts);
    }
}
