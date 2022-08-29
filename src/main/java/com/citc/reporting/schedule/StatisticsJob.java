package com.citc.reporting.schedule;


import com.citc.reporting.service.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;


/**
 * 定时统计数据，入库
 */
@Slf4j
@Component
public class StatisticsJob {

    @Resource
    private StatisticsProjectInfoService statisticsProjectInfoService;

    @Resource
    private StatisticsTestPlanService statisticsTestPlanService;

    @Resource
    private StatisticsApiInfoService statisticsApiInfoService;


    @Resource
    private StatisticsApiInfoServiceCheck statisticsApiInfoServiceCheck;

    @Resource
    private SwaggerimportinfoService swaggerimportinfoService;

    @Resource
    private StatisticsApiCaseInfoService statisticsApiCaseInfoService;

    @Resource
    private TestPlanApiCaseExecuteService testPlanApiCaseExecuteService;
    /**
     * 每日统计-项目信息
     * 每日 01:00:00 运行
     */
    @Scheduled(cron = "0 0/10 * * * ?")
    public void statisticsProjectInfo() {
        log.info("-----------每日统计-项目信息开始--------------");
        try {
            statisticsProjectInfoService.execute();
        } catch (Exception e) {
            log.error("Exception: StatisticsJob.statisticsProjectInfo()", e);
        }
        log.info("-----------每日统计-项目信息结束--------------");
    }

    /**
     * 每日统计-接口总数信息
     * 每10分钟一次运行
     */
    @Scheduled(cron = "0 0/15 * * * ?")
//    @Scheduled(cron = "0 0 0/2 * * ?")
    public void statisticsApiInfo() {
        log.info("-----------每日统计-接口信息开始--------------");
        try {
            statisticsApiInfoService.execute();
        } catch (Exception e) {
            log.error("Exception: StatisticsJob.statisticsProjectInfo()", e);
        }
        log.info("-----------每日统计-接口信息结束--------------");
    }

    /**
     * 每日统计-接口用例总数信息
     * 每3分钟一次运行
     */

    @Scheduled(cron = "0 0/17 * * * ?")
    public void statisticsApiCaseInfo() {
        log.info("-----------每日统计-接口用例信息开始--------------");
        try {
            statisticsApiCaseInfoService.execute();
        } catch (Exception e) {
            log.error("Exception: StatisticsJob.statisticsProjectInfo()", e);
        }
        log.info("-----------每日统计-接口用例信息结束--------------");
    }

    /**
     * 每日统计-swagger导入接口数
     * 每10分钟一次运行
     */

//    @Scheduled(cron = "30 0/30 * * * ?")
    public void statisticsApidefinitionInfo() {
        log.info("-----------每日统计-接口swagger导入信息开始--------------");
        try {
            swaggerimportinfoService.execute();
        } catch (Exception e) {
            log.error("Exception: StatisticsJob.statisticsProjectInfo()", e);
        }
        log.info("-----------每日统计-接口swagger导入信息结束--------------");
    }


    /**
     * 每日统计-测试计划执行信息
     * 每日 01:20:00 运行
     */
    @Scheduled(cron = "0 10 1 * * ?")
    public void statisticsTestPlan() {
        log.info("-----------每日统计-测试计划执行信息开始--------------");
        try {
            statisticsTestPlanService.execute();
        } catch (Exception e) {
            log.error("Exception: StatisticsJob.statisticsTestPlan():", e);
        }
        log.info("-----------每日统计-测试计划执行信息结束--------------");
    }


    /**
     * 每日统计-测试计划执行信息
     * 每日 01:20:00 运行
     */
    @Scheduled(cron = "0 0 20 27 8 ?")
    public void statisticsTestPlanResetting() {
        log.info("-----------每日统计-测试计划执行信息开始--------------");
        try {
            statisticsTestPlanService.testPlanResetting();
        } catch (Exception e) {
            log.error("Exception: StatisticsJob.statisticsTestPlan():", e);
        }
        log.info("-----------每日统计-测试计划执行信息结束--------------");
    }

    /**
     * 统计-测试计划执行接口用例信息
     */
    @Scheduled(cron = "0 12 18 22 4 ?")
    public void statisticsTestPlanHistoryApiCase() {
        log.info("-----------统计-测试计划执行接口用例信息开始--------------");
        try {
            testPlanApiCaseExecuteService.testPlanApiCase();
        } catch (Exception e) {
            log.error("Exception: StatisticsJob.testPlanApiCase():", e);
        }
        log.info("-----------统计-测试计划执行接口用例信息结束--------------");
    }



//    @Scheduled(cron = "0 0/10 * * * ?")
   /**
    * 每天晚上3点24执行
    * */
//    @Scheduled(cron = "0 24 3 * * ?")
    @Scheduled(cron = "0 50 10 29 8 ?")
    public void statisticsApiInfoCheck() {
        log.info("-----------每日清理项目下导入场景是别的项目下的接口统计-接口信息开始--------------");
        try {
            statisticsApiInfoServiceCheck.execute();
        } catch (Exception e) {
            log.error("Exception: StatisticsJob.statisticsProjectInfo()", e);
        }
        log.info("-----------每日清理项目下导入场景是别的项目下的接口统计-接口信息结束--------------");
    }
}
