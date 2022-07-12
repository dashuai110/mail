package com.citc.reporting.service;

import com.citc.reporting.dao.entity.*;
import com.citc.reporting.dao.example.TestPlanReportExample;
import com.citc.reporting.dao.mapper.primary.OrganizationMapper;
import com.citc.reporting.dao.mapper.secondary.*;
import com.citc.reporting.dao.mapper.secondary.ext.*;
import com.citc.reporting.dto.ApiOldDynamicAgilePlanDto;
import com.citc.reporting.reportingenum.ReportingEnum;
import com.citc.reporting.util.PageUtils;
import com.citc.reporting.util.Pager;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.mysql.cj.util.LogUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;

/**
 * 统计类
 *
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
    private NetAfterStatisticsTestPlanApiCaseExecuteMapperExt netAfterStatisticsTestPlanApiCaseExecuteMapper;

    //每页查询条数
    private static final int PAGE_SIZE = 30000;
    @Resource
    private NetCollectionStatisticsTestPlanApiCaseExecuteMapperExt netCollectionStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private NetAfterStatisticsTestPlanExecuteMapperExt netAfterStatisticsTestPlanExecuteMapper;

    @Resource
    private NetCollectionStatisticsTestPlanExecuteMapperExt netCollectionStatisticsTestPlanExecuteMapper;


    @Resource
    private WlcptocAfterStatisticsTestPlanApiCaseExecuteMapperExt wlcptocAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private WlcptocAfterStatisticsTestPlanExecuteMapperExt wlcptocAfterStatisticsTestPlanExecuteMapper;

    @Resource
    private WlcptocStatisticsTestPlanApiCaseExecuteMapperExt wlcptocStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private WlcptocStatisticsTestPlanExecuteMapperExt wlcptocStatisticsTestPlanExecuteMapper;


    @Resource
    private ShrdcAfterStatisticsTestPlanApiCaseExecuteMapperExt shrdcAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private ShrdcAfterStatisticsTestPlanExecuteMapperExt shrdcAfterStatisticsTestPlanExecuteMapper;

    @Resource
    private ShrdcCollectionStatisticsTestPlanApiCaseExecuteMapperExt shrdcCollectionStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private ShrdcCollectionStatisticsTestPlanExecuteMapperExt shrdcCollectionStatisticsTestPlanExecuteMapper;

    @Resource
    private NetpdwAfterStatisticsTestPlanApiCaseExecuteMapperExt netpdwAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private NetpdWcollectionStatisticsTestPlanApiCaseExecuteMapperExt netpdWcollectionStatisticsTestPlanApiCaseExecuteMapper;


    @Resource
    private NetrdCollectionStatisticsTestPlanExecuteMapperExt netrdCollectionStatisticsTestPlanExecuteMapper;

    @Resource
    private NetrdCollectionStatisticsTestPlanApiCaseExecuteMapperExt netrdCollectionStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private NetrdAfterStatisticsTestPlanExecuteMapperExt netrdAfterStatisticsTestPlanExecuteMapper;

    @Resource
    private NetrdAfterStatisticsTestPlanApiCaseExecuteMapperExt netrdAfterStatisticsTestPlanApiCaseExecuteMapper;


    @Resource
    private WlcptobAfterStatisticsTestPlanApiCaseExecuteMapperExt wlcptobAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private WlcptobAfterStatisticsTestPlanExecuteMapperExt wlcptobAfterStatisticsTestPlanExecuteMapper;

    @Resource
    private WlcptobStatisticsTestPlanApiCaseExecuteMapperExt wlcptobStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private WlcptobStatisticsTestPlanExecuteMapperExt wlcptobStatisticsTestPlanExecuteMapper;

    @Resource
    private NetpdAfterStatisticsTestPlanApiCaseExecuteMapperExt netpdAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private NetpdAfterStatisticsTestPlanExecuteMapperExt netpdAfterStatisticsTestPlanExecuteMapper;

    @Resource
    private NetpdCollectionStatisticsTestPlanApiCaseExecuteMapperExt netpdCollectionStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private NetpdCollectionStatisticsTestPlanExecuteMapperExt netpdCollectionStatisticsTestPlanExecuteMapper;

    @Resource
    private FiveAfterStatisticsTestPlanApiCaseExecuteMapperExt fiveAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private FiveAfterStatisticsTestPlanExecuteMapperExt fiveAfterStatisticsTestPlanExecuteMapper;

    @Resource
    private FiveCollectionStatisticsTestPlanApiCaseExecuteMapperExt fiveCollectionStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private FiveCollectionStatisticsTestPlanExecuteMapperExt fiveCollectionStatisticsTestPlanExecuteMapper;

    @Resource
    private OrganizationMapper organizationMapper;

    private final Long HALF_NEXT_STATISTIC = 1656604799999L;

    @Value("${reporting.type.switch}")
    private   int type;

    public ApiOldDynamicAgilePlanDto selectTables(String startTime, String endTime, List<String> projectIds, String organizationId) {
        if (CollectionUtils.isEmpty(projectIds)||StringUtils.isEmpty(organizationId)) {
            return null;
        }
        Organization organization = organizationMapper.selectByPrimaryKey(organizationId);
        if (StringUtils.isEmpty(organization.getTfsId() + "")) {
            return null;
        }
        if (type==0){
            return  switchCollectionNameOld( startTime, endTime, projectIds);
        }
        return switchCollectionName(String.valueOf(organization.getTfsId()), startTime, endTime, projectIds);
    }


    public void transferAfterTables(String organizationId, Long startTime, Long endTime) {
        Organization organization = organizationMapper.selectByPrimaryKey(organizationId);
        if (StringUtils.isNotEmpty(organization.getTfsId() + "")) {
            StatisticsTestPlanExecuteExample statisticsProjectInfoExample = new StatisticsTestPlanExecuteExample();
            statisticsProjectInfoExample.createCriteria().andOrganizationIdEqualTo(organizationId).andExecTimeBetween(startTime, endTime);
            long reportCountTestPlan = statisticsTestPlanExecuteMapper.countByExample(statisticsProjectInfoExample);
            if (reportCountTestPlan<=0){
                return;
            }

            int pageNum = 1;
            //得出分页查询次数
            int findNum = ((int) reportCountTestPlan) / PAGE_SIZE + 1;

            for (int i = 0; i < findNum; i++) {
                PageInfo<StatisticsTestPlanExecute> pageInfo = PageHelper.startPage(pageNum, PAGE_SIZE).doSelectPageInfo(
                        () -> statisticsTestPlanExecuteMapper.selectByExample(statisticsProjectInfoExample));
                pageNum++;
                List<StatisticsTestPlanExecute> testPlanReportList = pageInfo.getList();
                Long execTime = System.currentTimeMillis();

                switchCollectionAfterName(String.valueOf(organization.getTfsId()), execTime, testPlanReportList, null);
            }
        }


    }




    public void transferAfterApiCaseTables(String organizationId, Long startTime, Long endTime) {
        Organization organization = organizationMapper.selectByPrimaryKey(organizationId);
        if (StringUtils.isNotEmpty(organization.getTfsId() + "")) {
            StatisticsTestPlanApiCaseExecuteExample statisticsTestPlanApiCaseExecuteExample = new StatisticsTestPlanApiCaseExecuteExample();
            statisticsTestPlanApiCaseExecuteExample.createCriteria().andOrganizationIdEqualTo(organizationId).andExecTimeBetween(startTime, endTime);
            long reportCount = statisticsTestPlanApiCaseExecuteMapper.countByExample(statisticsTestPlanApiCaseExecuteExample);
            if (reportCount <= 0) {
                return;
            }
            int pageNum = 1;
            //得出分页查询次数
            int findNum = ((int) reportCount) / PAGE_SIZE + 1;

            for (int i = 0; i < findNum; i++) {
                PageInfo<StatisticsTestPlanApiCaseExecute> pageInfo = PageHelper.startPage(pageNum, PAGE_SIZE).doSelectPageInfo(
                        () -> statisticsTestPlanApiCaseExecuteMapper.selectByExample(statisticsTestPlanApiCaseExecuteExample));
                pageNum++;
                List<StatisticsTestPlanApiCaseExecute> testPlanReportList = pageInfo.getList();
                Long execTime = System.currentTimeMillis();

                switchCollectionAfterName(String.valueOf(organization.getTfsId()), execTime, null, testPlanReportList);
            }

        }


    }




    public void switchCollectionAfterName(String tfsId, Long execTime, List<StatisticsTestPlanExecute> testPlanExecuteList, List<StatisticsTestPlanApiCaseExecute> testPlanApiCaseExecuteList) {
        List<StatisticsTestPlanExecute> testPlanExecuteListRemove=new ArrayList<>();
        List<StatisticsTestPlanApiCaseExecute> testPlanApiCaseExecutes=new ArrayList<>();
        switch (Objects.requireNonNull(ReportingEnum.getById(String.valueOf(tfsId)))) {
            case NET_COLLECTION:
                if (CollectionUtils.isNotEmpty(testPlanExecuteList)) {
                        for (StatisticsTestPlanExecute statisticsTestPlanExecute : testPlanExecuteList) {
                            NetCollectionStatisticsTestPlanExecute  netCollectionStatisticsTestPlanExecute = netCollectionStatisticsTestPlanExecuteMapper.selectByPrimaryKey(statisticsTestPlanExecute.getId());
                            if (netCollectionStatisticsTestPlanExecute==null){
                                testPlanExecuteListRemove.add(statisticsTestPlanExecute);
                            }
                        }
                    }
                    if (CollectionUtils.isNotEmpty(testPlanExecuteListRemove)){
                        netCollectionStatisticsTestPlanExecuteMapper.bathInsertStatisticsTestPlanExecute(testPlanExecuteListRemove);
                    }

                    if (CollectionUtils.isNotEmpty(testPlanApiCaseExecuteList)) {
                        for (StatisticsTestPlanApiCaseExecute statisticsTestPlanApiCaseExecute : testPlanApiCaseExecuteList) {
                            NetCollectionStatisticsTestPlanApiCaseExecute  netCollectionStatisticsTestPlanApiCaseExecute = netCollectionStatisticsTestPlanApiCaseExecuteMapper.selectByPrimaryKey(statisticsTestPlanApiCaseExecute.getId());
                            if (netCollectionStatisticsTestPlanApiCaseExecute==null){
                                testPlanApiCaseExecutes.add(statisticsTestPlanApiCaseExecute);
                            }

                        }
                    }

                if (CollectionUtils.isNotEmpty(testPlanApiCaseExecutes)){
                    netCollectionStatisticsTestPlanApiCaseExecuteMapper.batchInsertApiCaseExecute(testPlanApiCaseExecutes);
                }
                break;
            case FIVE_COLLECTION:
                if (CollectionUtils.isNotEmpty(testPlanExecuteList)) {
                    for (StatisticsTestPlanExecute statisticsTestPlanExecute : testPlanExecuteList) {
                        FiveCollectionStatisticsTestPlanExecute  netCollectionStatisticsTestPlanExecute = fiveCollectionStatisticsTestPlanExecuteMapper.selectByPrimaryKey(statisticsTestPlanExecute.getId());
                        if (netCollectionStatisticsTestPlanExecute==null){
                            testPlanExecuteListRemove.add(statisticsTestPlanExecute);
                        }
                    }
                }
                if (CollectionUtils.isNotEmpty(testPlanExecuteListRemove)){
                    fiveCollectionStatisticsTestPlanExecuteMapper.bathInsertStatisticsTestPlanExecute(testPlanExecuteListRemove);
                }
                if (CollectionUtils.isNotEmpty(testPlanApiCaseExecuteList)) {
                    for (StatisticsTestPlanApiCaseExecute statisticsTestPlanApiCaseExecute : testPlanApiCaseExecuteList) {
                        FiveCollectionStatisticsTestPlanApiCaseExecute  netCollectionStatisticsTestPlanApiCaseExecute = fiveCollectionStatisticsTestPlanApiCaseExecuteMapper.selectByPrimaryKey(statisticsTestPlanApiCaseExecute.getId());
                        if (netCollectionStatisticsTestPlanApiCaseExecute==null){
                            testPlanApiCaseExecutes.add(statisticsTestPlanApiCaseExecute);
                        }

                    }
                }
                if (CollectionUtils.isNotEmpty(testPlanApiCaseExecutes)){
                    fiveCollectionStatisticsTestPlanApiCaseExecuteMapper.batchInsertApiCaseExecute(testPlanApiCaseExecutes);
                }
                break;
            case NETPD_COLLECTION:
                if (CollectionUtils.isNotEmpty(testPlanExecuteList)) {
                    for (StatisticsTestPlanExecute statisticsTestPlanExecute : testPlanExecuteList) {
                        NetpdCollectionStatisticsTestPlanExecute  netCollectionStatisticsTestPlanExecute = netpdCollectionStatisticsTestPlanExecuteMapper.selectByPrimaryKey(statisticsTestPlanExecute.getId());
                        if (netCollectionStatisticsTestPlanExecute==null){
                            testPlanExecuteListRemove.add(statisticsTestPlanExecute);
                        }
                    }
                }
                if (CollectionUtils.isNotEmpty(testPlanExecuteListRemove)){
                    netpdCollectionStatisticsTestPlanExecuteMapper.bathInsertStatisticsTestPlanExecute(testPlanExecuteListRemove);
                }

                if (CollectionUtils.isNotEmpty(testPlanApiCaseExecuteList)) {
                    for (StatisticsTestPlanApiCaseExecute statisticsTestPlanApiCaseExecute : testPlanApiCaseExecuteList) {
                        NetpdCollectionStatisticsTestPlanApiCaseExecute  netCollectionStatisticsTestPlanApiCaseExecute = netpdCollectionStatisticsTestPlanApiCaseExecuteMapper.selectByPrimaryKey(statisticsTestPlanApiCaseExecute.getId());
                        if (netCollectionStatisticsTestPlanApiCaseExecute==null){
                            testPlanApiCaseExecutes.add(statisticsTestPlanApiCaseExecute);
                        }

                    }
                }

                if (CollectionUtils.isNotEmpty(testPlanApiCaseExecutes)){
                    netpdCollectionStatisticsTestPlanApiCaseExecuteMapper.batchInsertApiCaseExecute(testPlanApiCaseExecutes);
                }

                break;
            case NETRD_WCOLLECTION:
                if (CollectionUtils.isNotEmpty(testPlanExecuteList)) {
                    for (StatisticsTestPlanExecute statisticsTestPlanExecute : testPlanExecuteList) {
                        NetrdCollectionStatisticsTestPlanExecute  netCollectionStatisticsTestPlanExecute = netrdCollectionStatisticsTestPlanExecuteMapper.selectByPrimaryKey(statisticsTestPlanExecute.getId());
                        if (netCollectionStatisticsTestPlanExecute==null){
                            testPlanExecuteListRemove.add(statisticsTestPlanExecute);
                        }
                    }
                }
                if (CollectionUtils.isNotEmpty(testPlanExecuteListRemove)){
                    netrdCollectionStatisticsTestPlanExecuteMapper.bathInsertStatisticsTestPlanExecute(testPlanExecuteListRemove);
                }

                if (CollectionUtils.isNotEmpty(testPlanApiCaseExecuteList)) {
                    for (StatisticsTestPlanApiCaseExecute statisticsTestPlanApiCaseExecute : testPlanApiCaseExecuteList) {
                        NetrdCollectionStatisticsTestPlanApiCaseExecute  netCollectionStatisticsTestPlanApiCaseExecute = netrdCollectionStatisticsTestPlanApiCaseExecuteMapper.selectByPrimaryKey(statisticsTestPlanApiCaseExecute.getId());
                        if (netCollectionStatisticsTestPlanApiCaseExecute==null){
                            testPlanApiCaseExecutes.add(statisticsTestPlanApiCaseExecute);
                        }

                    }
                }
                if (CollectionUtils.isNotEmpty(testPlanApiCaseExecutes)){
                    netrdCollectionStatisticsTestPlanApiCaseExecuteMapper.batchInsertApiCaseExecute(testPlanApiCaseExecutes);
                }

                break;
            case SHRDC_COLLECTION:
                if (CollectionUtils.isNotEmpty(testPlanExecuteList)) {
                    for (StatisticsTestPlanExecute statisticsTestPlanExecute : testPlanExecuteList) {
                        ShrdcCollectionStatisticsTestPlanExecute  netCollectionStatisticsTestPlanExecute = shrdcCollectionStatisticsTestPlanExecuteMapper.selectByPrimaryKey(statisticsTestPlanExecute.getId());
                        if (netCollectionStatisticsTestPlanExecute==null){
                            testPlanExecuteListRemove.add(statisticsTestPlanExecute);
                        }
                    }
                }
                if (CollectionUtils.isNotEmpty(testPlanExecuteListRemove)){
                    shrdcCollectionStatisticsTestPlanExecuteMapper.bathInsertStatisticsTestPlanExecute(testPlanExecuteListRemove);
                }

                if (CollectionUtils.isNotEmpty(testPlanApiCaseExecuteList)) {
                    for (StatisticsTestPlanApiCaseExecute statisticsTestPlanApiCaseExecute : testPlanApiCaseExecuteList) {
                        ShrdcCollectionStatisticsTestPlanApiCaseExecute  netCollectionStatisticsTestPlanApiCaseExecute = shrdcCollectionStatisticsTestPlanApiCaseExecuteMapper.selectByPrimaryKey(statisticsTestPlanApiCaseExecute.getId());
                        if (netCollectionStatisticsTestPlanApiCaseExecute==null){
                            testPlanApiCaseExecutes.add(statisticsTestPlanApiCaseExecute);
                        }

                    }
                }

                if (CollectionUtils.isNotEmpty(testPlanApiCaseExecutes)){
                    shrdcCollectionStatisticsTestPlanApiCaseExecuteMapper.batchInsertApiCaseExecute(testPlanApiCaseExecutes);
                }
                break;
            case WLCP_COLLECTION_TOB:
                if (CollectionUtils.isNotEmpty(testPlanExecuteList)) {
                    for (StatisticsTestPlanExecute statisticsTestPlanExecute : testPlanExecuteList) {
                        WlcptobStatisticsTestPlanExecute  netCollectionStatisticsTestPlanExecute = wlcptobStatisticsTestPlanExecuteMapper.selectByPrimaryKey(statisticsTestPlanExecute.getId());
                        if (netCollectionStatisticsTestPlanExecute==null){
                            testPlanExecuteListRemove.add(statisticsTestPlanExecute);
                        }
                    }
                }
                if (CollectionUtils.isNotEmpty(testPlanExecuteListRemove)){
                    wlcptobStatisticsTestPlanExecuteMapper.bathInsertStatisticsTestPlanExecute(testPlanExecuteListRemove);
                }

                if (CollectionUtils.isNotEmpty(testPlanApiCaseExecuteList)) {
                    for (StatisticsTestPlanApiCaseExecute statisticsTestPlanApiCaseExecute : testPlanApiCaseExecuteList) {
                        WlcptobStatisticsTestPlanApiCaseExecute  netCollectionStatisticsTestPlanApiCaseExecute = wlcptobStatisticsTestPlanApiCaseExecuteMapper.selectByPrimaryKey(statisticsTestPlanApiCaseExecute.getId());
                        if (netCollectionStatisticsTestPlanApiCaseExecute==null){
                            testPlanApiCaseExecutes.add(statisticsTestPlanApiCaseExecute);
                        }

                    }
                }
                if (CollectionUtils.isNotEmpty(testPlanApiCaseExecutes)){
                    wlcptobStatisticsTestPlanApiCaseExecuteMapper.batchInsertApiCaseExecute(testPlanApiCaseExecutes);
                }
                break;
            case WLCP_COLLECTION_TOC:



                if (CollectionUtils.isNotEmpty(testPlanExecuteList)) {
                    for (StatisticsTestPlanExecute statisticsTestPlanExecute : testPlanExecuteList) {
                        WlcptocStatisticsTestPlanExecute  netCollectionStatisticsTestPlanExecute = wlcptocStatisticsTestPlanExecuteMapper.selectByPrimaryKey(statisticsTestPlanExecute.getId());
                        if (netCollectionStatisticsTestPlanExecute==null){
                            testPlanExecuteListRemove.add(statisticsTestPlanExecute);
                        }
                    }
                }
                if (CollectionUtils.isNotEmpty(testPlanExecuteListRemove)){
                    wlcptocStatisticsTestPlanExecuteMapper.bathInsertStatisticsTestPlanExecute(testPlanExecuteListRemove);
                }

                if (CollectionUtils.isNotEmpty(testPlanApiCaseExecuteList)) {
                    for (StatisticsTestPlanApiCaseExecute statisticsTestPlanApiCaseExecute : testPlanApiCaseExecuteList) {
                        WlcptocStatisticsTestPlanApiCaseExecute  netCollectionStatisticsTestPlanApiCaseExecute = wlcptocStatisticsTestPlanApiCaseExecuteMapper.selectByPrimaryKey(statisticsTestPlanApiCaseExecute.getId());
                        if (netCollectionStatisticsTestPlanApiCaseExecute==null){
                            testPlanApiCaseExecutes.add(statisticsTestPlanApiCaseExecute);
                        }

                    }
                }
                if (CollectionUtils.isNotEmpty(testPlanApiCaseExecutes)){
                    wlcptocStatisticsTestPlanApiCaseExecuteMapper.batchInsertApiCaseExecute(testPlanApiCaseExecutes);
                }
                break;
            default:
                break;
        }
    }

//todo 分页查询
    public void transferTablesApiCase(String organizationId, Long startTime, Long endTime) {
        Organization organization = organizationMapper.selectByPrimaryKey(organizationId);
        if (StringUtils.isNotEmpty(organization.getTfsId() + "")) {
            StatisticsTestPlanApiCaseExecuteExample statisticsTestPlanApiCaseExecuteExample = new StatisticsTestPlanApiCaseExecuteExample();
            statisticsTestPlanApiCaseExecuteExample.createCriteria().andOrganizationIdEqualTo(organizationId).andExecTimeBetween(startTime, endTime);
            long reportCount = statisticsTestPlanApiCaseExecuteMapper.countByExample(statisticsTestPlanApiCaseExecuteExample);
            if (reportCount <= 0) {
              return;
            }
            int pageNum = 1;
            //得出分页查询次数
            int findNum = ((int) reportCount) / PAGE_SIZE + 1;

            for (int i = 0; i < findNum; i++) {
                PageInfo<StatisticsTestPlanApiCaseExecute> pageInfo = PageHelper.startPage(pageNum, PAGE_SIZE).doSelectPageInfo(
                        () -> statisticsTestPlanApiCaseExecuteMapper.selectByExample(statisticsTestPlanApiCaseExecuteExample));
                pageNum++;
                List<StatisticsTestPlanApiCaseExecute> testPlanReportList = pageInfo.getList();
                Long execTime = System.currentTimeMillis();

                testPlanExecuteService.switchCollectionName(String.valueOf(organization.getTfsId()), execTime, null, testPlanReportList);
            }


        }


    }



    public void transferTablesApi(String organizationId, Long startTime, Long endTime) {
        Organization organization = organizationMapper.selectByPrimaryKey(organizationId);
        if (StringUtils.isNotEmpty(organization.getTfsId() + "")) {
            StatisticsTestPlanExecuteExample statisticsProjectInfoExample = new StatisticsTestPlanExecuteExample();
            statisticsProjectInfoExample.createCriteria().andOrganizationIdEqualTo(organizationId).andExecTimeBetween(startTime, endTime);
            long reportCountTestPlan = statisticsTestPlanExecuteMapper.countByExample(statisticsProjectInfoExample);
            if (reportCountTestPlan<=0){
              return;
            }

            int pageNum = 1;
            //得出分页查询次数
            int findNum = ((int) reportCountTestPlan) / PAGE_SIZE + 1;

            for (int i = 0; i < findNum; i++) {
                PageInfo<StatisticsTestPlanExecute> pageInfo = PageHelper.startPage(pageNum, PAGE_SIZE).doSelectPageInfo(
                        () -> statisticsTestPlanExecuteMapper.selectByExample(statisticsProjectInfoExample));
                pageNum++;
                List<StatisticsTestPlanExecute> testPlanReportList = pageInfo.getList();
                Long execTime = System.currentTimeMillis();

                testPlanExecuteService.switchCollectionName(String.valueOf(organization.getTfsId()), execTime, testPlanReportList, null);

            }


        }


    }


    private ApiOldDynamicAgilePlanDto switchCollectionNameOld(String startTime, String endTime, List<String> projectIds){
        ApiOldDynamicAgilePlanDto apiOldDynamicAgilePlanDto = null;
        List<ApiCaseCountId> apiCaseCountIds = apiCaseCountIdMapper.selectByTime(projectIds);
        List<StatisticsProjectInfo> statisticsProjectInformation = statisticsProjectInfoMapper.listByProjectds(projectIds);
        List<ApiCountId> apiCountIds = apiCountIdMapper.selectByTime(projectIds);

        List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = statisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds,Long.valueOf(startTime),Long.valueOf(endTime));
        List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = statisticsTestPlanExecuteMapper.selectByTime(projectIds,Long.valueOf(startTime),Long.valueOf(endTime));

        apiOldDynamicAgilePlanDto = convertToApiOldDynamicAgilePlanDto(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInformation, apiCountIds);

        return apiOldDynamicAgilePlanDto;
    }



    //todo 不按照上半年下半年和上下半年联合组装查询直接都查询
    private ApiOldDynamicAgilePlanDto switchCollectionName(String tfsId, String startTime, String endTime, List<String> projectIds) {
        ApiOldDynamicAgilePlanDto apiOldDynamicAgilePlanDto = null;
        List<ApiCaseCountId> apiCaseCountIds = apiCaseCountIdMapper.selectByTime(projectIds);
        List<StatisticsProjectInfo> statisticsProjectInformation = statisticsProjectInfoMapper.listByProjectds(projectIds);
        List<ApiCountId> apiCountIds = apiCountIdMapper.selectByTime(projectIds);
        switch (Objects.requireNonNull(ReportingEnum.getById(String.valueOf(tfsId)))) {
            case NET_COLLECTION:
                if (Long.valueOf(endTime)<HALF_NEXT_STATISTIC){
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = netCollectionStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = netCollectionStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime)).parallelStream().collect(toList());
                    apiOldDynamicAgilePlanDto = convertToApiOldDynamicAgilePlanDto(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInformation, apiCountIds);

                }else if (Long.valueOf(endTime)>HALF_NEXT_STATISTIC&&Long.valueOf(startTime)<HALF_NEXT_STATISTIC){
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = netAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = netAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesBefore = netCollectionStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListBefore = netCollectionStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                    statisticsTestPlanApiCaseExecutes.addAll(statisticsTestPlanApiCaseExecutesBefore);
                    statisticsTestPlanExecuteList.addAll(statisticsTestPlanExecuteListBefore);
                    apiOldDynamicAgilePlanDto = convertToApiOldDynamicAgilePlanDto(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInformation, apiCountIds);
                }
                else if (Long.valueOf(startTime)>HALF_NEXT_STATISTIC){
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = netAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = netAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime)).parallelStream().collect(toList());
                    apiOldDynamicAgilePlanDto = convertToApiOldDynamicAgilePlanDto(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInformation, apiCountIds);
                }
                break;
            case FIVE_COLLECTION:
                if (Long.valueOf(endTime)<HALF_NEXT_STATISTIC){
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = fiveCollectionStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = fiveCollectionStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime)).parallelStream().collect(toList());
                    apiOldDynamicAgilePlanDto = convertToApiOldDynamicAgilePlanDto(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInformation, apiCountIds);

                }else if (Long.valueOf(endTime)>HALF_NEXT_STATISTIC&&Long.valueOf(startTime)<HALF_NEXT_STATISTIC){
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesFive = fiveAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListFive = fiveAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesBeforeFive = fiveCollectionStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListBeforeFive = fiveCollectionStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                    statisticsTestPlanApiCaseExecutesFive.addAll(statisticsTestPlanApiCaseExecutesBeforeFive);
                    statisticsTestPlanExecuteListFive.addAll(statisticsTestPlanExecuteListBeforeFive);
                    statisticsTestPlanExecuteListFive.addAll(statisticsTestPlanExecuteListBeforeFive);
                    apiOldDynamicAgilePlanDto = convertToApiOldDynamicAgilePlanDto(statisticsTestPlanApiCaseExecutesFive, apiCaseCountIds, statisticsTestPlanExecuteListFive, statisticsProjectInformation, apiCountIds);
                }
                else if (Long.valueOf(startTime)>HALF_NEXT_STATISTIC){
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = fiveAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = fiveAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime)).parallelStream().collect(toList());
                    apiOldDynamicAgilePlanDto = convertToApiOldDynamicAgilePlanDto(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInformation, apiCountIds);
                }

                break;
            case NETPD_COLLECTION:
                if (Long.valueOf(endTime)<HALF_NEXT_STATISTIC){
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = netpdCollectionStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = netpdCollectionStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime)).parallelStream().collect(toList());
                    apiOldDynamicAgilePlanDto = convertToApiOldDynamicAgilePlanDto(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInformation, apiCountIds);

                }else if (Long.valueOf(endTime)>HALF_NEXT_STATISTIC&&Long.valueOf(startTime)<HALF_NEXT_STATISTIC){
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesNet = netpdAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListNet = netpdAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesBeforeNet = netpdCollectionStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListBeforeNet = netpdCollectionStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                    statisticsTestPlanApiCaseExecutesNet.addAll(statisticsTestPlanApiCaseExecutesBeforeNet);
                    statisticsTestPlanExecuteListNet.addAll(statisticsTestPlanExecuteListBeforeNet);
                    apiOldDynamicAgilePlanDto = convertToApiOldDynamicAgilePlanDto(statisticsTestPlanApiCaseExecutesNet, apiCaseCountIds, statisticsTestPlanExecuteListNet, statisticsProjectInformation, apiCountIds);
                }   else if (Long.valueOf(startTime)>HALF_NEXT_STATISTIC){
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = netpdAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = netpdAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime)).parallelStream().collect(toList());
                    apiOldDynamicAgilePlanDto = convertToApiOldDynamicAgilePlanDto(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInformation, apiCountIds);
                }

                break;
            case NETRD_WCOLLECTION:
                if (Long.valueOf(endTime)<HALF_NEXT_STATISTIC){
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = netrdCollectionStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = netrdCollectionStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime)).parallelStream().collect(toList());
                    apiOldDynamicAgilePlanDto = convertToApiOldDynamicAgilePlanDto(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInformation, apiCountIds);
                }else if (Long.valueOf(endTime)>HALF_NEXT_STATISTIC&&Long.valueOf(startTime)<HALF_NEXT_STATISTIC){
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesNetWork = netrdAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListNetWork = netrdAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesBeforeNetWork = netrdCollectionStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListBeforeNetwork = netrdCollectionStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                    statisticsTestPlanApiCaseExecutesNetWork.addAll(statisticsTestPlanApiCaseExecutesBeforeNetWork);
                    statisticsTestPlanExecuteListNetWork.addAll(statisticsTestPlanExecuteListBeforeNetwork);
                    apiOldDynamicAgilePlanDto = convertToApiOldDynamicAgilePlanDto(statisticsTestPlanApiCaseExecutesNetWork, apiCaseCountIds, statisticsTestPlanExecuteListNetWork, statisticsProjectInformation, apiCountIds);

                }
                else if (Long.valueOf(startTime)>HALF_NEXT_STATISTIC){
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = netrdAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = netrdAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime)).parallelStream().collect(toList());
                    apiOldDynamicAgilePlanDto = convertToApiOldDynamicAgilePlanDto(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInformation, apiCountIds);
                }

                break;
            case SHRDC_COLLECTION:
                if (Long.valueOf(endTime)<HALF_NEXT_STATISTIC){
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = shrdcCollectionStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = shrdcCollectionStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime)).parallelStream().collect(toList());
                    apiOldDynamicAgilePlanDto = convertToApiOldDynamicAgilePlanDto(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInformation, apiCountIds);
                }else if (Long.valueOf(endTime)>HALF_NEXT_STATISTIC&&Long.valueOf(startTime)<HALF_NEXT_STATISTIC){
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesSH = shrdcAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListSH = shrdcAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesBeforeSH = shrdcCollectionStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListBeforeSH = shrdcCollectionStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                    statisticsTestPlanApiCaseExecutesSH.addAll(statisticsTestPlanApiCaseExecutesBeforeSH);
                    statisticsTestPlanExecuteListSH.addAll(statisticsTestPlanExecuteListBeforeSH);
                    apiOldDynamicAgilePlanDto = convertToApiOldDynamicAgilePlanDto(statisticsTestPlanApiCaseExecutesSH, apiCaseCountIds, statisticsTestPlanExecuteListSH, statisticsProjectInformation, apiCountIds);
                }
                else if (Long.valueOf(startTime)>HALF_NEXT_STATISTIC){
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = shrdcAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = shrdcAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime)).parallelStream().collect(toList());
                    apiOldDynamicAgilePlanDto = convertToApiOldDynamicAgilePlanDto(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInformation, apiCountIds);
                }
                break;
            case WLCP_COLLECTION_TOB:

                if (Long.valueOf(endTime)<HALF_NEXT_STATISTIC){
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = wlcptobStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = wlcptobStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime)).parallelStream().collect(toList());
                    apiOldDynamicAgilePlanDto = convertToApiOldDynamicAgilePlanDto(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInformation, apiCountIds);
                }else if (Long.valueOf(endTime)>HALF_NEXT_STATISTIC&&Long.valueOf(startTime)<HALF_NEXT_STATISTIC){
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesWLCP = wlcptobAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListWLCP = wlcptobAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesBeforeWLCP = wlcptobStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListBeforeWLCP = wlcptobStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                    statisticsTestPlanApiCaseExecutesWLCP.addAll(statisticsTestPlanApiCaseExecutesBeforeWLCP);
                    statisticsTestPlanExecuteListWLCP.addAll(statisticsTestPlanExecuteListBeforeWLCP);
                    apiOldDynamicAgilePlanDto = convertToApiOldDynamicAgilePlanDto(statisticsTestPlanApiCaseExecutesWLCP, apiCaseCountIds, statisticsTestPlanExecuteListWLCP, statisticsProjectInformation, apiCountIds);
                }
                else if (Long.valueOf(startTime)>HALF_NEXT_STATISTIC){
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = wlcptobAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = wlcptobAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime)).parallelStream().collect(toList());
                    apiOldDynamicAgilePlanDto = convertToApiOldDynamicAgilePlanDto(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInformation, apiCountIds);
                }

                break;
            case WLCP_COLLECTION_TOC:
                if (Long.valueOf(endTime)<HALF_NEXT_STATISTIC){
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = wlcptocStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = wlcptocStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime)).parallelStream().collect(toList());
                    apiOldDynamicAgilePlanDto = convertToApiOldDynamicAgilePlanDto(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInformation, apiCountIds);
                }else if (Long.valueOf(endTime)>HALF_NEXT_STATISTIC&&Long.valueOf(startTime)<HALF_NEXT_STATISTIC){
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesToC = wlcptocAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListToC = wlcptocAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, HALF_NEXT_STATISTIC, Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutesBeforeToC = wlcptocStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteListBeforeToC = wlcptocStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), HALF_NEXT_STATISTIC).parallelStream().collect(toList());
                    statisticsTestPlanApiCaseExecutesToC.addAll(statisticsTestPlanApiCaseExecutesBeforeToC);
                    statisticsTestPlanExecuteListToC.addAll(statisticsTestPlanExecuteListBeforeToC);
                    apiOldDynamicAgilePlanDto = convertToApiOldDynamicAgilePlanDto(statisticsTestPlanApiCaseExecutesToC, apiCaseCountIds, statisticsTestPlanExecuteListToC, statisticsProjectInformation, apiCountIds);
                }
                else if (Long.valueOf(startTime)>HALF_NEXT_STATISTIC){
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = wlcptocAfterStatisticsTestPlanApiCaseExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime)).parallelStream().collect(toList());
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList = wlcptocAfterStatisticsTestPlanExecuteMapper.selectByTime(projectIds, Long.valueOf(startTime), Long.valueOf(endTime)).parallelStream().collect(toList());
                    apiOldDynamicAgilePlanDto = convertToApiOldDynamicAgilePlanDto(statisticsTestPlanApiCaseExecutes, apiCaseCountIds, statisticsTestPlanExecuteList, statisticsProjectInformation, apiCountIds);
                }

                break;
            default:
                break;
        }

        return apiOldDynamicAgilePlanDto;
    }

    private ApiOldDynamicAgilePlanDto convertToApiOldDynamicAgilePlanDto(List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes, List<ApiCaseCountId> apiCaseCountIds, List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList, List<StatisticsProjectInfo> statisticsProjectInfos, List<ApiCountId> apiCountIds) {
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
