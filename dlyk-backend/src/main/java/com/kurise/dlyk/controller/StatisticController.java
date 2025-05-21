package com.kurise.dlyk.controller;

import com.kurise.dlyk.result.ResponseResult;
import com.kurise.dlyk.service.StatisticService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 概览数据Controller
 *
 * @author admin
 */
@RestController
@RequestMapping("/statistic")
public class StatisticController {
    @Autowired
    private StatisticService statisticService;

    @GetMapping("/summary")
    public ResponseResult getSummary() {
        return statisticService.getSummary();
    }
}
