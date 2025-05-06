package com.kurise.dlyk.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kurise.dlyk.constants.Constants;
import com.kurise.dlyk.dto.request.ActivityAddOrUpdateDto;
import com.kurise.dlyk.dto.query.ActivityPageQueryDto;
import com.kurise.dlyk.enums.CodeEnum;
import com.kurise.dlyk.mapper.TActivityMapper;
import com.kurise.dlyk.mapper.TActivityRemarkMapper;
import com.kurise.dlyk.mapper.TUserMapper;
import com.kurise.dlyk.pojo.TActivity;
import com.kurise.dlyk.pojo.TActivityRemark;
import com.kurise.dlyk.pojo.TUser;
import com.kurise.dlyk.result.PageResponseResult;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.ActivityService;
import com.kurise.dlyk.utils.RedisUtils;
import com.kurise.dlyk.vo.ActivityDetailsRespVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Service
public class ActivityServiceImpl implements ActivityService {
    @Autowired
    private TActivityMapper activityMapper;

    @Autowired
    private RedisUtils redisUtils;

    @Autowired
    private TUserMapper tUserMapper;

    @Autowired
    private TActivityRemarkMapper tActivityRemarkMapper;

    /**
     * 活动列表分页查询+条件查询
     * 缓存思路：给每个分页构建一个缓存 key
     *
     * @param pageQueryDto
     * @return
     */
    @Override
    // @Cacheable(value = "activity:List", key = "#pageQueryDto.cacheKey()")
    public ResponseResult list(ActivityPageQueryDto pageQueryDto) {
        // 1. 检查分页参数
        if (pageQueryDto == null) {
            return ResponseResult.FAIL(CodeEnum.PAGE_IS_EMPTY);
        }
        pageQueryDto.checkParam();

        // 2. 封装分页结果（页码 页大小）
        PageResponseResult result = new PageResponseResult();
        result.setCurrentPage(Long.valueOf(pageQueryDto.getPage()));
        result.setPageSize(Long.valueOf(pageQueryDto.getPageSize()));

        // 3. 从缓存中获取活动列表
        // String buildCacheKey = buildCacheKey(pageQueryDto);
        // List<Object> cachedList = redisUtils.lRangeObjects(buildCacheKey);

        // 4. 如果缓存命中，直接返回
        // if (!CollectionUtils.isEmpty(cachedList)) {
        //     result.setRecords(cachedList);
        //     result.setTotal(activityMapper.selectCountByCondition(pageQueryDto));
        //     return ResponseResult.OK(result);
        // }

        // 5. 缓存不命中，从数据库查询
        List<TActivity> records = activityMapper.selectOwnerByIdPage(
                (pageQueryDto.getPage() - 1) * pageQueryDto.getPageSize(), pageQueryDto.getPageSize()
                , pageQueryDto);

        // 6. 封装分页结果
        result.setRecords(records);
        result.setPageSize(Long.valueOf(pageQueryDto.getPageSize()));
        result.setTotal(activityMapper.selectCountByCondition(pageQueryDto));

        // // 7. 删除旧缓存，避免脏数据
        // redisUtils.delete(buildCacheKey);
        //
        // // 8. 把活动列表放入缓存
        // redisUtils.lPushAll(buildCacheKey, records);
        //
        // // 9. 设置过期时间
        // redisUtils.expire(buildCacheKey, 1, TimeUnit.DAYS);

        return ResponseResult.OK(result);
    }

    /**
     * 获取负责人列表
     *
     * @return
     */
    @Override
    public ResponseResult getOwnerList() {
        // 1. 从缓存获取完整列表
        List<Object> cachedList = redisUtils.lRangeObjects(Constants.REDIS_OWNER_KEY);

        // 1.1 缓存命中，直接返回
        if (!CollectionUtils.isEmpty(cachedList)) {
            return ResponseResult.OK(cachedList);
        }

        // 2. 缓存未命中，查询数据库
        List<TUser> userList = tUserMapper.selectList(new QueryWrapper<TUser>()
                .select("id", "name")
                .orderByDesc("id"));

        // 3. 获取负责人列表 筛选id name
        List<Map<String, Object>> ownerList = userList.stream()
                .map(user -> {
                    Map<String, Object> map = new HashMap<>(2);
                    map.put("id", user.getId());
                    map.put("name", user.getName());
                    return map;
                })
                .collect(Collectors.toList());

        // 4. 删除旧缓存（直接存入对象，由配置的序列化器处理）避免脏数据
        redisUtils.delete(Constants.REDIS_OWNER_KEY);

        // 5. 把负责人列表放入缓存
        redisUtils.lPushAll(Constants.REDIS_OWNER_KEY, ownerList);

        // 6. 设置过期时间
        redisUtils.expire(Constants.REDIS_OWNER_KEY, 1, TimeUnit.DAYS);

        return ResponseResult.OK(ownerList);
    }

