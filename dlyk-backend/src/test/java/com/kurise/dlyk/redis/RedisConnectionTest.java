package com.kurise.dlyk.redis;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;

@SpringBootTest
public class RedisConnectionTest {

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    @Test
    void testConnection() {
        redisTemplate.opsForValue().set("test", "hello");
        assert "hello".equals(redisTemplate.opsForValue().get("test"));
    }
}