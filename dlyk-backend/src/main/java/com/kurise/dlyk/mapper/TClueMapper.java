package com.kurise.dlyk.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.kurise.dlyk.pojo.TClue;
import com.kurise.dlyk.vo.CluePageQueryVO;
import org.apache.ibatis.annotations.Param;

public interface TClueMapper extends BaseMapper<TClue> {
    int deleteByPrimaryKey(Integer id);

    int insert(TClue record);

    int insertSelective(TClue record);

    TClue selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(TClue record);

    int updateByPrimaryKey(TClue record);

    /**
     * 线索管理分页查询
     * @param page
     * @param wrapper
     * @return
     */
    IPage<CluePageQueryVO> selectCluePageWithJoin(IPage<TClue> page, @Param(Constants.WRAPPER) LambdaQueryWrapper<TClue> wrapper);
}