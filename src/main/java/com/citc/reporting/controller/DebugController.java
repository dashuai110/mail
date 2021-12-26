package com.citc.reporting.controller;

import com.citc.reporting.service.StatisticsProjectInfoService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RequestMapping("/")
@RestController
public class DebugController {

    @Resource
    private StatisticsProjectInfoService statisticsProjectInfoService;

    @RequestMapping("/test")
    public void statisticsProjectInfo() {
        statisticsProjectInfoService.execute();
    }
}
