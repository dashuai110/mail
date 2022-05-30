package com.citc.reporting.service;

import com.citc.reporting.dao.entity.*;
import com.citc.reporting.dao.mapper.primary.OrganizationMapper;
import com.citc.reporting.dao.mapper.secondary.*;
import com.citc.reporting.dto.ApiOldDynamicAgilePlanDto;
import com.citc.reporting.reportingenum.ReportingEnum;
import com.mysql.cj.util.LogUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestParam;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;

/**
 * 统计类
 * @author shahaiinfo666
 */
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
    @Resource
    private TestPlanExecuteService testPlanExecuteService;

    @Resource
    private NetAfterStatisticsTestPlanApiCaseExecuteMapper netAfterStatisticsTestPlanApiCaseExecuteMapper;


    @Resource
    private NetCollectionStatisticsTestPlanApiCaseExecuteMapper netCollectionStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private NetAfterStatisticsTestPlanExecuteMapper netAfterStatisticsTestPlanExecuteMapper;

    @Resource
    private NetCollectionStatisticsTestPlanExecuteMapper netCollectionStatisticsTestPlanExecuteMapper;


    @Resource
    private WlcptocAfterStatisticsTestPlanApiCaseExecuteMapper wlcptocAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private WlcptocAfterStatisticsTestPlanExecuteMapper wlcptocAfterStatisticsTestPlanExecuteMapper;

    @Resource
    private WlcptocStatisticsTestPlanApiCaseExecuteMapper wlcptocStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private WlcptocStatisticsTestPlanExecuteMapper wlcptocStatisticsTestPlanExecuteMapper;


    @Resource
    private ShrdcAfterStatisticsTestPlanApiCaseExecuteMapper shrdcAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private ShrdcAfterStatisticsTestPlanExecuteMapper shrdcAfterStatisticsTestPlanExecuteMapper;

    @Resource
    private ShrdcCollectionStatisticsTestPlanApiCaseExecuteMapper shrdcCollectionStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private ShrdcCollectionStatisticsTestPlanExecuteMapper shrdcCollectionStatisticsTestPlanExecuteMapper;

    @Resource
    private NetpdwAfterStatisticsTestPlanApiCaseExecuteMapper netpdwAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private NetpdWcollectionStatisticsTestPlanApiCaseExecuteMapper netpdWcollectionStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private NetrdWcollectionAfterStatisticsTestPlanExecuteMapper netrdWcollectionAfterStatisticsTestPlanExecuteMapper;

    @Resource
    private NetrdWcollectionStatisticsTestPlanExecuteMapper netrdWcollectionStatisticsTestPlanExecuteMapper;

    @Resource
    private NetrdwAfterStatisticsTestPlanApiCaseExecuteMapper  netrdwAfterStatisticsTestPlanApiCaseExecuteMapper;
    @Resource
    private   NetrdWcollectionStatisticsTestPlanApiCaseExecuteMapper netrdWcollectionStatisticsTestPlanApiCaseExecuteMapper;
    @Resource
    private WlcptobAfterStatisticsTestPlanApiCaseExecuteMapper wlcptobAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private WlcptobAfterStatisticsTestPlanExecuteMapper wlcptobAfterStatisticsTestPlanExecuteMapper;

    @Resource
    private WlcptobStatisticsTestPlanApiCaseExecuteMapper wlcptobStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private WlcptobStatisticsTestPlanExecuteMapper wlcptobStatisticsTestPlanExecuteMapper;

    @Resource
    private NetpdAfterStatisticsTestPlanApiCaseExecuteMapper netpdAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private NetpdAfterStatisticsTestPlanExecuteMapper netpdAfterStatisticsTestPlanExecuteMapper;

    @Resource
    private NetpdCollectionStatisticsTestPlanApiCaseExecuteMapper netpdCollectionStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private NetpdCollectionStatisticsTestPlanExecuteMapper netpdCollectionStatisticsTestPlanExecuteMapper;

    @Resource
    private FiveAfterStatisticsTestPlanApiCaseExecuteMapper fiveAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private FiveAfterStatisticsTestPlanExecuteMapper fiveAfterStatisticsTestPlanExecuteMapper;

    @Resource
    private FiveCollectionStatisticsTestPlanApiCaseExecuteMapper fiveCollectionStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private FiveCollectionStatisticsTestPlanExecuteMapper fiveCollectionStatisticsTestPlanExecuteMapper;

    @Resource
    private OrganizationMapper organizationMapper;

