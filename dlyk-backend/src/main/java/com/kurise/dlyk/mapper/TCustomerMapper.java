package com.kurise.dlyk.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.kurise.dlyk.excel.CustomerExcel;
import com.kurise.dlyk.pojo.TCustomer;
import com.kurise.dlyk.vo.CustomerInfoRespVO;
import com.kurise.dlyk.vo.CustomerPageQueryVO;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface TCustomerMapper extends BaseMapper<TCustomer> {
    int deleteByPrimaryKey(Integer id);

    int insertSelective(TCustomer record);

    TCustomer selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(TCustomer record);

    int updateByPrimaryKey(TCustomer record);
    /**
     * 客户列表分页查询
     *
     * @param page
     * @return
     */
    IPage<CustomerPageQueryVO> selectCustomerPage(@Param("page") IPage<CustomerPageQueryVO> page);

    /**
     * 客户列表Excel
     * @return
     */
    List<CustomerExcel> selectCustomerByExcel(@Param("idList") List<String> idList);

    /**
     * 统计客户数据柱状图
     * @return
     */
    @MapKey("year_month")
    List<Map<String, Object>> selectCustomerBarChartData();
    /**
     * 根据id客户信息查询
     *
     * @param id
     * @return
     */
    CustomerInfoRespVO selectCustomerInfoById(Integer id);
}