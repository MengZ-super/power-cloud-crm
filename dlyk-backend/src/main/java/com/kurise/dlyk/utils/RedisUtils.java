package com.kurise.dlyk.utils;

import org.springframework.data.redis.core.*;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;
import java.util.stream.Collectors;

/**
 * 企业级Redis工具类（支持String和Object类型操作）
 */
@Component
public class RedisUtils {
    private final StringRedisTemplate stringRedisTemplate;
    private final RedisTemplate<String, Object> objectRedisTemplate;

    public RedisUtils(StringRedisTemplate stringRedisTemplate,
                      RedisTemplate<String, Object> objectRedisTemplate) {
        this.stringRedisTemplate = stringRedisTemplate;
        this.objectRedisTemplate = objectRedisTemplate;
    }

    // ============================== Key操作 ==============================

    /**
     * 删除单个key
     */
    public Boolean delete(String key) {
        return stringRedisTemplate.delete(key);
    }

    /**
     * 批量删除keys
     */
    public Long delete(Collection<String> keys) {
        return stringRedisTemplate.delete(keys);
    }

    /**
     * 是否存在key
     */
    public Boolean hasKey(String key) {
        return stringRedisTemplate.hasKey(key);
    }

    /**
     * 设置过期时间
     */
    public Boolean expire(String key, long timeout, TimeUnit unit) {
        return stringRedisTemplate.expire(key, timeout, unit);
    }

    // ============================== String操作 ==============================

    /**
     * 普通缓存获取
     */
    public String get(String key) {
        return stringRedisTemplate.opsForValue().get(key);
    }

    /**
     * 普通缓存放入
     */
    public void set(String key, String value) {
        stringRedisTemplate.opsForValue().set(key, value);
    }

    /**
     * 带过期时间的缓存放入
     */
    public void set(String key, String value, long timeout, TimeUnit unit) {
        stringRedisTemplate.opsForValue().set(key, value, timeout, unit);
    }

    /**
     * 递增/递减
     */
    public Long incrBy(String key, long delta) {
        return stringRedisTemplate.opsForValue().increment(key, delta);
    }

    /**
     * 原子性设置值并返回旧值
     */
    public String getAndSet(String key, String value) {
        return stringRedisTemplate.opsForValue().getAndSet(key, value);
    }

    // ============================== Hash操作 ==============================

    /**
     * 获取hash表字段值
     */
    public <T> T hGet(String key, String field, Class<T> type) {
        Object value = objectRedisTemplate.opsForHash().get(key, field);
        return type.cast(value);
    }

    /**
     * 设置hash表字段值
     */
    public void hPut(String key, String field, Object value) {
        objectRedisTemplate.opsForHash().put(key, field, value);
    }

    /**
     * 批量设置hash表字段
     */
    public void hPutAll(String key, Map<String, Object> map) {
        objectRedisTemplate.opsForHash().putAll(key, map);
    }

    // ============================== List操作 ==============================

    public Long lLeftPush(String key, String value) {
        return stringRedisTemplate.opsForList().leftPush(key, value);
    }

    public String lLeftPop(String key) {
        return stringRedisTemplate.opsForList().leftPop(key);
    }


    /**
     * 一次性存储list内容
     *
     * @param key
     * @param list
     * @param <T>
     */
    public <T> void lPushAll(String key, List<T> list) {
        list.forEach(item ->
                lLeftPush(key, JSONUtils.toJSON(item))
        );
    }

    /**
     * 获取list内容,list存储的 String类型数据
     */
    public List<String> lRange(String key, long start, long end) {
        return stringRedisTemplate.opsForList().range(key, start, end);
    }

    /**
     * 获取list内容 list存储任意数据
     *
     * @param key
     * @return
     */
    public List<Object> lRangeObjects(String key) {
        return objectRedisTemplate.opsForList().range(key, 0, -1);
    }

    /**
     * 获取list内容 list存储任意数据
     *
     * @param key
     * @param type
     * @param <T>
     * @return
     */
    public <T> List<T> lRangeAsList(String key, Class<T> type) {
        return objectRedisTemplate.opsForList().range(key, 0, -1)
                .stream()
                .map(type::cast)
                .collect(Collectors.toList());
    }
    // ============================== Set操作 ==============================

    public Long sAdd(String key, String... values) {
        return stringRedisTemplate.opsForSet().add(key, values);
    }

    public Set<String> sMembers(String key) {
        return stringRedisTemplate.opsForSet().members(key);
    }

    /**
     * 判断set是否包含value
     */
    public Boolean sIsMember(String key, String value) {
        return stringRedisTemplate.opsForSet().isMember(key, value);
    }

    // ============================== ZSet操作 ==============================

    public Boolean zAdd(String key, String value, double score) {
        return stringRedisTemplate.opsForZSet().add(key, value, score);
    }

    public Set<String> zRange(String key, long start, long end) {
        return stringRedisTemplate.opsForZSet().range(key, start, end);
    }

    // ============================== 高级功能 ==============================

    /**
     * 分布式锁获取
     */
    public Boolean tryLock(String lockKey, String clientId, long expireTime) {
        return stringRedisTemplate.opsForValue()
                .setIfAbsent(lockKey, clientId, expireTime, TimeUnit.SECONDS);
    }

    /**
     * 分布式锁释放
     */
    public Boolean releaseLock(String lockKey, String clientId) {
        String value = stringRedisTemplate.opsForValue().get(lockKey);
        if (clientId.equals(value)) {
            return stringRedisTemplate.delete(lockKey);
        }
        return false;
    }

    /**
     * 多级缓存查询
     */
    public <T> T getWithCache(String key, Class<T> type,
                              Supplier<T> loader, long timeout, TimeUnit unit) {
        T value = (T) objectRedisTemplate.opsForValue().get(key);
        if (value == null && loader != null) {
            value = loader.get();
            if (value != null) {
                objectRedisTemplate.opsForValue().set(key, value, timeout, unit);
            }
        }
        return value;
    }

    /**
     * 执行管道操作
     */
    public List<Object> executePipelined(RedisCallback<?> action) {
        return stringRedisTemplate.executePipelined(action);
    }

    // ============================== 监控统计 ==============================

    /**
     * 获取Redis统计信息
     */
    public Map<String, Object> getStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("keyspace", stringRedisTemplate.getConnectionFactory()
                .getConnection().serverCommands().info("keyspace"));
        return stats;
    }
}