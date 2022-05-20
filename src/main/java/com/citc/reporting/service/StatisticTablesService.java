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

    private final Long HALF_NEXT_STATISTIC = 1656604800000L;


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



    private ApiOldDynamicAgilePlanDto switchCollectionName(String tfsId, String startTime, String endTime, List<String> projectIds) {
        ApiOldDynamicAgilePlanDto apiOldDynamicAgilePlanDto = null;
        List<ApiCaseCountId> apiCaseCountIds = apiCaseCountIdMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
        List<StatisticsProjectInfo> statisticsProjectInfos = statisticsProjectInfoMapper.listByProjectds(projectIds);
        log.info("查询的值" + statisticsProjectInfos.toString());
        List<ApiCountId> apiCountIds = apiCountIdMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
        switch (Objects.requireNonNull(ReportingEnum.getById(String.valueOf(tfsId)))) {
            case NET_COLLECTION:
                if (Long.valueOf(startTime) > HALF_NEXT_STATISTIC) {
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = netAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = netAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
                    log.info("查询的值" + statisticsProjectInfos.toString());
                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInfos, apiCountIds);
                } else if (Long.valueOf(endTime) > HALF_NEXT_STATISTIC && Long.valueOf(startTime) < HALF_NEXT_STATISTIC) {
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = netAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = netAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesBefore = netCollectionStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListBefore = netCollectionStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                    statisticsTestPlanApiCaseExecutes.addAll(statisticsTestPlanApiCaseExecutesBefore);
                    statisticsTestPlanExecuteList.addAll(statisticsTestPlanExecuteListBefore);
                    List<StatisticsTestPlanExecute> removeListApi = statisticsTestPlanExecuteList.stream().filter(item -> item.getApiId() != null).collect(toList());
                    List<StatisticsTestPlanApiCaseExecute> removeList = statisticsTestPlanApiCaseExecutes.stream().filter(item -> item.getApiCaseId() != null).collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListDistinct = removeListApi
                            .stream()
                            .collect(Collectors.collectingAndThen(Collectors.toCollection(() ->
                                    new TreeSet<>(Comparator.comparing(StatisticsTestPlanExecute::getApiId))), ArrayList::new));
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesDistinct = removeList
                            .stream()
                            .collect(Collectors.collectingAndThen(Collectors.toCollection(() ->
                                    new TreeSet<>(Comparator.comparing(StatisticsTestPlanApiCaseExecute::getApiCaseId))), ArrayList::new));

                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutesDistinct, apiCaseCountIds, statisticsTestPlanExecuteListDistinct, statisticsProjectInfos, apiCountIds);
                } else {
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = netCollectionStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = netCollectionStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInfos, apiCountIds);
                }
                break;
            case FIVE_COLLECTION:
                if (Long.valueOf(startTime) > HALF_NEXT_STATISTIC) {
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = fiveAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = fiveAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
                    log.info("查询的值" + statisticsProjectInfos.toString());
                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInfos, apiCountIds);
                } else if (Long.valueOf(endTime) > HALF_NEXT_STATISTIC && Long.valueOf(startTime) < HALF_NEXT_STATISTIC) {
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = fiveAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = fiveAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesBefore = fiveCollectionStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListBefore = fiveCollectionStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                    statisticsTestPlanApiCaseExecutes.addAll(statisticsTestPlanApiCaseExecutesBefore);
                    statisticsTestPlanExecuteList.addAll(statisticsTestPlanExecuteListBefore);
                    List<StatisticsTestPlanExecute> removeListApi = statisticsTestPlanExecuteList.stream().filter(item -> item.getApiId() != null).collect(toList());
                    List<StatisticsTestPlanApiCaseExecute> removeList = statisticsTestPlanApiCaseExecutes.stream().filter(item -> item.getApiCaseId() != null).collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListDistinct = removeListApi
                            .stream()
                            .collect(Collectors.collectingAndThen(Collectors.toCollection(() ->
                                    new TreeSet<>(Comparator.comparing(StatisticsTestPlanExecute::getApiId))), ArrayList::new));
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesDistinct = removeList
                            .stream()
                            .collect(Collectors.collectingAndThen(Collectors.toCollection(() ->
                                    new TreeSet<>(Comparator.comparing(StatisticsTestPlanApiCaseExecute::getApiCaseId))), ArrayList::new));

                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutesDistinct, apiCaseCountIds, statisticsTestPlanExecuteListDistinct, statisticsProjectInfos, apiCountIds);
                } else {
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = fiveCollectionStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = fiveCollectionStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInfos, apiCountIds);
                }
                break;
            case NETPD_COLLECTION:
                if (Long.valueOf(startTime) > HALF_NEXT_STATISTIC) {
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = netpdAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = netpdAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
                    log.info("查询的值" + statisticsProjectInfos.toString());
                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInfos, apiCountIds);
                } else if (Long.valueOf(endTime) > HALF_NEXT_STATISTIC && Long.valueOf(startTime) < HALF_NEXT_STATISTIC) {
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = netpdAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = netpdAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesBefore = netpdCollectionStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListBefore = netpdCollectionStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                    statisticsTestPlanApiCaseExecutes.addAll(statisticsTestPlanApiCaseExecutesBefore);
                    statisticsTestPlanExecuteList.addAll(statisticsTestPlanExecuteListBefore);
                    List<StatisticsTestPlanExecute> removeListApi = statisticsTestPlanExecuteList.stream().filter(item -> item.getApiId() != null).collect(toList());
                    List<StatisticsTestPlanApiCaseExecute> removeList = statisticsTestPlanApiCaseExecutes.stream().filter(item -> item.getApiCaseId() != null).collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListDistinct = removeListApi
                            .stream()
                            .collect(Collectors.collectingAndThen(Collectors.toCollection(() ->
                                    new TreeSet<>(Comparator.comparing(StatisticsTestPlanExecute::getApiId))), ArrayList::new));
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesDistinct = removeList
                            .stream()
                            .collect(Collectors.collectingAndThen(Collectors.toCollection(() ->
                                    new TreeSet<>(Comparator.comparing(StatisticsTestPlanApiCaseExecute::getApiCaseId))), ArrayList::new));

                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutesDistinct, apiCaseCountIds, statisticsTestPlanExecuteListDistinct, statisticsProjectInfos, apiCountIds);

                } else {
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = netpdCollectionStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = netpdCollectionStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInfos, apiCountIds);
                }
                break;
            case NETRD_WCOLLECTION:
                if (Long.valueOf(startTime) > HALF_NEXT_STATISTIC) {
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = netrdwAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = netrdWcollectionAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
                    log.info("查询的值" + statisticsProjectInfos.toString());
                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInfos, apiCountIds);

                } else if (Long.valueOf(endTime) > HALF_NEXT_STATISTIC && Long.valueOf(startTime) < HALF_NEXT_STATISTIC) {
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = netpdwAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = netrdWcollectionAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesBefore = netrdWcollectionStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListBefore = netrdWcollectionStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                    statisticsTestPlanApiCaseExecutes.addAll(statisticsTestPlanApiCaseExecutesBefore);
                    statisticsTestPlanExecuteList.addAll(statisticsTestPlanExecuteListBefore);
                    List<StatisticsTestPlanExecute> removeListApi = statisticsTestPlanExecuteList.stream().filter(item -> item.getApiId() != null).collect(toList());
                    List<StatisticsTestPlanApiCaseExecute> removeList = statisticsTestPlanApiCaseExecutes.stream().filter(item -> item.getApiCaseId() != null).collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListDistinct = removeListApi
                            .stream()
                            .collect(Collectors.collectingAndThen(Collectors.toCollection(() ->
                                    new TreeSet<>(Comparator.comparing(StatisticsTestPlanExecute::getApiId))), ArrayList::new));
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesDistinct = removeList
                            .stream()
                            .collect(Collectors.collectingAndThen(Collectors.toCollection(() ->
                                    new TreeSet<>(Comparator.comparing(StatisticsTestPlanApiCaseExecute::getApiCaseId))), ArrayList::new));

                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutesDistinct, apiCaseCountIds, statisticsTestPlanExecuteListDistinct, statisticsProjectInfos, apiCountIds);

                } else {
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = netpdWcollectionStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = netrdWcollectionStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInfos, apiCountIds);
                }
                break;
            case SHRDC_COLLECTION:
                if (Long.valueOf(startTime) > HALF_NEXT_STATISTIC) {
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = shrdcAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = shrdcAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
                    log.info("查询的值" + statisticsProjectInfos.toString());
                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInfos, apiCountIds);
                } else if (Long.valueOf(endTime) > HALF_NEXT_STATISTIC && Long.valueOf(startTime) < HALF_NEXT_STATISTIC) {
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = shrdcAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = shrdcAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesBefore = shrdcCollectionStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListBefore = shrdcCollectionStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                    statisticsTestPlanApiCaseExecutes.addAll(statisticsTestPlanApiCaseExecutesBefore);
                    statisticsTestPlanExecuteList.addAll(statisticsTestPlanExecuteListBefore);
                    List<StatisticsTestPlanExecute> removeListApi = statisticsTestPlanExecuteList.stream().filter(item -> item.getApiId() != null).collect(toList());
                    List<StatisticsTestPlanApiCaseExecute> removeList = statisticsTestPlanApiCaseExecutes.stream().filter(item -> item.getApiCaseId() != null).collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListDistinct = removeListApi
                            .stream()
                            .collect(Collectors.collectingAndThen(Collectors.toCollection(() ->
                                    new TreeSet<>(Comparator.comparing(StatisticsTestPlanExecute::getApiId))), ArrayList::new));
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesDistinct = removeList
                            .stream()
                            .collect(Collectors.collectingAndThen(Collectors.toCollection(() ->
                                    new TreeSet<>(Comparator.comparing(StatisticsTestPlanApiCaseExecute::getApiCaseId))), ArrayList::new));
                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutesDistinct, apiCaseCountIds, statisticsTestPlanExecuteListDistinct, statisticsProjectInfos, apiCountIds);

                } else {
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = shrdcCollectionStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = shrdcCollectionStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
                    log.info("查询的值" + statisticsProjectInfos.toString());
                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInfos, apiCountIds);
                }
                break;
            case WLCP_COLLECTION_TOB:
                if (Long.valueOf(startTime) > HALF_NEXT_STATISTIC) {
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = wlcptobAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = wlcptobAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
                    log.info("查询的值" + statisticsProjectInfos.toString());
                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInfos, apiCountIds);
                } else if (Long.valueOf(endTime) > HALF_NEXT_STATISTIC && Long.valueOf(startTime) < HALF_NEXT_STATISTIC) {
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = wlcptobAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = wlcptobAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesBefore = wlcptobStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListBefore = wlcptobStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                    statisticsTestPlanApiCaseExecutes.addAll(statisticsTestPlanApiCaseExecutesBefore);
                    statisticsTestPlanExecuteList.addAll(statisticsTestPlanExecuteListBefore);
                    List<StatisticsTestPlanExecute> removeListApi = statisticsTestPlanExecuteList.stream().filter(item -> item.getApiId() != null).collect(toList());
                    List<StatisticsTestPlanApiCaseExecute> removeList = statisticsTestPlanApiCaseExecutes.stream().filter(item -> item.getApiCaseId() != null).collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListDistinct = removeListApi
                            .stream()
                            .collect(Collectors.collectingAndThen(Collectors.toCollection(() ->
                                    new TreeSet<>(Comparator.comparing(StatisticsTestPlanExecute::getApiId))), ArrayList::new));
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesDistinct = removeList
                            .stream()
                            .collect(Collectors.collectingAndThen(Collectors.toCollection(() ->
                                    new TreeSet<>(Comparator.comparing(StatisticsTestPlanApiCaseExecute::getApiCaseId))), ArrayList::new));
                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutesDistinct, apiCaseCountIds, statisticsTestPlanExecuteListDistinct, statisticsProjectInfos, apiCountIds);

                } else {
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = wlcptobStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = wlcptobStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
                    log.info("查询的值" + statisticsProjectInfos.toString());
                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInfos, apiCountIds);

                }
                break;
            case WLCP_COLLECTION_TOC:
                if (Long.valueOf(startTime) > HALF_NEXT_STATISTIC) {
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = wlcptocAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = wlcptocAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
                    log.info("查询的值" + statisticsProjectInfos.toString());
                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInfos, apiCountIds);
                } else if (Long.valueOf(endTime) > HALF_NEXT_STATISTIC && Long.valueOf(startTime) < HALF_NEXT_STATISTIC) {
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = wlcptocAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = wlcptocAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesBefore = wlcptocStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListBefore = wlcptocStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                    statisticsTestPlanApiCaseExecutes.addAll(statisticsTestPlanApiCaseExecutesBefore);
                    statisticsTestPlanExecuteList.addAll(statisticsTestPlanExecuteListBefore);
                    List<StatisticsTestPlanExecute> removeListApi = statisticsTestPlanExecuteList.stream().filter(item -> item.getApiId() != null).collect(toList());
                    List<StatisticsTestPlanApiCaseExecute> removeList = statisticsTestPlanApiCaseExecutes.stream().filter(item -> item.getApiCaseId() != null).collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListDistinct = removeListApi
                            .stream()
                            .collect(Collectors.collectingAndThen(Collectors.toCollection(() ->
                                    new TreeSet<>(Comparator.comparing(StatisticsTestPlanExecute::getApiId))), ArrayList::new));
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesDistinct = removeList
                            .stream()
                            .collect(Collectors.collectingAndThen(Collectors.toCollection(() ->
                                    new TreeSet<>(Comparator.comparing(StatisticsTestPlanApiCaseExecute::getApiCaseId))), ArrayList::new));
                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutesDistinct, apiCaseCountIds, statisticsTestPlanExecuteListDistinct, statisticsProjectInfos, apiCountIds);

                } else {
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = wlcptocStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = wlcptocStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime));
                    log.info("查询的值" + statisticsProjectInfos.toString());
                    apiOldDynamicAgilePlanDto = buildData(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInfos, apiCountIds);
                }
                break;
            default:
                break;
        }

        return apiOldDynamicAgilePlanDto;
    }


//    public ApiOldDynamicAgilePlanDto buidMapper(String beforeMapper,String afterMapper,String startTime, String endTime,List<String> projectIds){
//
//    }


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
