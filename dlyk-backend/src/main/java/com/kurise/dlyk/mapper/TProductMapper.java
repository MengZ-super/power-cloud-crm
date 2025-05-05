package com.kurise.dlyk.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kurise.dlyk.pojo.TProduct;

public interface TProductMapper extends BaseMapper<TProduct> {
    int deleteByPrimaryKey(Integer id);

    int insert(TProduct record);

    int insertSelective(TProduct record);

    TProduct selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(TProduct record);

    int updateByPrimaryKey(TProduct record);
}