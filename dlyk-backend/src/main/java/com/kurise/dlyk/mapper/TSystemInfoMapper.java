package com.kurise.dlyk.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kurise.dlyk.pojo.TSystemInfo;

public interface TSystemInfoMapper extends BaseMapper<TSystemInfo> {
    int deleteByPrimaryKey(Integer id);

    int insert(TSystemInfo record);

    int insertSelective(TSystemInfo record);

    TSystemInfo selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(TSystemInfo record);

    int updateByPrimaryKey(TSystemInfo record);
}