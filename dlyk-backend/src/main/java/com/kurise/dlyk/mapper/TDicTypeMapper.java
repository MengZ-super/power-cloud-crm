package com.kurise.dlyk.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kurise.dlyk.pojo.TDicType;

import java.util.List;

public interface TDicTypeMapper extends BaseMapper<TDicType> {

    List<TDicType> selectAll();
}