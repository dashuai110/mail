package com.citc.reporting.controller;

import com.citc.reporting.service.StatisticsApiCaseInfoService;
import com.citc.reporting.service.StatisticsProjectInfoService;
import com.citc.reporting.service.TestPlanExecuteService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author shahaiinfo666
 */
@RequestMapping("/")
@RestController
public class DebugController {

    @Resource
    private StatisticsProjectInfoService statisticsProjectInfoService;

    @Resource
    private TestPlanExecuteService testPlanExecuteService;

    @Resource
    private StatisticsApiCaseInfoService statisticsApiCaseInfoService;


    @RequestMapping("/test")
    public void statisticsProjectInfo() {
        statisticsProjectInfoService.execute();
    }

    @GetMapping(value = "/testa/{testPlanId}")
    public void test(@PathVariable String testPlanId) {
        testPlanExecuteService.saveResult(testPlanId);
        testPlanExecuteService.saveDynamicAgile(testPlanId);
    }

    @GetMapping(value = "/test/testExecute")
    public void testExecute() {
        statisticsApiCaseInfoService.execute();
    }
}
