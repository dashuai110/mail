package com.citc.reporting.service;

import com.citc.reporting.dao.entity.*;
import com.citc.reporting.dao.mapper.primary.ApiDefinitionMapper;
import com.citc.reporting.dao.mapper.primary.OrganizationMapper;
import com.citc.reporting.dao.mapper.primary.ProjectMapper;
import com.citc.reporting.dao.mapper.primary.WorkspaceMapper;
import com.citc.reporting.dao.mapper.secondary.ApiCountIdMapper;
import com.citc.reporting.dao.mapper.secondary.StatisticsTestPlanExecuteMapper;
import com.citc.reporting.dto.ApiDefinitionDto;
import com.google.common.collect.Lists;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;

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

    private static final int BATH_INSERT_NUM = 100;

    @Resource
    ApiCountIdMapper apiCountIdMapper;

    @Resource
    StatisticsTestPlanExecuteMapper statisticsTestPlanExecuteMapper;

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
            Project project=projectMapper.selectByPrimaryKey(apiDefinition.getProjectId());
            if (project!=null){
                 workspace = workspaceMapper.selectByPrimaryKey(project.getWorkspaceId());
                 if (workspace!=null){
                     apiDefinitionDto.setWorspaceId(workspace.getId());
                     apiDefinitionDto.setWorspaceName(workspace.getName());
                     organization=organizationMapper.selectByPrimaryKey(workspace.getOrganizationId());
                     if (organization!=null){
                         apiDefinitionDto.setOrganizationId(organization.getId());
                         apiDefinitionDto.setOrganizationName(organization.getName());
                         apiDefinitionDto.setId( UUID.randomUUID().toString());
                         apiDefinitionDto.setApiId(apiDefinition.getId());
                         apiDefinitionDto.setCreateTime(apiDefinition.getCreateTime());
                         apiDefinitionDto.setUpdateTime(apiDefinition.getUpdateTime());
                         apiDefinitionDto.setProjectId(apiDefinition.getProjectId());
                         apiDefinitionDto.setProjectName(apiDefinition.getName());
                         projectList.add(apiDefinitionDto);
                     }
                 }
            }

        }
        //分批次批量入库
        if (CollectionUtils.isNotEmpty(projectList)){
            if (projectList.size()>BATH_INSERT_NUM){
                List<List<ApiDefinitionDto>> partitionList = Lists.partition(projectList, BATH_INSERT_NUM);
                for (List<ApiDefinitionDto> statisticsProjectInfos : partitionList) {
                    apiCountIdMapper.bathInsertStatisticsProjectInfo(statisticsProjectInfos);
                }
            }else {
                apiCountIdMapper.bathInsertStatisticsProjectInfo(projectList);
            }
        }

        //
        List<String> idList = new ArrayList<>();
        for (ApiDefinitionDto apiDefinitionDto : projectList) {
            idList.add(apiDefinitionDto.getApiId());
        }
        if (!CollectionUtils.isEmpty(idList)) {
            List<StatisticsTestPlanExecute> delStatisticsTestPlanExecuteList = new ArrayList<>();
            List<StatisticsTestPlanExecute> statisticsTestPlanExecutes = statisticsTestPlanExecuteMapper.selectByExample(null);
            for (StatisticsTestPlanExecute statisticsTestPlanExecute : statisticsTestPlanExecutes) {
                if (!idList.contains(statisticsTestPlanExecute.getApiId())) {
                    delStatisticsTestPlanExecuteList.add(statisticsTestPlanExecute);
                }
            }

            // 批量删除
            if (CollectionUtils.isNotEmpty(delStatisticsTestPlanExecuteList)){
                statisticsTestPlanExecuteMapper.batchDeleteStatistics(delStatisticsTestPlanExecuteList);
            }
        }
    }
}

