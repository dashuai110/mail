package com.citc.reporting.service;

import com.citc.reporting.dao.entity.*;
import com.citc.reporting.dao.mapper.primary.ApiDefinitionMapper;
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

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
public class StatisticsApiInfoService {
    @Resource
    private ApiDefinitionMapper apiDefinitionMapper;
    @Resource
    private WorkspaceMapper workspaceMapper;
    @Resource
    private ProjectMapper projectMapper;
    @Resource
    private OrganizationMapper organizationMapper;

    @Resource
    private NetAfterStatisticsTestPlanApiCaseExecuteMapperExt netAfterStatisticsTestPlanApiCaseExecuteMapper;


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
    private NetrdCollectionStatisticsTestPlanExecuteMapperExt netrdCollectionStatisticsTestPlanExecuteMapper;

    @Resource
    private NetrdCollectionStatisticsTestPlanApiCaseExecuteMapperExt netrdCollectionStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private NetrdAfterStatisticsTestPlanExecuteMapperExt netrdAfterStatisticsTestPlanExecuteMapper;

    @Resource
    private NetrdAfterStatisticsTestPlanApiCaseExecuteMapperExt netrdAfterStatisticsTestPlanApiCaseExecuteMapper;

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
    private NetrdWcollectionAfterStatisticsTestPlanExecuteMapperExt netrdWcollectionAfterStatisticsTestPlanExecuteMapper;

    @Resource
    private NetrdWcollectionStatisticsTestPlanExecuteMapperExt netrdWcollectionStatisticsTestPlanExecuteMapper;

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

    private static final int BATH_INSERT_NUM = 100;

    @Resource
    ApiCountIdMapper apiCountIdMapper;

    @Resource
    StatisticsTestPlanExecuteMapper statisticsTestPlanExecuteMapper;

    private final Long HALF_NEXT_STATISTIC = 1656604800000L;


