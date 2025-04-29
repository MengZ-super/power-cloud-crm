package com.kurise.dlyk.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kurise.dlyk.dto.query.ActivityPageQueryDto;
import com.kurise.dlyk.pojo.TActivity;
import com.kurise.dlyk.vo.ActivityDetailsRespVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface TActivityMapper extends BaseMapper<TActivity> {
    int deleteByPrimaryKey(Integer id);

    int insert(TActivity record);

    int insertSelective(TActivity record);

    TActivity selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(TActivity record);

    int updateByPrimaryKey(TActivity record);

    /**
     * 分页查询
     *
     * @param offset
     * @param limit
     * @return
     */
    List<TActivity> selectOwnerByIdPage(@Param("page") int offset, @Param("size") int limit, @Param("dto") ActivityPageQueryDto dto);

    /**
     * 查询总数（带条件查询）
     * @param pageQueryDto
     * @return
     */
    Long selectCountByCondition(@Param("dto") ActivityPageQueryDto pageQueryDto);

    /**
     * 根据Id查询活动详情
     * @param id
     * @return
     */
    ActivityDetailsRespVO selectDetailsById(Integer id);
}