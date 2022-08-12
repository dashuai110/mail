package com.citc.reporting.service;

import com.citc.reporting.dao.entity.*;
import com.citc.reporting.dao.mapper.primary.ApiTestCaseMapper;
import com.citc.reporting.dao.mapper.primary.OrganizationMapper;
import com.citc.reporting.dao.mapper.primary.ProjectMapper;
import com.citc.reporting.dao.mapper.primary.WorkspaceMapper;
import com.citc.reporting.dao.mapper.secondary.*;
import com.citc.reporting.dao.mapper.secondary.ext.*;
import com.citc.reporting.dto.ApiCaseDto;
import com.citc.reporting.dto.ApiDefinitionDto;
import com.citc.reporting.reportingenum.ReportingEnum;
import com.google.common.collect.Lists;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
@Transactional(rollbackFor = Exception.class)
public class StatisticsApiCaseInfoService {
    @Resource
    private ApiTestCaseMapper apiTestCaseMapper;

    @Resource
    private WorkspaceMapper workspaceMapper;

    @Resource
    private ProjectMapper projectMapper;

    @Resource
    private OrganizationMapper organizationMapper;

    @Resource
    ApiCaseCountIdMapper apiCaseCountIdMapper;

    @Resource
    private FiveAfterStatisticsTestPlanApiCaseExecuteMapperExt fiveAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private FiveCollectionStatisticsTestPlanApiCaseExecuteMapperExt fiveCollectionStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private NetAfterStatisticsTestPlanApiCaseExecuteMapperExt netAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private NetCollectionStatisticsTestPlanApiCaseExecuteMapperExt netCollectionStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private NetpdAfterStatisticsTestPlanApiCaseExecuteMapperExt netpdAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private NetpdCollectionStatisticsTestPlanApiCaseExecuteMapperExt netpdCollectionStatisticsTestPlanApiCaseExecuteMapper;




    @Resource
    private NetrdCollectionStatisticsTestPlanApiCaseExecuteMapperExt netrdCollectionStatisticsTestPlanApiCaseExecuteMapper;


    @Resource
    private NetrdAfterStatisticsTestPlanApiCaseExecuteMapperExt netrdAfterStatisticsTestPlanApiCaseExecuteMapper;


    @Resource
    private TestkeshiAfterStatisticsTestPlanApiCaseExecuteMapper testkeshiAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private TestkeshiAfterStatisticsTestPlanExecuteMapper testkeshiAfterStatisticsTestPlanExecuteMapper;



    @Resource
    private ShrdcAfterStatisticsTestPlanApiCaseExecuteMapperExt  shrdcAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private ShrdcCollectionStatisticsTestPlanApiCaseExecuteMapperExt  shrdcCollectionStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private WlcptobAfterStatisticsTestPlanApiCaseExecuteMapperExt  wlcptobAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private WlcptobStatisticsTestPlanApiCaseExecuteMapperExt wlcptobStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private  WlcptocAfterStatisticsTestPlanApiCaseExecuteMapperExt  wlcptocAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private  WlcptocStatisticsTestPlanApiCaseExecuteMapperExt wlcptocStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private  StatisticsTestPlanApiCaseExecuteMapper statisticsTestPlanApiCaseExecuteMapper;

    private static final int BATH_INSERT_NUM = 100;

    private final Long HALF_NEXT_STATISTIC = 1656604800000L;