//    private final Long HALF_NEXT_STATISTIC = 1656604800000L;

    private final Long HALF_NEXT_STATISTIC  =  1653407999999L;
    public ApiOldDynamicAgilePlanDto selectTables(String startTime, String endTime, List<String> projectIds, String organizationId) {
        Organization organization = organizationMapper.selectByPrimaryKey(organizationId);
        if (StringUtils.isEmpty(organization.getTfsId() + "")) {
            return null;
        }
        return switchCollectionName(String.valueOf(organization.getTfsId()), startTime, endTime, projectIds);
    }


    public void transferTables( String organizationId) {
        Organization organization = organizationMapper.selectByPrimaryKey(organizationId);
        if (StringUtils.isNotEmpty(organization.getTfsId() + "")) {
            StatisticsTestPlanApiCaseExecuteExample statisticsTestPlanApiCaseExecuteExample=new StatisticsTestPlanApiCaseExecuteExample();
            statisticsTestPlanApiCaseExecuteExample.createCriteria().andOrganizationIdEqualTo(organizationId);
            StatisticsTestPlanExecuteExample statisticsProjectInfoExample=new StatisticsTestPlanExecuteExample();
            statisticsProjectInfoExample.createCriteria().andOrganizationIdEqualTo(organizationId);
            List<StatisticsTestPlanExecute> testPlanExecuteList=statisticsTestPlanExecuteMapper.selectByExample(statisticsProjectInfoExample);
            List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecuteList= statisticsTestPlanApiCaseExecuteMapper.selectByExample(statisticsTestPlanApiCaseExecuteExample);
            Long execTime=System.currentTimeMillis();

            testPlanExecuteService.switchCollectionName(String.valueOf(organization.getTfsId()),execTime,testPlanExecuteList,statisticsTestPlanApiCaseExecuteList);
        }


    }


//todo 不按照上半年下半年和上下半年联合组装查询直接都查询
    private ApiOldDynamicAgilePlanDto switchCollectionName(String tfsId, String startTime, String endTime, List<String> projectIds) {
        ApiOldDynamicAgilePlanDto apiOldDynamicAgilePlanDto = null;
        List<ApiCaseCountId> apiCaseCountIds = apiCaseCountIdMapper.selectByTime(projectIds);
        List<StatisticsProjectInfo> statisticsProjectInformation = statisticsProjectInfoMapper.listByProjectds(projectIds);
        List<ApiCountId> apiCountIds = apiCountIdMapper.selectByTime(projectIds);
        switch (Objects.requireNonNull(ReportingEnum.getById(String.valueOf(tfsId)))) {
            case NET_COLLECTION:
//                if (Long.valueOf(startTime) > HALF_NEXT_STATISTIC) {
//                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = netAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
//                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = netAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
//                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInformation, apiCountIds);
//                } else if (Long.valueOf(endTime) > HALF_NEXT_STATISTIC && Long.valueOf(startTime) < HALF_NEXT_STATISTIC) {
//
//                } else {
//                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = netCollectionStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
//                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = netCollectionStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
//                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInformation, apiCountIds);
//                }

                List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = netAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = netAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesBefore = netCollectionStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListBefore = netCollectionStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
//                if (CollectionUtils.isNotEmpty(statisticsTestPlanApiCaseExecutes)){
                    statisticsTestPlanApiCaseExecutes.addAll(statisticsTestPlanApiCaseExecutesBefore);
//                }
//                if (CollectionUtils.isNotEmpty(statisticsTestPlanExecuteList)){
                    statisticsTestPlanExecuteList.addAll(statisticsTestPlanExecuteListBefore);
//                }
                apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInformation, apiCountIds);

                break;
            case FIVE_COLLECTION:
//                if (Long.valueOf(startTime) > HALF_NEXT_STATISTIC) {
//                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = fiveAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
//                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = fiveAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
//                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInformation, apiCountIds);
//                } else if (Long.valueOf(endTime) > HALF_NEXT_STATISTIC && Long.valueOf(startTime) < HALF_NEXT_STATISTIC) {
//
//                } else {
//                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = fiveCollectionStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
//                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = fiveCollectionStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
//                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInformation, apiCountIds);
//                }

                List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesFive = fiveAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListFive = fiveAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesBeforeFive = fiveCollectionStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListBeforeFive = fiveCollectionStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
//                if (CollectionUtils.isNotEmpty(statisticsTestPlanApiCaseExecutesFive)){
                    statisticsTestPlanApiCaseExecutesFive.addAll(statisticsTestPlanApiCaseExecutesBeforeFive);
//        }
//                if (CollectionUtils.isNotEmpty(statisticsTestPlanExecuteListFive)){
                    statisticsTestPlanExecuteListFive.addAll(statisticsTestPlanExecuteListBeforeFive);
//                }

                statisticsTestPlanExecuteListFive.addAll(statisticsTestPlanExecuteListBeforeFive);
                apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutesFive, apiCaseCountIds, statisticsTestPlanExecuteListFive, statisticsProjectInformation, apiCountIds);

                break;
            case NETPD_COLLECTION:
