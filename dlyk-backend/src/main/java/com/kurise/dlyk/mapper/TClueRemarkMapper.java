package com.kurise.dlyk.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.kurise.dlyk.pojo.TClueRemark;
import com.kurise.dlyk.vo.ClueRemarkPageQueryVO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;

public interface TClueRemarkMapper extends BaseMapper<TClueRemark> {

    /**
     * 线索备注分页查询
     *
     * @param page
     * @param wrapper
     * @return
     */
    IPage<ClueRemarkPageQueryVO> selectByPage(IPage<TClueRemark> page, @Param(Constants.WRAPPER) LambdaQueryWrapper<TClueRemark> wrapper);

    @Delete("delete from t_clue_remark where id = #{id}")
    void removeByIdNotDeleted(Integer id);
}