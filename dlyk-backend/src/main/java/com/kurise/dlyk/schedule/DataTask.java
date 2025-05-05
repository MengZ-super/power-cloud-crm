package com.kurise.dlyk.schedule;

import com.kurise.dlyk.service.DicTypeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.concurrent.TimeUnit;

@Component
@Slf4j
public class DataTask {

    @Autowired
    private DicTypeService dicTypeService;
    /**
     * 字典类型表缓存刷新
     */
    @Scheduled(fixedDelayString = "${project.task.delay}", zone = "Asia/Shanghai"
            , timeUnit = TimeUnit.MILLISECONDS, initialDelay = 1000)
    public void task() {
        dicTypeService.refreshAllDicValue();
        log.info("刷新字典值缓存:{}", LocalDateTime.now());
    }
}