    /**
     * 录入市场活动
     *
     * @param activityDto
     * @return
     */
    @Override
    @CacheEvict(value = "activity:List", allEntries = true)
    public ResponseResult addActivity(ActivityAddOrUpdateDto activityDto) {
        if (activityDto == null) {
            ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        assert activityDto != null;
        activityDto.setId(null);
        TActivity tActivity = new TActivity();
        BeanUtils.copyProperties(activityDto, tActivity);
        activityMapper.insert(tActivity);
        return ResponseResult.OK();
    }

    /**
     * 根据活动Id查询活动详情
     *
     * @param id 活动Id
     * @return
     */
    @Override
    // @Cacheable(value = "activity:Details", key = "#id")
    public ResponseResult getActivityById(Integer id) {
        // 活动Id判空
        if (id == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        // 返回到前端的VO对象
        ActivityDetailsRespVO activityDetailsRespVO = activityMapper.selectDetailsById(id);
        return ResponseResult.OK(activityDetailsRespVO);
    }

    /**
     * 更新活动信息
     *
     * @param activityDto
     * @return
     */
    @Override
    @CacheEvict(value = "activity:List", allEntries = true)
    public ResponseResult updateActivity(ActivityAddOrUpdateDto activityDto) {
        if (activityDto == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        TActivity tActivity = new TActivity();
        BeanUtils.copyProperties(activityDto, tActivity);
        int updated = activityMapper.updateById(tActivity);
        if (updated != 1) {
            return ResponseResult.FAIL(CodeEnum.DATA_ACCESS_EXCEPTION);
        }
        return ResponseResult.OK();
    }

    /**
     * 批量删除活动
     *
     * @param ids
     * @return
     */
    @Override
    @Transactional
    public ResponseResult batchDeleteActivity(List<Integer> ids) {
        if (CollectionUtils.isEmpty(ids)) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        // 删除对应的活动备注 使用in语句 debug发现备注已经逻辑删除 没有问题
        tActivityRemarkMapper.delete(
                new LambdaQueryWrapper<>(TActivityRemark.class)
                        .in(TActivityRemark::getActivityId, ids)
        );
        // todo 还需要删除互动线索
        // 返回成功删除的记录数 这里报错
        int deleted = activityMapper.deleteByIds(ids);
        if (deleted <= 0) {
            return ResponseResult.FAIL(CodeEnum.DATA_ACCESS_EXCEPTION);
        }
        return ResponseResult.OK(deleted);
    }

    /**
     * 根据活动Id删除活动
     *
     * @param id
     * @return
     */
    @Override
    public ResponseResult deleteActivity(Integer id) {
        if (id == null) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        int deleted = activityMapper.deleteById(id);
        if (deleted != 1) {
            return ResponseResult.FAIL(CodeEnum.DATA_ACCESS_EXCEPTION);
        }
        return ResponseResult.OK();
    }

    /**
     * 获取活动负责人的下拉选项（id，name）
     *
     * @return
     */
    @Override
    public ResponseResult getActivityNameOptions() {
        List<TActivity> selectList = activityMapper.selectList(
                new LambdaQueryWrapper<>(TActivity.class)
                        .select(TActivity::getId,TActivity::getName)
                        .orderByAsc(TActivity::getId)
        );
        return ResponseResult.OK(selectList);
    }

    // 构建缓存key，包含查询条件
    private String buildCacheKey(ActivityPageQueryDto dto) {
        StringBuilder keyBuilder = new StringBuilder(Constants.REDIS_ACTIVITY_KEY);
        // 解决了切换分数据不发生变化的bug
        keyBuilder.append(":page:").append(dto.getPage());
        keyBuilder.append(":size:").append(dto.getPageSize());
        if (dto.getOwner() != null) {
            keyBuilder.append(":owner:").append(dto.getOwner());
        }
        if (dto.getName() != null) {
            keyBuilder.append(":name:").append(dto.getName());
        }
        if (dto.getStartTime() != null) {
            keyBuilder.append(":startTime:").append(dto.getStartTime());
        }
        if (dto.getEndTime() != null) {
            keyBuilder.append(":endTime:").append(dto.getEndTime());
        }
        if (dto.getCost() != null) {
            keyBuilder.append(":cost:").append(dto.getCost());
        }
        if (dto.getCreateTime() != null) {
            keyBuilder.append(":createTime:").append(dto.getCreateTime());
        }
        return keyBuilder.toString();
    }
}
