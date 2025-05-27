package com.kurise.dlyk.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kurise.dlyk.dto.query.ActivityRemarkPageQueryDto;
import com.kurise.dlyk.pojo.TActivityRemark;
import com.kurise.dlyk.vo.ActivityRemarkListRespVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface TActivityRemarkMapper extends BaseMapper<TActivityRemark> {

    /**
     * 备注列表分页查询
     *
     * @param offset
     * @param id
     * @return
     */
    List<ActivityRemarkListRespVO> selectRemarkPage(@Param("page") Integer offset, @Param("pageSize") Integer pageSize, @Param("activityId") Integer activityId, @Param("userId") Integer id);

    /**
     * 分页查询获取符合条件的备注列表总条数
     * @return
     */
    Long selectRemarkCounts(@Param("dto") ActivityRemarkPageQueryDto dto,  @Param("userId") Integer id);

    /**
     * 批量删除活动备注（物理删除）
     * @param remarkIds
     */
    void deleteAllRemarks(@Param("remarkIds") List<Integer> remarkIds);
}