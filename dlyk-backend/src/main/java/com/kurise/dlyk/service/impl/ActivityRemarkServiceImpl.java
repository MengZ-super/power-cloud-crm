package com.kurise.dlyk.service.impl;

import com.kurise.dlyk.dto.query.ActivityRemarkPageQueryDto;
import com.kurise.dlyk.dto.request.ActivityRemarkDto;
import com.kurise.dlyk.enums.CodeEnum;
import com.kurise.dlyk.mapper.TActivityRemarkMapper;
import com.kurise.dlyk.pojo.TActivityRemark;
import com.kurise.dlyk.pojo.TUser;
import com.kurise.dlyk.result.PageResponseResult;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.ActivityRemarkService;
import com.kurise.dlyk.vo.ActivityRemarkListRespVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ActivityRemarkServiceImpl implements ActivityRemarkService {

    @Autowired
    private TActivityRemarkMapper activityRemarkMapper;

    /**
     * 添加活动备注
     *
     * @param activityRemark
     * @return
     */
    @Override
    @CacheEvict(value = "activityRemark:List", allEntries = true)
    public ResponseResult addActivityRemark(TActivityRemark activityRemark) {
        if (activityRemark == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        activityRemarkMapper.insert(activityRemark);
        return ResponseResult.OK();
    }

    /**
     * 分页查询活动备注列表
     *
     * @param dto
     * @return
     */
    @Override
    // @Cacheable(value = "activityRemark:List", key = "#dto.cacheKey()")
    public ResponseResult getActivityRemarkList(ActivityRemarkPageQueryDto dto) {
        if (dto == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        dto.checkParam();
        // 从SpringSecurity上下文中获取当前登录用户信息
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        TUser user = (TUser) authentication.getPrincipal();

        int offset = (dto.getPage() - 1) * dto.getPageSize();
        List<ActivityRemarkListRespVO> activityRemarkListRespVOS = activityRemarkMapper.selectRemarkPage(
                offset, dto.getPageSize(), dto.getActivityId(), user.getId());

        PageResponseResult result = new PageResponseResult();
        result.setCurrentPage(Long.valueOf(dto.getPage()));
        result.setPageSize(Long.valueOf(dto.getPageSize()));
        // bug
        result.setTotal(activityRemarkMapper.selectRemarkCounts(dto, user.getId()));
        result.setRecords(activityRemarkListRespVOS);

        return ResponseResult.OK(result);
    }

    /**
     * 根据备注id查询活动备注
     *
     * @param id
     * @return
     */
    @Override
    public ResponseResult getActivityRemarkById(Integer id) {
        return ResponseResult.OK(activityRemarkMapper.selectById(id));
    }

    /**
     * 根据备注Id修改活动备注
     *
     * @param dto
     * @return
     */
    @Override
    public ResponseResult updateActivityRemark(ActivityRemarkDto dto) {
        if (dto == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        if (dto.getNoteContent().isEmpty()) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        TActivityRemark remark = new TActivityRemark();
        BeanUtils.copyProperties(dto, remark);
        int success = activityRemarkMapper.updateById(remark);
        if (success != 1) {
            return ResponseResult.FAIL(CodeEnum.DATA_ACCESS_EXCEPTION);
        }
        return ResponseResult.OK();
    }

    /**
     * 删除活动备注
     *
     * @param id
     * @return
     */
    @Override
    public ResponseResult deleteActivityRemark(Integer id) {
        if (id == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        int deleted = activityRemarkMapper.deleteById(id);
        if (deleted != 1){
            return ResponseResult.FAIL(CodeEnum.DATA_ACCESS_EXCEPTION);
        }
        return ResponseResult.OK();
    }
}
