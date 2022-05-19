package com.citc.reporting.service;

import com.citc.reporting.dao.entity.*;
import com.citc.reporting.dao.mapper.secondary.*;
import com.citc.reporting.dto.ApiOldDynamicAgilePlanDto;
import com.mysql.cj.util.LogUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestParam;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;
import java.util.stream.Collectors;

@Slf4j
@Service
@Transactional(rollbackFor = Exception.class)
public class StatisticTablesService {
    @Resource
    StatisticsTestPlanApiCaseExecuteMapper statisticsTestPlanApiCaseExecuteMapper;
    @Resource
    ApiCaseCountIdMapper apiCaseCountIdMapper;
    @Resource
    StatisticsTestPlanExecuteMapper statisticsTestPlanExecuteMapper;
    @Resource
    ApiCountIdMapper apiCountIdMapper;
    @Resource
    StatisticsProjectInfoMapper statisticsProjectInfoMapper;


    public ApiOldDynamicAgilePlanDto selcetTables(String startTime, String endTime, List<String> projectIds) {
        ApiOldDynamicAgilePlanDto apiOldDynamicAgilePlanDto = new ApiOldDynamicAgilePlanDto();
        List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = statisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
        log.info("查询的值 接口用例执行查询" );
        List<ApiCaseCountId> apiCaseCountIds = apiCaseCountIdMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
        log.info("查询的值 接口值" );
        List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = statisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
        log.info("查询的值 接口执行" );
        List<StatisticsProjectInfo> statisticsProjectInfos = statisticsProjectInfoMapper.listByProjectds(projectIds);
        log.info("查询的值" + statisticsProjectInfos.toString());
        List<ApiCountId> apiCountIds = apiCountIdMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
        //组装执行用例数
        if (CollectionUtils.isNotEmpty(statisticsTestPlanApiCaseExecutes)) {
            apiOldDynamicAgilePlanDto.setApiCaseNum(String.valueOf(statisticsTestPlanApiCaseExecutes.size()));
        }
        //组长测试用例数
        if (CollectionUtils.isNotEmpty(apiCaseCountIds)) {
            List<ApiCaseCountId> removeNullApiCaseId = apiCaseCountIds.stream().filter(item -> item.getApiCaseId() != null).collect(Collectors.toList());
            List<ApiCaseCountId> apiCaseCountIdsDisinct = removeNullApiCaseId
                    .stream()
                    .collect(Collectors.collectingAndThen(Collectors.toCollection(() ->
                            new TreeSet<>(Comparator.comparing(ApiCaseCountId::getApiCaseId))), ArrayList::new));
            apiOldDynamicAgilePlanDto.setApiAllCaseNum(String.valueOf(apiCaseCountIdsDisinct.size()));
        }
        //组装执行接口数
        if (CollectionUtils.isNotEmpty(statisticsTestPlanExecuteList)) {
            apiOldDynamicAgilePlanDto.setApiNum(String.valueOf(statisticsTestPlanExecuteList.size()));
        }
        //组装接口数
        if (CollectionUtils.isNotEmpty(apiCountIds)) {
            List<ApiCountId> removeNullApiId = apiCountIds.stream().filter(item -> item.getApiId() != null).collect(Collectors.toList());
            List<ApiCountId> apiCountIdListDisinct = removeNullApiId
                    .stream()
                    .collect(Collectors.collectingAndThen(Collectors.toCollection(() ->
                            new TreeSet<>(Comparator.comparing(ApiCountId::getApiId))), ArrayList::new));
            apiOldDynamicAgilePlanDto.setApiAllNum(String.valueOf(apiCountIdListDisinct.size()));
        }
        //组装场景，测试计划数
        if (CollectionUtils.isNotEmpty(statisticsProjectInfos)) {
            List<StatisticsProjectInfo> removeNullScenario = statisticsProjectInfos.stream().filter(item -> item.getScenarioNum() != null).collect(Collectors.toList());
            List<StatisticsProjectInfo> removeNullTestPlan = removeNullScenario.stream().filter(item -> item.getTestPlanNum() != null).collect(Collectors.toList());
            apiOldDynamicAgilePlanDto.setScenarioNum(String.valueOf(removeNullTestPlan.stream().mapToLong(StatisticsProjectInfo::getScenarioNum).sum()));
            apiOldDynamicAgilePlanDto.setTestPlanNum(String.valueOf(removeNullTestPlan.stream().mapToLong(StatisticsProjectInfo::getTestPlanNum).sum()));
        }
        return apiOldDynamicAgilePlanDto;
    }

}
