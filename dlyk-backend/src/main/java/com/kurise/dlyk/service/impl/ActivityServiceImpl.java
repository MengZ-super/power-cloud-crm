package com.kurise.dlyk.service.impl;

import com.kurise.dlyk.dto.PageQueryDto;
import com.kurise.dlyk.enums.CodeEnum;
import com.kurise.dlyk.mapper.TActivityMapper;
import com.kurise.dlyk.mapper.TUserMapper;
import com.kurise.dlyk.pojo.TActivity;
import com.kurise.dlyk.pojo.TUser;
import com.kurise.dlyk.result.PageResponseResult;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ActivityServiceImpl implements ActivityService {
    @Autowired
    private TActivityMapper activityMapper;

    @Autowired
    private TUserMapper tUserMapper;

    /**
     * 活动列表分页查询
     *
     * @param pageQueryDto
     * @return
     */
    @Override
    @Cacheable(
            value = "activity:list:page",
            key = "'page:' + #pageQueryDto.page + ':size:' + #pageQueryDto.pageSize"
    )
    public ResponseResult list(PageQueryDto pageQueryDto) {
        if (pageQueryDto == null) {
            return ResponseResult.FAIL(CodeEnum.PAGE_IS_EMPTY);
        }
        pageQueryDto.checkParam();

        List<TActivity> records = activityMapper.selectOwnerByIdPage(
                (pageQueryDto.getPage() - 1) * pageQueryDto.getPageSize(), pageQueryDto.getPageSize()
        );

        PageResponseResult result = new PageResponseResult();
        result.setCurrentPage(Long.valueOf(pageQueryDto.getPage()));
        result.setRecords(records);
        result.setPageSize(Long.valueOf(pageQueryDto.getPageSize()));

        result.setTotal(activityMapper.selectCount(null));

        return ResponseResult.OK(result);
    }

    /**
     * 获取负责人列表
     *
     * @return
     */
    @Override
    public ResponseResult getOwnerList() {
        List<TUser> userList = tUserMapper.selectList(null);
        // 只收集id和name
        List<Map<String, Object>> OwnerList = userList.stream().map(
                        user -> {
                            Map<String, Object> map = new HashMap<>();
                            map.put("id", user.getId());
                            map.put("name", user.getName());
                            return map;
                        })
                .toList();
        return ResponseResult.OK(OwnerList);
    }
}
