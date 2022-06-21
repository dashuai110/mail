package com.citc.reporting.service;

import com.citc.reporting.dao.entity.*;
import com.citc.reporting.dao.mapper.primary.ApiDefinitionMapper;
import com.citc.reporting.dao.mapper.primary.OrganizationMapper;
import com.citc.reporting.dao.mapper.primary.ProjectMapper;
import com.citc.reporting.dao.mapper.primary.WorkspaceMapper;
import com.citc.reporting.dao.mapper.secondary.*;
import com.citc.reporting.dao.mapper.secondary.ext.*;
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
public class StatisticsApiInfoServiceCheck {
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
//        apiCountIdMapper.deleteByExample(null);
        //查询所有项目及对应的组织名称
        List<ApiDefinitionDto> projectList = new ArrayList<>();
        List<ApiDefinition> apiDefinitionList = apiDefinitionMapper.selectByExample(null);
        Workspace workspace;
        Organization organization;
        log.info("-----------每日清理项目下导入场景是别的项目下的接口统计-接口信息开始--------------"+apiDefinitionList.size());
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
        log.info("-----------每日清理项目下导入场景是别的项目下的接口统计-接口信息开始projectList--------------"+projectList.size());
        //分批次批量入库
        if (CollectionUtils.isNotEmpty(projectList)) {
            Set<Integer> tfsIds = new HashSet<>();
            for (ApiDefinitionDto apiDefinitionDto : projectList) {
                tfsIds.add(apiDefinitionDto.getTfsId());
            }
            for (Integer tfs : tfsIds) {
                if (tfs != null && tfs != 0) {
                    Long execTime = System.currentTimeMillis();
                    Long execTimeBefore = HALF_NEXT_STATISTIC;
                    if (execTime > HALF_NEXT_STATISTIC) {
//                        switchCollectionName(tfs, projectList, execTimeBefore);
                    } else {
//                        switchCollectionName(tfs, projectList, execTimeBefore);
                    }
                }
            }
            removeCheckData(projectList);
        }
    }

    private void removeCheckData(List<ApiDefinitionDto> projectList) {
        //根据项目id
        if (CollectionUtils.isNotEmpty(projectList)) {
            List<ApiDefinitionDto> distinctList = projectList.stream().collect(
                    Collectors.collectingAndThen(Collectors.toCollection(
                            () -> new TreeSet<>(Comparator.comparing(o -> o.getProjectId()))), ArrayList::new));
            List<String> apiList = distinctList.stream().map(ApiDefinitionDto::getProjectId).collect(Collectors.toList());
            List<StatisticsTestPlanExecute> delList = new ArrayList<>();
            for (String projectId : apiList) {
                ApiDefinitionExample apiDefinitionExample = new ApiDefinitionExample();
                apiDefinitionExample.createCriteria().andProjectIdEqualTo(projectId);
                List<String> apiProjectIds = apiDefinitionMapper.selectByExample(apiDefinitionExample).stream().map(ApiDefinition::getId).collect(Collectors.toList());
                log.info("-----------每日清理项目下导入场景是别的项目下的接口统计-apiProjectIds--------------"+apiProjectIds.toString()+"--------projectId="+projectId);
                StatisticsTestPlanExecuteExample statisticsTestPlanExecuteExample = new StatisticsTestPlanExecuteExample();
                statisticsTestPlanExecuteExample.createCriteria().andProjectIdEqualTo(projectId);
                List<StatisticsTestPlanExecute> statisticsTestPlanExecutes = statisticsTestPlanExecuteMapper.selectByExample(statisticsTestPlanExecuteExample);
                if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)) {
                    log.info("-----------每日清理项目下导入场景是别的项目下的接口统计-statisticsTestPlanExecutes--------------"+apiProjectIds.toString()+"--------projectId="+statisticsTestPlanExecutes.toString());
                    for (StatisticsTestPlanExecute statisticsTestPlanExecute : statisticsTestPlanExecutes) {
                        log.info("-----------每日清理项目下导入场景是别的项目下的接口统计-statisticsTestPlanExecutes--------------"+apiProjectIds.toString()+"--------apiId="+statisticsTestPlanExecute.getApiId());
                        if (!apiProjectIds.contains(statisticsTestPlanExecute.getApiId())) {
                            delList.add(statisticsTestPlanExecute);
                        }
                    }
                    if (CollectionUtils.isNotEmpty(delList)) {
                        statisticsTestPlanExecuteMapper.batchDeleteStatistics(delList);
                    }
                }
            }
        }

    }


    private void switchCollectionName(int tfsId, List<ApiDefinitionDto> projectList, Long execTime) {
        {

            switch (Objects.requireNonNull(ReportingEnum.getById(String.valueOf(tfsId)))) {
                case NET_COLLECTION:
                    if (execTime > HALF_NEXT_STATISTIC) {
                        if (CollectionUtils.isNotEmpty(projectList)) {
                            List<ApiDefinitionDto> distinctList = projectList.stream().collect(
                                    Collectors.collectingAndThen(Collectors.toCollection(
                                            () -> new TreeSet<>(Comparator.comparing(o -> o.getProjectId()))), ArrayList::new));
                            List<String> apiList = distinctList.stream().map(ApiDefinitionDto::getProjectId).collect(Collectors.toList());
                            List<StatisticsTestPlanExecute> delList = new ArrayList<>();
                            for (String projectId : apiList) {
                                ApiDefinitionExample apiDefinitionExample = new ApiDefinitionExample();
                                apiDefinitionExample.createCriteria().andProjectIdEqualTo(projectId);
                                List<String> apiProjectIds = apiDefinitionMapper.selectByExample(apiDefinitionExample).stream().map(ApiDefinition::getId).collect(Collectors.toList());
                                NetAfterStatisticsTestPlanExecuteExample statisticsTestPlanExecuteExample = new NetAfterStatisticsTestPlanExecuteExample();
                                statisticsTestPlanExecuteExample.createCriteria().andProjectIdEqualTo(projectId);
                                List<StatisticsTestPlanExecute> statisticsTestPlanExecutes = netAfterStatisticsTestPlanExecuteMapper.selectByExample(statisticsTestPlanExecuteExample);
                                if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)) {
                                    for (StatisticsTestPlanExecute statisticsTestPlanExecute : statisticsTestPlanExecutes) {
                                        if (!apiProjectIds.contains(statisticsTestPlanExecute.getApiId())) {
                                            delList.add(statisticsTestPlanExecute);
                                        }
                                    }
                                    if (CollectionUtils.isNotEmpty(delList)) {
                                        netAfterStatisticsTestPlanExecuteMapper.batchDeleteStatistics(delList);
                                    }
                                }
                            }
                        }
                    } else {
                        if (CollectionUtils.isNotEmpty(projectList)) {
                            List<ApiDefinitionDto> distinctList = projectList.stream().collect(
                                    Collectors.collectingAndThen(Collectors.toCollection(
                                            () -> new TreeSet<>(Comparator.comparing(o -> o.getProjectId()))), ArrayList::new));
                            List<String> apiList = distinctList.stream().map(ApiDefinitionDto::getProjectId).collect(Collectors.toList());
                            List<StatisticsTestPlanExecute> delList = new ArrayList<>();
                            for (String projectId : apiList) {
                                ApiDefinitionExample apiDefinitionExample = new ApiDefinitionExample();
                                apiDefinitionExample.createCriteria().andProjectIdEqualTo(projectId);
                                List<String> apiProjectIds = apiDefinitionMapper.selectByExample(apiDefinitionExample).stream().map(ApiDefinition::getId).collect(Collectors.toList());
                                NetCollectionStatisticsTestPlanExecuteExample statisticsTestPlanExecuteExample = new NetCollectionStatisticsTestPlanExecuteExample();
                                statisticsTestPlanExecuteExample.createCriteria().andProjectIdEqualTo(projectId);
                                List<StatisticsTestPlanExecute> statisticsTestPlanExecutes = netCollectionStatisticsTestPlanExecuteMapper.selectByExample(statisticsTestPlanExecuteExample);
                                if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)) {
                                    for (StatisticsTestPlanExecute statisticsTestPlanExecute : statisticsTestPlanExecutes) {
                                        if (!apiProjectIds.contains(statisticsTestPlanExecute.getApiId())) {
                                            delList.add(statisticsTestPlanExecute);
                                        }
                                    }
                                    if (CollectionUtils.isNotEmpty(delList)) {
                                        netCollectionStatisticsTestPlanExecuteMapper.batchDeleteStatistics(delList);
                                    }
                                }
                            }
                        }

                    }
                    break;
                case FIVE_COLLECTION:

                    if (execTime > HALF_NEXT_STATISTIC) {
                        if (CollectionUtils.isNotEmpty(projectList)) {
                            List<ApiDefinitionDto> distinctList = projectList.stream().collect(
                                    Collectors.collectingAndThen(Collectors.toCollection(
                                            () -> new TreeSet<>(Comparator.comparing(o -> o.getProjectId()))), ArrayList::new));
                            List<String> apiList = distinctList.stream().map(ApiDefinitionDto::getProjectId).collect(Collectors.toList());
                            List<StatisticsTestPlanExecute> delList = new ArrayList<>();
                            for (String projectId : apiList) {
                                ApiDefinitionExample apiDefinitionExample = new ApiDefinitionExample();
                                apiDefinitionExample.createCriteria().andProjectIdEqualTo(projectId);
                                List<String> apiProjectIds = apiDefinitionMapper.selectByExample(apiDefinitionExample).stream().map(ApiDefinition::getId).collect(Collectors.toList());
                                FiveAfterStatisticsTestPlanExecuteExample statisticsTestPlanExecuteExample = new FiveAfterStatisticsTestPlanExecuteExample();
                                statisticsTestPlanExecuteExample.createCriteria().andProjectIdEqualTo(projectId);
                                List<StatisticsTestPlanExecute> statisticsTestPlanExecutes = fiveAfterStatisticsTestPlanExecuteMapper.selectByExample(statisticsTestPlanExecuteExample);
                                if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)) {
                                    for (StatisticsTestPlanExecute statisticsTestPlanExecute : statisticsTestPlanExecutes) {
                                        if (!apiProjectIds.contains(statisticsTestPlanExecute.getApiId())) {
                                            delList.add(statisticsTestPlanExecute);
                                        }
                                    }
                                    if (CollectionUtils.isNotEmpty(delList)) {
                                        fiveAfterStatisticsTestPlanExecuteMapper.batchDeleteStatistics(delList);
                                    }
                                }
                            }
                        }

                    } else {
                        if (CollectionUtils.isNotEmpty(projectList)) {
                            List<ApiDefinitionDto> distinctList = projectList.stream().collect(
                                    Collectors.collectingAndThen(Collectors.toCollection(
                                            () -> new TreeSet<>(Comparator.comparing(o -> o.getProjectId()))), ArrayList::new));
                            List<String> apiList = distinctList.stream().map(ApiDefinitionDto::getProjectId).collect(Collectors.toList());
                            List<StatisticsTestPlanExecute> delList = new ArrayList<>();
                            for (String projectId : apiList) {
                                ApiDefinitionExample apiDefinitionExample = new ApiDefinitionExample();
                                apiDefinitionExample.createCriteria().andProjectIdEqualTo(projectId);
                                List<String> apiProjectIds = apiDefinitionMapper.selectByExample(apiDefinitionExample).stream().map(ApiDefinition::getId).collect(Collectors.toList());
                                FiveCollectionStatisticsTestPlanExecuteExample statisticsTestPlanExecuteExample = new FiveCollectionStatisticsTestPlanExecuteExample();
                                statisticsTestPlanExecuteExample.createCriteria().andProjectIdEqualTo(projectId);
                                List<StatisticsTestPlanExecute> statisticsTestPlanExecutes = fiveCollectionStatisticsTestPlanExecuteMapper.selectByExample(statisticsTestPlanExecuteExample);
                                if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)) {
                                    for (StatisticsTestPlanExecute statisticsTestPlanExecute : statisticsTestPlanExecutes) {
                                        if (!apiProjectIds.contains(statisticsTestPlanExecute.getApiId())) {
                                            delList.add(statisticsTestPlanExecute);
                                        }
                                    }
                                    if (CollectionUtils.isNotEmpty(delList)) {
                                        fiveCollectionStatisticsTestPlanExecuteMapper.batchDeleteStatistics(delList);
                                    }
                                }
                            }
                        }
                    }
                    break;


                case NETPD_COLLECTION:
                    if (execTime > HALF_NEXT_STATISTIC) {
                        if (CollectionUtils.isNotEmpty(projectList)) {
                            List<ApiDefinitionDto> distinctList = projectList.stream().collect(
                                    Collectors.collectingAndThen(Collectors.toCollection(
                                            () -> new TreeSet<>(Comparator.comparing(o -> o.getProjectId()))), ArrayList::new));
                            List<String> apiList = distinctList.stream().map(ApiDefinitionDto::getProjectId).collect(Collectors.toList());
                            List<StatisticsTestPlanExecute> delList = new ArrayList<>();
                            for (String projectId : apiList) {
                                ApiDefinitionExample apiDefinitionExample = new ApiDefinitionExample();
                                apiDefinitionExample.createCriteria().andProjectIdEqualTo(projectId);
                                List<String> apiProjectIds = apiDefinitionMapper.selectByExample(apiDefinitionExample).stream().map(ApiDefinition::getId).collect(Collectors.toList());
                                NetpdAfterStatisticsTestPlanExecuteExample statisticsTestPlanExecuteExample = new NetpdAfterStatisticsTestPlanExecuteExample();
                                statisticsTestPlanExecuteExample.createCriteria().andProjectIdEqualTo(projectId);
                                List<StatisticsTestPlanExecute> statisticsTestPlanExecutes = netpdAfterStatisticsTestPlanExecuteMapper.selectByExample(statisticsTestPlanExecuteExample);
                                if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)) {
                                    for (StatisticsTestPlanExecute statisticsTestPlanExecute : statisticsTestPlanExecutes) {
                                        if (!apiProjectIds.contains(statisticsTestPlanExecute.getApiId())) {
                                            delList.add(statisticsTestPlanExecute);
                                        }
                                    }
                                    if (CollectionUtils.isNotEmpty(delList)) {
                                        netpdAfterStatisticsTestPlanExecuteMapper.batchDeleteStatistics(delList);
                                    }
                                }
                            }
                        }
                    } else {
                        if (CollectionUtils.isNotEmpty(projectList)) {
                            List<ApiDefinitionDto> distinctList = projectList.stream().collect(
                                    Collectors.collectingAndThen(Collectors.toCollection(
                                            () -> new TreeSet<>(Comparator.comparing(o -> o.getProjectId()))), ArrayList::new));
                            List<String> apiList = distinctList.stream().map(ApiDefinitionDto::getProjectId).collect(Collectors.toList());
                            List<StatisticsTestPlanExecute> delList = new ArrayList<>();
                            for (String projectId : apiList) {
                                ApiDefinitionExample apiDefinitionExample = new ApiDefinitionExample();
                                apiDefinitionExample.createCriteria().andProjectIdEqualTo(projectId);
                                List<String> apiProjectIds = apiDefinitionMapper.selectByExample(apiDefinitionExample).stream().map(ApiDefinition::getId).collect(Collectors.toList());
                                NetpdCollectionStatisticsTestPlanExecuteExample statisticsTestPlanExecuteExample = new NetpdCollectionStatisticsTestPlanExecuteExample();
                                statisticsTestPlanExecuteExample.createCriteria().andProjectIdEqualTo(projectId);
                                List<StatisticsTestPlanExecute> statisticsTestPlanExecutes = netpdCollectionStatisticsTestPlanExecuteMapper.selectByExample(statisticsTestPlanExecuteExample);
                                if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)) {
                                    for (StatisticsTestPlanExecute statisticsTestPlanExecute : statisticsTestPlanExecutes) {
                                        if (!apiProjectIds.contains(statisticsTestPlanExecute.getApiId())) {
                                            delList.add(statisticsTestPlanExecute);
                                        }
                                    }
                                    if (CollectionUtils.isNotEmpty(delList)) {
                                        netpdCollectionStatisticsTestPlanExecuteMapper.batchDeleteStatistics(delList);
                                    }
                                }
                            }
                        }

                    }
                    break;
                case NETRD_WCOLLECTION:
                    if (execTime > HALF_NEXT_STATISTIC) {
                        if (CollectionUtils.isNotEmpty(projectList)) {
                            List<ApiDefinitionDto> distinctList = projectList.stream().collect(
                                    Collectors.collectingAndThen(Collectors.toCollection(
                                            () -> new TreeSet<>(Comparator.comparing(o -> o.getProjectId()))), ArrayList::new));
                            List<String> apiList = distinctList.stream().map(ApiDefinitionDto::getProjectId).collect(Collectors.toList());
                            List<StatisticsTestPlanExecute> delList = new ArrayList<>();
                            for (String projectId : apiList) {
                                ApiDefinitionExample apiDefinitionExample = new ApiDefinitionExample();
                                apiDefinitionExample.createCriteria().andProjectIdEqualTo(projectId);
                                List<String> apiProjectIds = apiDefinitionMapper.selectByExample(apiDefinitionExample).stream().map(ApiDefinition::getId).collect(Collectors.toList());
                                NetrdAfterStatisticsTestPlanExecuteExample statisticsTestPlanExecuteExample = new NetrdAfterStatisticsTestPlanExecuteExample();
                                statisticsTestPlanExecuteExample.createCriteria().andProjectIdEqualTo(projectId);
                                List<StatisticsTestPlanExecute> statisticsTestPlanExecutes = netrdAfterStatisticsTestPlanExecuteMapper.selectByExample(statisticsTestPlanExecuteExample);
                                if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)) {
                                    for (StatisticsTestPlanExecute statisticsTestPlanExecute : statisticsTestPlanExecutes) {
                                        if (!apiProjectIds.contains(statisticsTestPlanExecute.getApiId())) {
                                            delList.add(statisticsTestPlanExecute);
                                        }
                                    }
                                    if (CollectionUtils.isNotEmpty(delList)) {
                                        netrdAfterStatisticsTestPlanExecuteMapper.batchDeleteStatistics(delList);
                                    }
                                }
                            }
                        }

                    } else {
                        if (CollectionUtils.isNotEmpty(projectList)) {
                            List<ApiDefinitionDto> distinctList = projectList.stream().collect(
                                    Collectors.collectingAndThen(Collectors.toCollection(
                                            () -> new TreeSet<>(Comparator.comparing(o -> o.getProjectId()))), ArrayList::new));
                            List<String> apiList = distinctList.stream().map(ApiDefinitionDto::getProjectId).collect(Collectors.toList());
                            List<StatisticsTestPlanExecute> delList = new ArrayList<>();
                            for (String projectId : apiList) {
                                ApiDefinitionExample apiDefinitionExample = new ApiDefinitionExample();
                                apiDefinitionExample.createCriteria().andProjectIdEqualTo(projectId);
                                List<String> apiProjectIds = apiDefinitionMapper.selectByExample(apiDefinitionExample).stream().map(ApiDefinition::getId).collect(Collectors.toList());
                                NetrdCollectionStatisticsTestPlanExecuteExample statisticsTestPlanExecuteExample = new NetrdCollectionStatisticsTestPlanExecuteExample();
                                statisticsTestPlanExecuteExample.createCriteria().andProjectIdEqualTo(projectId);
                                List<StatisticsTestPlanExecute> statisticsTestPlanExecutes = netrdCollectionStatisticsTestPlanExecuteMapper.selectByExample(statisticsTestPlanExecuteExample);
                                if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)) {
                                    for (StatisticsTestPlanExecute statisticsTestPlanExecute : statisticsTestPlanExecutes) {
                                        if (!apiProjectIds.contains(statisticsTestPlanExecute.getApiId())) {
                                            delList.add(statisticsTestPlanExecute);
                                        }
                                    }
                                    if (CollectionUtils.isNotEmpty(delList)) {
                                        netrdCollectionStatisticsTestPlanExecuteMapper.batchDeleteStatistics(delList);
                                    }
                                }
                            }
                        }

                    }
                    break;
                case SHRDC_COLLECTION:
                    if (execTime > HALF_NEXT_STATISTIC) {
                        if (CollectionUtils.isNotEmpty(projectList)) {
                            List<ApiDefinitionDto> distinctList = projectList.stream().collect(
                                    Collectors.collectingAndThen(Collectors.toCollection(
                                            () -> new TreeSet<>(Comparator.comparing(o -> o.getProjectId()))), ArrayList::new));
                            List<String> apiList = distinctList.stream().map(ApiDefinitionDto::getProjectId).collect(Collectors.toList());
                            List<StatisticsTestPlanExecute> delList = new ArrayList<>();
                            for (String projectId : apiList) {
                                ApiDefinitionExample apiDefinitionExample = new ApiDefinitionExample();
                                apiDefinitionExample.createCriteria().andProjectIdEqualTo(projectId);
                                List<String> apiProjectIds = apiDefinitionMapper.selectByExample(apiDefinitionExample).stream().map(ApiDefinition::getId).collect(Collectors.toList());
                                ShrdcAfterStatisticsTestPlanExecuteExample statisticsTestPlanExecuteExample = new ShrdcAfterStatisticsTestPlanExecuteExample();
                                statisticsTestPlanExecuteExample.createCriteria().andProjectIdEqualTo(projectId);
                                List<StatisticsTestPlanExecute> statisticsTestPlanExecutes = shrdcAfterStatisticsTestPlanExecuteMapper.selectByExample(statisticsTestPlanExecuteExample);
                                if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)) {
                                    for (StatisticsTestPlanExecute statisticsTestPlanExecute : statisticsTestPlanExecutes) {
                                        if (!apiProjectIds.contains(statisticsTestPlanExecute.getApiId())) {
                                            delList.add(statisticsTestPlanExecute);
                                        }
                                    }
                                    if (CollectionUtils.isNotEmpty(delList)) {
                                        shrdcAfterStatisticsTestPlanExecuteMapper.batchDeleteStatistics(delList);
                                    }
                                }
                            }
                        }

                    } else {
                        if (CollectionUtils.isNotEmpty(projectList)) {
                            List<ApiDefinitionDto> distinctList = projectList.stream().collect(
                                    Collectors.collectingAndThen(Collectors.toCollection(
                                            () -> new TreeSet<>(Comparator.comparing(o -> o.getProjectId()))), ArrayList::new));
                            List<String> apiList = distinctList.stream().map(ApiDefinitionDto::getProjectId).collect(Collectors.toList());
                            List<StatisticsTestPlanExecute> delList = new ArrayList<>();
                            for (String projectId : apiList) {
                                ApiDefinitionExample apiDefinitionExample = new ApiDefinitionExample();
                                apiDefinitionExample.createCriteria().andProjectIdEqualTo(projectId);
                                List<String> apiProjectIds = apiDefinitionMapper.selectByExample(apiDefinitionExample).stream().map(ApiDefinition::getId).collect(Collectors.toList());
                                ShrdcCollectionStatisticsTestPlanExecuteExample statisticsTestPlanExecuteExample = new ShrdcCollectionStatisticsTestPlanExecuteExample();
                                statisticsTestPlanExecuteExample.createCriteria().andProjectIdEqualTo(projectId);
                                List<StatisticsTestPlanExecute> statisticsTestPlanExecutes = shrdcCollectionStatisticsTestPlanExecuteMapper.selectByExample(statisticsTestPlanExecuteExample);
                                if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)) {
                                    for (StatisticsTestPlanExecute statisticsTestPlanExecute : statisticsTestPlanExecutes) {
                                        if (!apiProjectIds.contains(statisticsTestPlanExecute.getApiId())) {
                                            delList.add(statisticsTestPlanExecute);
                                        }
                                    }
                                    if (CollectionUtils.isNotEmpty(delList)) {
                                        shrdcCollectionStatisticsTestPlanExecuteMapper.batchDeleteStatistics(delList);
                                    }
                                }
                            }
                        }

                    }
                    break;
                case WLCP_COLLECTION_TOB:
                    if (execTime > HALF_NEXT_STATISTIC) {
                        if (CollectionUtils.isNotEmpty(projectList)) {
                            List<ApiDefinitionDto> distinctList = projectList.stream().collect(
                                    Collectors.collectingAndThen(Collectors.toCollection(
                                            () -> new TreeSet<>(Comparator.comparing(o -> o.getProjectId()))), ArrayList::new));
                            List<String> apiList = distinctList.stream().map(ApiDefinitionDto::getProjectId).collect(Collectors.toList());
                            List<StatisticsTestPlanExecute> delList = new ArrayList<>();
                            for (String projectId : apiList) {
                                ApiDefinitionExample apiDefinitionExample = new ApiDefinitionExample();
                                apiDefinitionExample.createCriteria().andProjectIdEqualTo(projectId);
                                List<String> apiProjectIds = apiDefinitionMapper.selectByExample(apiDefinitionExample).stream().map(ApiDefinition::getId).collect(Collectors.toList());
                                WlcptobAfterStatisticsTestPlanExecuteExample statisticsTestPlanExecuteExample = new WlcptobAfterStatisticsTestPlanExecuteExample();
                                statisticsTestPlanExecuteExample.createCriteria().andProjectIdEqualTo(projectId);
                                List<StatisticsTestPlanExecute> statisticsTestPlanExecutes = wlcptobAfterStatisticsTestPlanExecuteMapper.selectByExample(statisticsTestPlanExecuteExample);
                                if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)) {
                                    for (StatisticsTestPlanExecute statisticsTestPlanExecute : statisticsTestPlanExecutes) {
                                        if (!apiProjectIds.contains(statisticsTestPlanExecute.getApiId())) {
                                            delList.add(statisticsTestPlanExecute);
                                        }
                                    }
                                    if (CollectionUtils.isNotEmpty(delList)) {
                                        wlcptobAfterStatisticsTestPlanExecuteMapper.batchDeleteStatistics(delList);
                                    }
                                }
                            }
                        }

                    } else {
                        if (CollectionUtils.isNotEmpty(projectList)) {
                            List<ApiDefinitionDto> distinctList = projectList.stream().collect(
                                    Collectors.collectingAndThen(Collectors.toCollection(
                                            () -> new TreeSet<>(Comparator.comparing(o -> o.getProjectId()))), ArrayList::new));
                            List<String> apiList = distinctList.stream().map(ApiDefinitionDto::getProjectId).collect(Collectors.toList());
                            List<StatisticsTestPlanExecute> delList = new ArrayList<>();
                            for (String projectId : apiList) {
                                ApiDefinitionExample apiDefinitionExample = new ApiDefinitionExample();
                                apiDefinitionExample.createCriteria().andProjectIdEqualTo(projectId);
                                List<String> apiProjectIds = apiDefinitionMapper.selectByExample(apiDefinitionExample).stream().map(ApiDefinition::getId).collect(Collectors.toList());
                                WlcptobStatisticsTestPlanExecuteExample statisticsTestPlanExecuteExample = new WlcptobStatisticsTestPlanExecuteExample();
                                statisticsTestPlanExecuteExample.createCriteria().andProjectIdEqualTo(projectId);
                                List<StatisticsTestPlanExecute> statisticsTestPlanExecutes = wlcptobStatisticsTestPlanExecuteMapper.selectByExample(statisticsTestPlanExecuteExample);
                                if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)) {
                                    for (StatisticsTestPlanExecute statisticsTestPlanExecute : statisticsTestPlanExecutes) {
                                        if (!apiProjectIds.contains(statisticsTestPlanExecute.getApiId())) {
                                            delList.add(statisticsTestPlanExecute);
                                        }
                                    }
                                    if (CollectionUtils.isNotEmpty(delList)) {
                                        wlcptobStatisticsTestPlanExecuteMapper.batchDeleteStatistics(delList);
                                    }
                                }
                            }
                        }

                    }
                    break;
                case WLCP_COLLECTION_TOC:
                    if (execTime > HALF_NEXT_STATISTIC) {
                        if (CollectionUtils.isNotEmpty(projectList)) {
                            List<ApiDefinitionDto> distinctList = projectList.stream().collect(
                                    Collectors.collectingAndThen(Collectors.toCollection(
                                            () -> new TreeSet<>(Comparator.comparing(o -> o.getProjectId()))), ArrayList::new));
                            List<String> apiList = distinctList.stream().map(ApiDefinitionDto::getProjectId).collect(Collectors.toList());
                            List<StatisticsTestPlanExecute> delList = new ArrayList<>();
                            for (String projectId : apiList) {
                                ApiDefinitionExample apiDefinitionExample = new ApiDefinitionExample();
                                apiDefinitionExample.createCriteria().andProjectIdEqualTo(projectId);
                                List<String> apiProjectIds = apiDefinitionMapper.selectByExample(apiDefinitionExample).stream().map(ApiDefinition::getId).collect(Collectors.toList());
                                WlcptocAfterStatisticsTestPlanExecuteExample statisticsTestPlanExecuteExample = new WlcptocAfterStatisticsTestPlanExecuteExample();
                                statisticsTestPlanExecuteExample.createCriteria().andProjectIdEqualTo(projectId);
                                List<StatisticsTestPlanExecute> statisticsTestPlanExecutes = wlcptocAfterStatisticsTestPlanExecuteMapper.selectByExample(statisticsTestPlanExecuteExample);
                                if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)) {
                                    for (StatisticsTestPlanExecute statisticsTestPlanExecute : statisticsTestPlanExecutes) {
                                        if (!apiProjectIds.contains(statisticsTestPlanExecute.getApiId())) {
                                            delList.add(statisticsTestPlanExecute);
                                        }
                                    }
                                    if (CollectionUtils.isNotEmpty(delList)) {
                                        wlcptocAfterStatisticsTestPlanExecuteMapper.batchDeleteStatistics(delList);
                                    }
                                }
                            }
                        }
                    } else {
                        if (CollectionUtils.isNotEmpty(projectList)) {
                            List<ApiDefinitionDto> distinctList = projectList.stream().collect(
                                    Collectors.collectingAndThen(Collectors.toCollection(
                                            () -> new TreeSet<>(Comparator.comparing(o -> o.getProjectId()))), ArrayList::new));
                            List<String> apiList = distinctList.stream().map(ApiDefinitionDto::getProjectId).collect(Collectors.toList());
                            List<StatisticsTestPlanExecute> delList = new ArrayList<>();
                            for (String projectId : apiList) {
                                ApiDefinitionExample apiDefinitionExample = new ApiDefinitionExample();
                                apiDefinitionExample.createCriteria().andProjectIdEqualTo(projectId);
                                List<String> apiProjectIds = apiDefinitionMapper.selectByExample(apiDefinitionExample).stream().map(ApiDefinition::getId).collect(Collectors.toList());
                                WlcptocStatisticsTestPlanExecuteExample statisticsTestPlanExecuteExample = new WlcptocStatisticsTestPlanExecuteExample();
                                statisticsTestPlanExecuteExample.createCriteria().andProjectIdEqualTo(projectId);
                                List<StatisticsTestPlanExecute> statisticsTestPlanExecutes = wlcptocStatisticsTestPlanExecuteMapper.selectByExample(statisticsTestPlanExecuteExample);
                                if (CollectionUtils.isNotEmpty(statisticsTestPlanExecutes)) {
                                    for (StatisticsTestPlanExecute statisticsTestPlanExecute : statisticsTestPlanExecutes) {
                                        if (!apiProjectIds.contains(statisticsTestPlanExecute.getApiId())) {
                                            delList.add(statisticsTestPlanExecute);
                                        }
                                    }
                                    if (CollectionUtils.isNotEmpty(delList)) {
                                        wlcptocStatisticsTestPlanExecuteMapper.batchDeleteStatistics(delList);
                                    }
                                }
                            }
                        }
                    }
                    break;
                default:
                    break;
            }
        }

    }
}