    @Transactional(rollbackFor = Exception.class)
    public void execute() {
        //先删除存量表内数据
        apiCountIdMapper.deleteByExample(null);
        //查询所有项目及对应的组织名称
        List<ApiDefinitionDto> projectList = new ArrayList<>();
        List<ApiDefinition> apiDefinitionList = apiDefinitionMapper.selectByExample(null);
        Workspace workspace;
        Organization organization;
        for (ApiDefinition apiDefinition : apiDefinitionList) {
            //根据apiid去查询
            ApiDefinitionDto apiDefinitionDto = new ApiDefinitionDto();
            Project project = projectMapper.selectByPrimaryKey(apiDefinition.getProjectId());
            if (project != null) {
                workspace = workspaceMapper.selectByPrimaryKey(project.getWorkspaceId());
                if (workspace != null) {
                    apiDefinitionDto.setWorspaceId(workspace.getId());
                    apiDefinitionDto.setWorspaceName(workspace.getName());
                    organization = organizationMapper.selectByPrimaryKey(workspace.getOrganizationId());
                    if (organization != null) {
                        apiDefinitionDto.setOrganizationId(organization.getId());
                        apiDefinitionDto.setOrganizationName(organization.getName());
                        apiDefinitionDto.setId(UUID.randomUUID().toString());
                        apiDefinitionDto.setApiId(apiDefinition.getId());
                        apiDefinitionDto.setCreateTime(apiDefinition.getCreateTime());
                        apiDefinitionDto.setUpdateTime(apiDefinition.getUpdateTime());
                        apiDefinitionDto.setProjectId(apiDefinition.getProjectId());
                        apiDefinitionDto.setProjectName(apiDefinition.getName());
                        apiDefinitionDto.setTfsId(organization.getTfsId());
                        projectList.add(apiDefinitionDto);
                    }
                }
            }

        }
        //分批次批量入库
        if (CollectionUtils.isNotEmpty(projectList)) {
            if (projectList.size() > BATH_INSERT_NUM) {
                List<List<ApiDefinitionDto>> partitionList = Lists.partition(projectList, BATH_INSERT_NUM);
                for (List<ApiDefinitionDto> statisticsProjectInfos : partitionList) {
                    apiCountIdMapper.bathInsertStatisticsProjectInfo(statisticsProjectInfos);
                }
            } else {
                apiCountIdMapper.bathInsertStatisticsProjectInfo(projectList);
            }
        }


        List<String> idList = new ArrayList<>();
        List<String> apListBefore = new ArrayList<>();
        Set<Integer> tfsIds = new HashSet<>();
        for (ApiDefinitionDto apiDefinitionDto : projectList) {

            if (apiDefinitionDto.getCreateTime() > HALF_NEXT_STATISTIC) {
                idList.add(apiDefinitionDto.getApiId());
            } else if (apiDefinitionDto.getCreateTime() < HALF_NEXT_STATISTIC) {
                apListBefore.add(apiDefinitionDto.getApiId());
            }
            tfsIds.add(apiDefinitionDto.getTfsId());
        }
        List<String> apiCaseLists = projectList.stream().map(ApiDefinitionDto::getApiId).collect(Collectors.toList());

        if (!CollectionUtils.isEmpty(idList)||!CollectionUtils.isEmpty(apListBefore)) {
            for (Integer tfs : tfsIds) {
                if (tfs!=null && tfs != 0) {
                    Long execTime = System.currentTimeMillis();
                    Long execTimeBefore = HALF_NEXT_STATISTIC;
                    if (execTime > HALF_NEXT_STATISTIC) {
                        switchCollectionName(tfs, apiCaseLists, execTime);
                    }else {
                        switchCollectionName(tfs, apiCaseLists, execTimeBefore);
                    }
                }
            }

            List<StatisticsTestPlanExecute> statisticsTestPlanExecutes = statisticsTestPlanExecuteMapper.listApids(apiCaseLists);
            if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)){
                statisticsTestPlanExecuteMapper.batchDeleteStatistics(statisticsTestPlanExecutes);
            }
        }
    }

    private void switchCollectionName(int tfsId, List<String> idList, Long execTime) {

        switch (Objects.requireNonNull(ReportingEnum.getById(String.valueOf(tfsId)))) {
            case NET_COLLECTION:
                if (execTime > HALF_NEXT_STATISTIC) {
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecutes = netAfterStatisticsTestPlanExecuteMapper.listApids(idList);
                    // 批量删除
                    if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)) {
                        netAfterStatisticsTestPlanExecuteMapper.batchDeleteStatistics(statisticsTestPlanExecutes);
                    }
                } else {
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecutes = netCollectionStatisticsTestPlanExecuteMapper.listApids(idList);
                    // 批量删除
                    if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)) {
                        netCollectionStatisticsTestPlanExecuteMapper.batchDeleteStatistics(statisticsTestPlanExecutes);
                    }
                }
                break;
            case FIVE_COLLECTION:
                if (execTime > HALF_NEXT_STATISTIC) {
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecutes = fiveAfterStatisticsTestPlanExecuteMapper.listApids(idList);
                    // 批量删除
                    if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)) {
                        fiveAfterStatisticsTestPlanExecuteMapper.batchDeleteStatistics(statisticsTestPlanExecutes);
                    }
                } else {
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecutes = fiveCollectionStatisticsTestPlanExecuteMapper.listApids(idList);
                    // 批量删除
                    if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)) {
                        fiveCollectionStatisticsTestPlanExecuteMapper.batchDeleteStatistics(statisticsTestPlanExecutes);
                    }
                }
                break;
            case NETPD_COLLECTION:
                if (execTime > HALF_NEXT_STATISTIC) {
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecutes = netpdAfterStatisticsTestPlanExecuteMapper.listApids(idList);
                    // 批量删除
                    if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)) {
                        netpdAfterStatisticsTestPlanExecuteMapper.batchDeleteStatistics(statisticsTestPlanExecutes);
                    }
                } else {
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecutes = netpdCollectionStatisticsTestPlanExecuteMapper.listApids(idList);
                    // 批量删除
                    if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)) {
                        netpdCollectionStatisticsTestPlanExecuteMapper.batchDeleteStatistics(statisticsTestPlanExecutes);
                    }
                }
                break;
            case NETRD_WCOLLECTION:
                if (execTime > HALF_NEXT_STATISTIC) {
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecutes = netrdAfterStatisticsTestPlanExecuteMapper.listApids(idList);
                    // 批量删除
                    if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)) {
                        netrdAfterStatisticsTestPlanExecuteMapper.batchDeleteStatistics(statisticsTestPlanExecutes);
                    }
                } else {
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecutes = netrdCollectionStatisticsTestPlanExecuteMapper.listApids(idList);
                    // 批量删除
                    if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)) {
                        netrdCollectionStatisticsTestPlanExecuteMapper.batchDeleteStatistics(statisticsTestPlanExecutes);
                    }
                }
                break;
            case SHRDC_COLLECTION:
                if (execTime > HALF_NEXT_STATISTIC) {
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecutes = shrdcAfterStatisticsTestPlanExecuteMapper.listApids(idList);
                    // 批量删除
                    if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)) {
                        shrdcAfterStatisticsTestPlanExecuteMapper.batchDeleteStatistics(statisticsTestPlanExecutes);
                    }
                } else {
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecutes = shrdcCollectionStatisticsTestPlanExecuteMapper.listApids(idList);
                    // 批量删除
                    if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)) {
                        shrdcCollectionStatisticsTestPlanExecuteMapper.batchDeleteStatistics(statisticsTestPlanExecutes);
                    }
                }
                break;
            case WLCP_COLLECTION_TOB:
                if (execTime > HALF_NEXT_STATISTIC) {
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecutes = wlcptobAfterStatisticsTestPlanExecuteMapper.listApids(idList);
                    // 批量删除
                    if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)) {
                        wlcptobAfterStatisticsTestPlanExecuteMapper.batchDeleteStatistics(statisticsTestPlanExecutes);
                    }
                } else {
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecutes = wlcptobStatisticsTestPlanExecuteMapper.listApids(idList);
                    // 批量删除
                    if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)) {
                        wlcptobStatisticsTestPlanExecuteMapper.batchDeleteStatistics(statisticsTestPlanExecutes);
                    }
                }
                break;
            case WLCP_COLLECTION_TOC:
                if (execTime > HALF_NEXT_STATISTIC) {
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecutes = wlcptocAfterStatisticsTestPlanExecuteMapper.listApids(idList);
                    // 批量删除
                    if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)) {
                        wlcptocAfterStatisticsTestPlanExecuteMapper.batchDeleteStatistics(statisticsTestPlanExecutes);
                    }
                } else {
                    List<StatisticsTestPlanExecute> statisticsTestPlanExecutes = wlcptocStatisticsTestPlanExecuteMapper.listApids(idList);
                    // 批量删除
                    if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)) {
                        wlcptocStatisticsTestPlanExecuteMapper.batchDeleteStatistics(statisticsTestPlanExecutes);
                    }
                }
                break;
            default:
                break;
        }
    }
}

