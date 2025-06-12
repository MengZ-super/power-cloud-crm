package com.kurise.dlyk.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.kurise.dlyk.pojo.TTran;
import com.kurise.dlyk.vo.TranInfoRespVO;
import com.kurise.dlyk.vo.TranPageQueryVO;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

public interface TTranMapper extends BaseMapper<TTran> {
    int deleteByPrimaryKey(Integer id);

    int insert(TTran record);

    int insertSelective(TTran record);

    TTran selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(TTran record);

    int updateByPrimaryKey(TTran record);

    @Select("select sum(money) from t_tran where stage = 42")
    Integer selectBySuccessTranAmount();

    @Select("select sum(money) from t_tran")
    Integer selectByTotalTranAmount();

    @MapKey("year_month")
    List<Map<String, Object>> selectTranBarChartData();

    IPage<TranPageQueryVO> selectTransByPage(@Param("page") IPage<TTran> iPage);
    /**
     * 根据id查询交易
     * @param id
     * @return
     */
    TranInfoRespVO selectTranById(Integer id);
}