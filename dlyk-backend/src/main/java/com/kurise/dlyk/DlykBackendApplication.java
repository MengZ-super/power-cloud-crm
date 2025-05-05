package com.kurise.dlyk;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
@MapperScan("com.kurise.dlyk.mapper")
@EnableCaching
@EnableScheduling
public class DlykBackendApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(DlykBackendApplication.class, args);
        System.out.println("RedisTemplate Bean exists: " + Arrays.toString(context.getBeanNamesForType(RedisTemplate.class)));
    }

}