//                if (Long.valueOf(startTime) > HALF_NEXT_STATISTIC) {
//                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = netpdAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
//                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = netpdAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
//                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInformation, apiCountIds);
//                } else if (Long.valueOf(endTime) > HALF_NEXT_STATISTIC && Long.valueOf(startTime) < HALF_NEXT_STATISTIC) {
//
//
//                } else {
//                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = netpdCollectionStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
//                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = netpdCollectionStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
//                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInformation, apiCountIds);
//                }

                List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesNet = netpdAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListNet = netpdAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesBeforeNet = netpdCollectionStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListBeforeNet = netpdCollectionStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());

//                if (CollectionUtils.isNotEmpty(statisticsTestPlanApiCaseExecutesNet)){
                    statisticsTestPlanApiCaseExecutesNet.addAll(statisticsTestPlanApiCaseExecutesBeforeNet);
//                }
//                if (CollectionUtils.isNotEmpty(statisticsTestPlanExecuteListNet)){
                    statisticsTestPlanExecuteListNet.addAll(statisticsTestPlanExecuteListBeforeNet);
//                }

                apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutesNet, apiCaseCountIds, statisticsTestPlanExecuteListNet, statisticsProjectInformation, apiCountIds);
                break;
            case NETRD_WCOLLECTION:
//                if (Long.valueOf(startTime) > HALF_NEXT_STATISTIC) {
//                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = netrdwAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
//                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = netrdWcollectionAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
//                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInformation, apiCountIds);
//
//                } else if (Long.valueOf(endTime) > HALF_NEXT_STATISTIC && Long.valueOf(startTime) < HALF_NEXT_STATISTIC) {
//
//
//                } else {
//                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = netrdWcollectionStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
//                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = netrdWcollectionStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
//                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInformation, apiCountIds);
//                }

                List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesNetWork = netpdwAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListNetWork = netrdWcollectionAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesBeforeNetWork = netrdWcollectionStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListBeforeNetwork = netrdWcollectionStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());

//                if (CollectionUtils.isNotEmpty(statisticsTestPlanApiCaseExecutesNetWork)){
                    statisticsTestPlanApiCaseExecutesNetWork.addAll(statisticsTestPlanApiCaseExecutesBeforeNetWork);
//        }
//                if (CollectionUtils.isNotEmpty(statisticsTestPlanExecuteListNetWork)){
                    statisticsTestPlanExecuteListNetWork.addAll(statisticsTestPlanExecuteListBeforeNetwork);
//                }
                apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutesNetWork, apiCaseCountIds, statisticsTestPlanExecuteListNetWork, statisticsProjectInformation, apiCountIds);

                break;
            case SHRDC_COLLECTION:
//                if (Long.valueOf(startTime) > HALF_NEXT_STATISTIC) {
//                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = shrdcAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
//                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = shrdcAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
//
//                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInformation, apiCountIds);
//                } else if (Long.valueOf(endTime) > HALF_NEXT_STATISTIC && Long.valueOf(startTime) < HALF_NEXT_STATISTIC) {
//
//
//                } else {
//                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = shrdcCollectionStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
//                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = shrdcCollectionStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
//                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInformation, apiCountIds);
//                }

                List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesSH = shrdcAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListSH = shrdcAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesBeforeSH = shrdcCollectionStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListBeforeSH = shrdcCollectionStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());

//                if (CollectionUtils.isNotEmpty(statisticsTestPlanApiCaseExecutesSH)){
                    statisticsTestPlanApiCaseExecutesSH.addAll(statisticsTestPlanApiCaseExecutesBeforeSH);
//                }
//                if (CollectionUtils.isNotEmpty(statisticsTestPlanExecuteListSH)){
                    statisticsTestPlanExecuteListSH.addAll(statisticsTestPlanExecuteListBeforeSH);
//                }

                apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutesSH, apiCaseCountIds, statisticsTestPlanExecuteListSH, statisticsProjectInformation, apiCountIds);

                break;
            case WLCP_COLLECTION_TOB:
//                if (Long.valueOf(startTime) > HALF_NEXT_STATISTIC) {
//                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = wlcptobAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
//                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = wlcptobAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
//                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInformation, apiCountIds);
//                } else if (Long.valueOf(endTime) > HALF_NEXT_STATISTIC && Long.valueOf(startTime) < HALF_NEXT_STATISTIC) {
//
//
//                } else {
//                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = wlcptobStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
//                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = wlcptobStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
//                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInformation, apiCountIds);
//
//                }

                List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesWLCP = wlcptobAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListWLCP = wlcptobAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesBeforeWLCP = wlcptobStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListBeforeWLCP = wlcptobStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());

//                if (CollectionUtils.isNotEmpty(statisticsTestPlanApiCaseExecutesWLCP)){
                    statisticsTestPlanApiCaseExecutesWLCP.addAll(statisticsTestPlanApiCaseExecutesBeforeWLCP);