    public void execute() {
        //先删除存量表内数据
        apiCaseCountIdMapper.deleteByExample(null);
        //查询所有项目及对应的组织名称
        List<ApiCaseDto> apiCaseDtoList = new ArrayList<>();
        List<ApiTestCase> apiTestCaseList = apiTestCaseMapper.selectAllProjectId(null);
        for (ApiTestCase apiTestCase : apiTestCaseList) {
            ApiCaseDto apiCaseDto = new ApiCaseDto();
            Project project = projectMapper.selectByPrimaryKey(apiTestCase.getProjectId());
            if (ObjectUtils.isEmpty(project)) {
                log.error("根据测试用例中项目id获取项目为空, 测试用例id为：" + apiTestCase.getId());
                continue;
            }
            Workspace workspace = workspaceMapper.selectByPrimaryKey(project.getWorkspaceId());
            if (ObjectUtils.isEmpty(workspace)) {
                log.error("根据项目id获取工作空间为空, 测试用例id为：" + apiTestCase.getId());
                continue;
            }
            Organization organization = organizationMapper.selectByPrimaryKey(workspace.getOrganizationId());
            if (ObjectUtils.isEmpty(organization)) {
                log.error("根据工作空间id获取组织为空, 测试用例id为：" + apiTestCase.getId());
                continue;
            }
            apiCaseDto.setId(UUID.randomUUID().toString());
            apiCaseDto.setOrganizationId(organization.getId());
            apiCaseDto.setOrganizationName(organization.getName());
            apiCaseDto.setTfsId(organization.getTfsId());
            apiCaseDto.setWorkspaceId(workspace.getId());
            apiCaseDto.setWorkspaceName(workspace.getName());
            apiCaseDto.setProjectId(project.getId());
            apiCaseDto.setProjectName(project.getName());
            apiCaseDto.setApiCaseId(apiTestCase.getId());
            apiCaseDto.setCreateTime(apiTestCase.getCreateTime());
            apiCaseDto.setUpdateTime(apiTestCase.getUpdateTime());
            apiCaseDtoList.add(apiCaseDto);
        }

        //分批次批量入库
        if (CollectionUtils.isNotEmpty(apiCaseDtoList)) {
            if (apiCaseDtoList.size() > BATH_INSERT_NUM) {
                List<List<ApiCaseDto>> partition = Lists.partition(apiCaseDtoList, BATH_INSERT_NUM);
                for (List<ApiCaseDto> dtoList : partition) {
                    apiCaseCountIdMapper.bathInsertStatisticsProjectInfo(dtoList);
                }
            } else {
                apiCaseCountIdMapper.bathInsertStatisticsProjectInfo(apiCaseDtoList);
            }
        }






        List<String> apiCaseListBefore = new ArrayList<>();
        List<String> apiCaseList = new ArrayList<>();
        Set<Integer> tfsIds =new HashSet<>();
        for (ApiCaseDto apiCaseDto : apiCaseDtoList) {
            if (apiCaseDto.getCreateTime()>HALF_NEXT_STATISTIC){
                apiCaseList.add(apiCaseDto.getApiCaseId());
            }else if (apiCaseDto.getCreateTime()<HALF_NEXT_STATISTIC){
                apiCaseListBefore.add(apiCaseDto.getApiCaseId());
            }
            tfsIds.add(apiCaseDto.getTfsId());
        }
        List<String> apiCaseLists = apiCaseDtoList.stream().map(ApiCaseDto::getApiCaseId).collect(Collectors.toList());

        if (!CollectionUtils.isEmpty(apiCaseList)||!CollectionUtils.isEmpty(apiCaseListBefore)) {
            for (Integer tfs:tfsIds) {
                if (tfs!=null && tfs != 0){
                    Long execTime=System.currentTimeMillis();
                    Long  execTimeBefore= HALF_NEXT_STATISTIC;
                    if (execTime>HALF_NEXT_STATISTIC){
                        switchCollectionName(tfs,apiCaseLists,execTime);
                    }else {
                        switchCollectionName(tfs,apiCaseLists,execTimeBefore);
                    }

                }
            }
            List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanExecutes = statisticsTestPlanApiCaseExecuteMapper.listApids(apiCaseLists);
            if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)){
                statisticsTestPlanApiCaseExecuteMapper.batchDeleteStatistics(statisticsTestPlanExecutes);
            }
        }
    }

    private void switchCollectionName(int tfsId,List<String> idList,Long execTime){

        switch (Objects.requireNonNull(ReportingEnum.getById(String.valueOf(tfsId)))) {
            case NET_COLLECTION:
                if (execTime>HALF_NEXT_STATISTIC){
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanExecutes = netAfterStatisticsTestPlanApiCaseExecuteMapper.listApids(idList);
                    // 批量删除
                    if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)){
                        netAfterStatisticsTestPlanApiCaseExecuteMapper .batchDeleteStatistics(statisticsTestPlanExecutes);
                    }
                }else {
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanExecutes = netCollectionStatisticsTestPlanApiCaseExecuteMapper.listApids(idList);
                    // 批量删除
                    if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)){
                        netCollectionStatisticsTestPlanApiCaseExecuteMapper.batchDeleteStatistics(statisticsTestPlanExecutes);
                    }
                }
                break;
            case FIVE_COLLECTION:
                if (execTime>HALF_NEXT_STATISTIC){
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanExecutes = fiveAfterStatisticsTestPlanApiCaseExecuteMapper.listApids(idList);
                    // 批量删除
                    if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)){
                        fiveAfterStatisticsTestPlanApiCaseExecuteMapper.batchDeleteStatistics(statisticsTestPlanExecutes);
                    }
                }else {
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanExecutes = fiveCollectionStatisticsTestPlanApiCaseExecuteMapper.listApids(idList);
                    // 批量删除
                    if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)){
                        fiveCollectionStatisticsTestPlanApiCaseExecuteMapper.batchDeleteStatistics(statisticsTestPlanExecutes);
                    }
                }
                break;
            case NETPD_COLLECTION:
                if (execTime>HALF_NEXT_STATISTIC){
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanExecutes = netpdAfterStatisticsTestPlanApiCaseExecuteMapper.listApids(idList);
                    // 批量删除
                    if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)){
                        netpdAfterStatisticsTestPlanApiCaseExecuteMapper.batchDeleteStatistics(statisticsTestPlanExecutes);
                    }
                }else {
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanExecutes = netpdCollectionStatisticsTestPlanApiCaseExecuteMapper.listApids(idList);
                    // 批量删除
                    if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)){
                        netpdCollectionStatisticsTestPlanApiCaseExecuteMapper.batchDeleteStatistics(statisticsTestPlanExecutes);
                    }
                }
                break;
            case NETRD_WCOLLECTION:
                if (execTime>HALF_NEXT_STATISTIC){
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanExecutes = netrdAfterStatisticsTestPlanApiCaseExecuteMapper.listApids(idList);
                    // 批量删除
                    if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)){
                        netrdAfterStatisticsTestPlanApiCaseExecuteMapper.batchDeleteStatistics(statisticsTestPlanExecutes);
                    }
                }else {
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanExecutes = netrdCollectionStatisticsTestPlanApiCaseExecuteMapper.listApids(idList);
                    // 批量删除
                    if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)){
                        netrdCollectionStatisticsTestPlanApiCaseExecuteMapper.batchDeleteStatistics(statisticsTestPlanExecutes);
                    }
                }
                break;
            case SHRDC_COLLECTION:
                if (execTime>HALF_NEXT_STATISTIC){
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanExecutes = shrdcAfterStatisticsTestPlanApiCaseExecuteMapper.listApids(idList);
                    // 批量删除
                    if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)){
                        shrdcAfterStatisticsTestPlanApiCaseExecuteMapper.batchDeleteStatistics(statisticsTestPlanExecutes);
                    }
                }else {
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanExecutes = shrdcCollectionStatisticsTestPlanApiCaseExecuteMapper.listApids(idList);
                    // 批量删除
                    if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)){
                        shrdcCollectionStatisticsTestPlanApiCaseExecuteMapper.batchDeleteStatistics(statisticsTestPlanExecutes);
                    }
                }
                break;
            case WLCP_COLLECTION_TOB:
                if (execTime>HALF_NEXT_STATISTIC){
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanExecutes = wlcptobAfterStatisticsTestPlanApiCaseExecuteMapper.listApids(idList);
                    // 批量删除
                    if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)){
                        wlcptobAfterStatisticsTestPlanApiCaseExecuteMapper.batchDeleteStatistics(statisticsTestPlanExecutes);
                    }
                }else {
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanExecutes = wlcptobStatisticsTestPlanApiCaseExecuteMapper.listApids(idList);
                    // 批量删除
                    if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)){
                        wlcptobStatisticsTestPlanApiCaseExecuteMapper.batchDeleteStatistics(statisticsTestPlanExecutes);
                    }
                }
                break;
            case WLCP_COLLECTION_TOC:
                if (execTime>HALF_NEXT_STATISTIC){
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanExecutes = wlcptocAfterStatisticsTestPlanApiCaseExecuteMapper.listApids(idList);
                    // 批量删除
                    if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)){
                        wlcptocAfterStatisticsTestPlanApiCaseExecuteMapper.batchDeleteStatistics(statisticsTestPlanExecutes);
                    }
                }else {
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanExecutes = wlcptocStatisticsTestPlanApiCaseExecuteMapper.listApids(idList);
                    // 批量删除
                    if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)){
                        wlcptocStatisticsTestPlanApiCaseExecuteMapper.batchDeleteStatistics(statisticsTestPlanExecutes);
                    }
                }
                break;
            case TEST_COLLECTION:
                if (execTime>HALF_NEXT_STATISTIC){
                    List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanExecutes = testkeshiAfterStatisticsTestPlanApiCaseExecuteMapper.listApids(idList);
                    // 批量删除
                    if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)){
                        testkeshiAfterStatisticsTestPlanApiCaseExecuteMapper.batchDeleteStatistics(statisticsTestPlanExecutes);
                    }
                }
                break;
            default:
                break;
        }
    }
}
