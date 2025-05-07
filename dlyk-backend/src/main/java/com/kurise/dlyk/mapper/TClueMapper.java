package com.kurise.dlyk.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.kurise.dlyk.pojo.TClue;
import com.kurise.dlyk.vo.ClueDetailsRespVO;
import com.kurise.dlyk.vo.CluePageQueryVO;
import org.apache.ibatis.annotations.Param;

public interface TClueMapper extends BaseMapper<TClue> {

    /**
     * 线索管理分页查询
     * @param page
     * @param wrapper
     * @return
     */
    IPage<CluePageQueryVO> selectCluePageWithJoin(IPage<TClue> page, @Param(Constants.WRAPPER) LambdaQueryWrapper<TClue> wrapper);
    /**
     * 根据线索Id查询详情
     *
     * @param id
     * @return
     */
    ClueDetailsRespVO getClueById(Integer id);
}