//                }
//                if (CollectionUtils.isNotEmpty(statisticsTestPlanExecuteListWLCP)){
                    statisticsTestPlanExecuteListWLCP.addAll(statisticsTestPlanExecuteListBeforeWLCP);
//                }

                apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutesWLCP, apiCaseCountIds, statisticsTestPlanExecuteListWLCP, statisticsProjectInformation, apiCountIds);

                break;
            case WLCP_COLLECTION_TOC:
//                if (Long.valueOf(startTime) > HALF_NEXT_STATISTIC) {
//                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = wlcptocAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
//                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = wlcptocAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
//                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInformation, apiCountIds);
//                } else if (Long.valueOf(endTime) > HALF_NEXT_STATISTIC && Long.valueOf(startTime) < HALF_NEXT_STATISTIC) {
//
//
//                } else {
//                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = wlcptocStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
//                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = wlcptocStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
//                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInformation, apiCountIds);
//                }

                List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesToC = wlcptocAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListToC = wlcptocAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesBeforeToC = wlcptocStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListBeforeToC = wlcptocStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());

//                if (CollectionUtils.isNotEmpty(statisticsTestPlanApiCaseExecutesToC)){
                    statisticsTestPlanApiCaseExecutesToC.addAll(statisticsTestPlanApiCaseExecutesBeforeToC);
//                }
//                if (CollectionUtils.isNotEmpty(statisticsTestPlanExecuteListToC)){
                    statisticsTestPlanExecuteListToC.addAll(statisticsTestPlanExecuteListBeforeToC);
//                }
                apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutesToC, apiCaseCountIds, statisticsTestPlanExecuteListToC, statisticsProjectInformation, apiCountIds);

                break;
            default:
                break;
        }

        return apiOldDynamicAgilePlanDto;
    }

    private ApiOldDynamicAgilePlanDto buildData(List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes, List<ApiCaseCountId> apiCaseCountIds, List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList, List<StatisticsProjectInfo> statisticsProjectInfos, List<ApiCountId> apiCountIds) {
        ApiOldDynamicAgilePlanDto apiOldDynamicAgilePlanDto = new ApiOldDynamicAgilePlanDto();
        if (CollectionUtils.isNotEmpty(statisticsTestPlanApiCaseExecutes)) {
            apiOldDynamicAgilePlanDto.setApiCaseNum(String.valueOf(statisticsTestPlanApiCaseExecutes.size()));
        }
        if (CollectionUtils.isNotEmpty(apiCaseCountIds)) {
            List<ApiCaseCountId> removeNullApiCaseId = apiCaseCountIds.stream().filter(item -> item.getApiCaseId() != null).collect(toList());
            List<ApiCaseCountId> apiCaseCountIdsDisinct = removeNullApiCaseId
                    .stream()
                    .collect(Collectors.collectingAndThen(Collectors.toCollection(() ->
                            new TreeSet<>(Comparator.comparing(ApiCaseCountId::getApiCaseId))), ArrayList::new));
            apiOldDynamicAgilePlanDto.setApiAllCaseNum(String.valueOf(apiCaseCountIdsDisinct.size()));
        }
        if (CollectionUtils.isNotEmpty(statisticsTestPlanExecuteList)) {
            apiOldDynamicAgilePlanDto.setApiNum(String.valueOf(statisticsTestPlanExecuteList.size()));
        }
        if (CollectionUtils.isNotEmpty(apiCountIds)) {
            List<ApiCountId> removeNullApiId = apiCountIds.stream().filter(item -> item.getApiId() != null).collect(toList());
            List<ApiCountId> apiCountIdListDisinct = removeNullApiId
                    .stream()
                    .collect(Collectors.collectingAndThen(Collectors.toCollection(() ->
                            new TreeSet<>(Comparator.comparing(ApiCountId::getApiId))), ArrayList::new));
            apiOldDynamicAgilePlanDto.setApiAllNum(String.valueOf(apiCountIdListDisinct.size()));
        }
        if (CollectionUtils.isNotEmpty(statisticsProjectInfos)) {
            List<StatisticsProjectInfo> removeNullScenario = statisticsProjectInfos.stream().
                    filter(item -> item.getScenarioNum() != null).collect(toList());
            List<StatisticsProjectInfo> removeNullTestPlan = removeNullScenario.stream().
                    filter(item -> item.getTestPlanNum() != null).collect(toList());
            apiOldDynamicAgilePlanDto.setScenarioNum(String.valueOf(removeNullTestPlan.stream().mapToLong(StatisticsProjectInfo::getScenarioNum).sum()));
            apiOldDynamicAgilePlanDto.setTestPlanNum(String.valueOf(removeNullTestPlan.stream().mapToLong(StatisticsProjectInfo::getTestPlanNum).sum()));
        }
        return apiOldDynamicAgilePlanDto;
    }

}
