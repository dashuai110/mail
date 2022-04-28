package com.citc.reporting.service;

import com.citc.reporting.dao.entity.*;
import com.citc.reporting.dao.mapper.primary.ApiTestCaseMapper;
import com.citc.reporting.dao.mapper.primary.OrganizationMapper;
import com.citc.reporting.dao.mapper.primary.ProjectMapper;
import com.citc.reporting.dao.mapper.primary.WorkspaceMapper;
import com.citc.reporting.dao.mapper.secondary.ApiCaseCountIdMapper;
import com.citc.reporting.dao.mapper.secondary.StatisticsTestPlanApiCaseExecuteMapper;
import com.citc.reporting.dto.ApiCaseDto;
import com.google.common.collect.Lists;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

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
    StatisticsTestPlanApiCaseExecuteMapper statisticsTestPlanApiCaseExecuteMapper;

    private static final int BATH_INSERT_NUM = 100;


    public void execute() {
        //先删除存量表内数据
        apiCaseCountIdMapper.deleteByExample(null);
        //查询所有项目及对应的组织名称
        List<ApiCaseDto> apiCaseDtoList = new ArrayList<>();
        List<ApiTestCase> apiTestCaseList = apiTestCaseMapper.selectByExample(null);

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

        List<String> apiCaseList = new ArrayList<>();
        for (ApiCaseDto apiCaseDto : apiCaseDtoList) {
            apiCaseList.add(apiCaseDto.getApiCaseId());
        }
        if (CollectionUtils.isNotEmpty(apiCaseList)) {
            List<StatisticsTestPlanApiCaseExecute> delList = new ArrayList<>();
            List<StatisticsTestPlanApiCaseExecute> statisticsTestPlanApiCaseExecutes = statisticsTestPlanApiCaseExecuteMapper.selectByExample(null);
            for (StatisticsTestPlanApiCaseExecute statisticsTestPlanApiCaseExecute : statisticsTestPlanApiCaseExecutes) {
                if (!apiCaseList.contains(statisticsTestPlanApiCaseExecute.getApiCaseId())) {
                    delList.add(statisticsTestPlanApiCaseExecute);
                }
            }

            // 批量删除
            if (CollectionUtils.isNotEmpty(delList)) {
                statisticsTestPlanApiCaseExecuteMapper.batchDeleteStatistics(delList);
            }
        }
    }
}

