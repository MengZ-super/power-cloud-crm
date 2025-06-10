package com.kurise.dlyk.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kurise.dlyk.pojo.TCustomerRemark;
import com.kurise.dlyk.vo.CustomerRemarkRespVO;
import org.apache.ibatis.annotations.Param;

public interface TCustomerRemarkMapper extends BaseMapper<TCustomerRemark> {
    int deleteByPrimaryKey(Integer id);

    int insert(TCustomerRemark record);

    int insertSelective(TCustomerRemark record);

    TCustomerRemark selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(TCustomerRemark record);

    int updateByPrimaryKey(TCustomerRemark record);

    /**
     * 分页查询
     *
     * @param pageObj
     * @param wrapper
     * @return
     */
    IPage<CustomerRemarkRespVO> listByPage(Page<CustomerRemarkRespVO> pageObj, @Param(Constants.WRAPPER) LambdaQueryWrapper<TCustomerRemark> wrapper);
}