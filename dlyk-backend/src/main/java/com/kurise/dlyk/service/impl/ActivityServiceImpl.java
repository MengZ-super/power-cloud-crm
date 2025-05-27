package com.kurise.dlyk.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.kurise.dlyk.constants.Constants;
import com.kurise.dlyk.dto.request.ActivityAddOrUpdateDTO;
import com.kurise.dlyk.dto.query.ActivityPageQueryDto;
import com.kurise.dlyk.enums.CodeEnum;
import com.kurise.dlyk.mapper.*;
import com.kurise.dlyk.pojo.*;
import com.kurise.dlyk.result.PageResponseResult;
import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.ActivityService;
import com.kurise.dlyk.service.ClueService;
import com.kurise.dlyk.utils.RedisUtils;
import com.kurise.dlyk.vo.ActivityDetailsRespVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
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
    private TUserMapper userMapper;

    @Autowired
    private TActivityRemarkMapper activityRemarkMapper;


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
        List<TUser> userList = userMapper.selectList(new QueryWrapper<TUser>()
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
    public ResponseResult addActivity(ActivityAddOrUpdateDTO activityDto) {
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
    public ResponseResult updateActivity(ActivityAddOrUpdateDTO activityDto) {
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
        // 判空
        if (CollectionUtils.isEmpty(ids)) {
            return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        }
        // 查询活动备注
        List<TActivityRemark> tActivityRemarks = activityRemarkMapper.selectList(
                new LambdaQueryWrapper<>(TActivityRemark.class)
                        .in(TActivityRemark::getActivityId, ids)
        );
        // 逻辑删除活动备注
        if (!tActivityRemarks.isEmpty()) {
            List<Integer> remarkIds = tActivityRemarks.stream().map(TActivityRemark::getId).toList();
            activityRemarkMapper.deleteByIds(remarkIds);
        }
        // 逻辑删除活动表数据
        return activityMapper.deleteByIds(ids) > 0 ? ResponseResult.OK() : ResponseResult.FAIL();
    }

    /**
     * 根据活动Id删除活动
     *
     * @param id
     * @return
     */
    @Override
    @Transactional
    public ResponseResult deleteActivity(Integer id) {
        // 活动表与很多表存在关联，删除活动时需要级联删除，代码实现较为复杂 不采用。方案一：修改表结构外键约束为级联删除 方案二：设置逻辑删除字段（推荐）
        // if (id == null) {
        //     return ResponseResult.FAIL(CodeEnum.PARAMS_IS_EMPTY);
        // }
        // // 查询该活动下的所有活动备注信息
        // List<TActivityRemark> tActivityRemarks = activityRemarkMapper.selectList(
        //         new LambdaQueryWrapper<>(TActivityRemark.class)
        //                 .eq(TActivityRemark::getActivityId, id)
        // );
        // if (!CollectionUtils.isEmpty(tActivityRemarks)) {
        //     // 获取该活动下的所有活动备注的id
        //     List<Integer> remarkIds = tActivityRemarks.stream().map(TActivityRemark::getId).toList();
        //
        //     // 根据Id删除该活动下的所有活动备注
        //     activityRemarkMapper.deleteAllRemarks(remarkIds);
        // }
        // // 查询线索
        // List<TClue> tClues = clueMapper.selectList(
        //         new LambdaQueryWrapper<>(TClue.class)
        //                 .eq(TClue::getActivityId, id)
        // );
        // // 如果该活动下没有线索直接删除
        // if (CollectionUtils.isEmpty(tClues)) {
        //     activityMapper.deleteById(id);
        //     return ResponseResult.OK();
        // }
        // /*
        //     该活动下存在线索则需要处理多个表
        //  */
        //
        // // 删除线索备注表数据
        // List<Integer> clueIds = tClues.stream().map(TClue::getId).toList();
        // List<Integer> clueRemarkIds = clueRemarkMapper.selectList(
        //         new LambdaQueryWrapper<>(TClueRemark.class)
        //                 .in(TClueRemark::getClueId, clueIds)
        // ).stream().map(TClueRemark::getId).toList();
        // clueRemarkMapper.deleteByIds(clueRemarkIds);
        //
        // List<Integer> customerIds = customerMapper.selectList(
        //         new LambdaQueryWrapper<>(TCustomer.class)
        //                 .in(TCustomer::getClueId, clueIds)
        // ).stream().map(TCustomer::getId).toList();
        //
        // // 删除客户备注
        // List<Integer> customerRemarkIds = customerRemarkMapper.selectList(
        //         new LambdaQueryWrapper<>(TCustomerRemark.class)
        //                 .in(TCustomerRemark::getCustomerId, customerIds)
        // ).stream().map(TCustomerRemark::getId).toList();
        // customerRemarkMapper.deleteByIds(customerRemarkIds);
        //
        // List<Integer> tranIds = tranMapper.selectList(
        //         new LambdaQueryWrapper<>(TTran.class)
        //                 .in(TTran::getCustomerId, customerIds)
        // ).stream().map(TTran::getId).toList();
        //
        // // 删除交易历史表数据
        // tranHistoryMapper.delete(
        //         new LambdaQueryWrapper<>(TTranHistory.class)
        //                 .in(TTranHistory::getTranId, tranIds)
        // );
        // // 删除交易备注表数据
        // tranRemarkMapper.delete(
        //         new LambdaQueryWrapper<>(TTranRemark.class)
        //                 .in(TTranRemark::getTranId, tranIds)
        // );
        // // 删除线索表数据
        // clueMapper.deleteById(id);
        //
        // // 删除活动表数据
        // int deleted = activityMapper.deleteById(id);
        // .....

        return activityMapper.deleteById(id) > 0 ? ResponseResult.OK() : ResponseResult.FAIL();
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
                        .select(TActivity::getId, TActivity::getName)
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
