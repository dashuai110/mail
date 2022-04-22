package com.citc.reporting.service;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.citc.reporting.dao.entity.ApiScenario;
import com.citc.reporting.dao.entity.Organization;
import com.citc.reporting.dao.entity.Project;
import com.citc.reporting.dao.entity.StatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.TestPlan;
import com.citc.reporting.dao.entity.TestPlanReport;
import com.citc.reporting.dao.entity.TestPlanReportData;
import com.citc.reporting.dao.entity.Workspace;
import com.citc.reporting.dao.example.TestPlanExample;
import com.citc.reporting.dao.example.TestPlanReportDataExample;
import com.citc.reporting.dao.example.TestPlanReportExample;
import com.citc.reporting.dao.mapper.primary.ApiScenarioMapper;
import com.citc.reporting.dao.mapper.primary.OrganizationMapper;
import com.citc.reporting.dao.mapper.primary.ProjectMapper;
import com.citc.reporting.dao.mapper.primary.TestPlanMapper;
import com.citc.reporting.dao.mapper.primary.TestPlanReportDataMapper;
import com.citc.reporting.dao.mapper.primary.TestPlanReportMapper;
import com.citc.reporting.dao.mapper.primary.WorkspaceMapper;
import com.citc.reporting.dao.mapper.secondary.StatisticsTestPlanApiCaseExecuteMapper;
import com.citc.reporting.dto.ProjectDTO;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class TestPlanApiCaseExecuteService {

    @Resource
    private ProjectMapper projectMapper;

    @Resource
    private WorkspaceMapper workspaceMapper;

    @Resource
    private OrganizationMapper organizationMapper;

    @Resource
    private TestPlanMapper testPlanMapper;

    @Resource
    private ApiScenarioMapper apiScenarioMapper;

    @Resource
    private TestPlanReportMapper testPlanReportMapper;

    @Resource
    private TestPlanReportDataMapper testPlanReportDataMapper;

    @Resource
    private StatisticsTestPlanApiCaseExecuteMapper statisticsTestPlanApiCaseExecuteMapper;

    //每页查询条数
    private static final int PAGE_SIZE = 200;

    public void testPlanApiCase() {
        //查询所有项目及对应的组织名称
        List<ProjectDTO> projectDTOList = new ArrayList<>();
        List<Project> projects = projectMapper.selectByExample(null);
        //获取所有工作空间
        Map<String, String> workspaceMap = new HashMap<>();
        Map<String, String> workspaceInfoMap = new HashMap<>();
        List<Workspace> workspaces = workspaceMapper.selectByExample(null);
        for (Workspace workspace : workspaces) {
            workspaceMap.put(workspace.getId(), workspace.getOrganizationId());
            workspaceInfoMap.put(workspace.getId(), workspace.getName());
        }
        //获取所有组织
        Map<String, String> organizationMap = new HashMap<>();
        List<Organization> organizations = organizationMapper.selectByExample(null);
        for (Organization organization : organizations) {
            organizationMap.put(organization.getId(), organization.getName());
        }
        //根据项目id 查询项目对应的组织名称
        for (Project project : projects) {
            String organizationId = workspaceMap.get(project.getWorkspaceId());
            String organizationName = organizationMap.get(organizationId);
            ProjectDTO projectDTO = new ProjectDTO();
            projectDTO.setId(project.getId());
            projectDTO.setName(project.getName());
            projectDTO.setOrganizationName(organizationName);
            projectDTO.setOrganizationId(organizationId);
            projectDTO.setWorkspaceId(project.getWorkspaceId());
            projectDTO.setWorkspaceName(workspaceInfoMap.get(project.getWorkspaceId()));
            projectDTOList.add(projectDTO);
        }
        //项目为空则结束任务
        if (CollectionUtils.isEmpty(projectDTOList)) {
            return;
        }

        long endTime = System.currentTimeMillis();
        //获取22年3月1日的毫秒值
        long startTime = 1646064000000L;

        for (ProjectDTO projectDTO : projectDTOList) {
            //查询每个项目下所对应的所有的测试计划信息
            TestPlanExample testPlanExample = new TestPlanExample();
            testPlanExample.createCriteria().andProjectIdEqualTo(projectDTO.getId());
            List<TestPlan> testPlanList = testPlanMapper.selectByExample(testPlanExample);
            if (CollectionUtils.isEmpty(testPlanList)) {
                continue;
            }


            for (TestPlan testPlan : testPlanList) {
                //根据测试计划id 分页查询一天内新增的测试报告信息
                TestPlanReportExample testPlanReportExample = new TestPlanReportExample();
                testPlanReportExample.createCriteria().andTestPlanIdEqualTo(testPlan.getId()).andStartTimeBetween(startTime, endTime);
                long reportCount = testPlanReportMapper.countByExample(testPlanReportExample);
                if (reportCount <= 0) {
                    continue;
                }
                int pageNum = 1;
                //得出分页查询次数
                int findNum;
                if ((((int) reportCount) % PAGE_SIZE) == 0) {
                    findNum = ((int) reportCount) / PAGE_SIZE;
                } else {
                    findNum = ((int) reportCount) / PAGE_SIZE + 1;
                }

                for (int i = 0; i < findNum; i++) {
                    PageInfo<TestPlanReport> pageInfo = PageHelper.startPage(pageNum, PAGE_SIZE).doSelectPageInfo(
                            () -> testPlanReportMapper.selectByExample(testPlanReportExample));
                    pageNum++;
                    List<TestPlanReport> testPlanReportList = pageInfo.getList();
                    if (CollectionUtils.isNotEmpty(testPlanReportList)) {
                        List<StatisticsTestPlanApiCaseExecute> saveList = new ArrayList<>();
                        for (TestPlanReport testPlanReport : testPlanReportList) {
                            //设置测试计划关联的场景中api及case数量
                            setRelevanceApiCaseInfo(testPlanReport, saveList, projectDTO);
                        }
                        //批量入库
                        if (CollectionUtils.isNotEmpty(saveList)){
                            statisticsTestPlanApiCaseExecuteMapper.bathInsertStatisticsTestPlanApiCaseExecute(saveList);
                        }
                    }
                }
            }
        }
    }

    //统计测试报告结果中  关联apiCase及场景包含apiCase
    private void setRelevanceApiCaseInfo(TestPlanReport testPlanReport, List<StatisticsTestPlanApiCaseExecute> saveList, ProjectDTO projectDTO) {
        //查询测试计划报告对应的报告详情数据
        TestPlanReportDataExample example = new TestPlanReportDataExample();
        example.createCriteria().andTestPlanReportIdEqualTo(testPlanReport.getId());
        List<TestPlanReportData> reportDataList = testPlanReportDataMapper.selectByExampleWithBLOBs(example);

         List<String> scenarioInfoList = null;
        List<String> apiCaseInfoList = null;
        //获取测试报告数据及缺陷数
        if (CollectionUtils.isNotEmpty(reportDataList)) {
            TestPlanReportData testPlanReportData = reportDataList.get(0);
            if (StringUtils.isNotEmpty(testPlanReportData.getScenarioInfo())) {
                scenarioInfoList = JSON.parseObject(testPlanReportData.getScenarioInfo(), List.class);
            }

            if (StringUtils.isNotEmpty(testPlanReportData.getApiCaseInfo())) {
                apiCaseInfoList = JSON.parseObject(testPlanReportData.getApiCaseInfo(), List.class);
            }
        }

        if (CollectionUtils.isNotEmpty(scenarioInfoList)) {
            for (String scenarioId : scenarioInfoList) {
                //查询测试计划关联场景的详细信息
                ApiScenario apiScenario = apiScenarioMapper.selectByPrimaryKey(scenarioId);
                //记录场景信息
                if (apiScenario == null) {
                    continue;
                }
                //获取场景中关联的case
                String scenarioDefinition = apiScenario.getScenarioDefinition();
                JSONObject element = JSON.parseObject(scenarioDefinition);
                if (element != null && StringUtils.isNotEmpty(element.getString("hashTree"))) {
                    ObjectMapper mapper = new ObjectMapper();
                    mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
                    LinkedList<JSONObject> elements = null;
                    try {
                        elements = mapper.readValue(element.getString("hashTree"),
                                new TypeReference<LinkedList<JSONObject>>() {
                                });
                    } catch (JsonProcessingException e) {
                        e.printStackTrace();
                    }
                    if (CollectionUtils.isEmpty(elements)) {
                        continue;
                    }
                    //获取到场景关联的每个步骤
                    for (JSONObject jsonObject : elements) {
                        getApiCaseInfo(jsonObject,testPlanReport, saveList, projectDTO);
                    }
                }
            }
        }
        //查询测试计划关联用例 并查询关联apiId添加到set集合
        if (CollectionUtils.isNotEmpty(apiCaseInfoList)) {
            for (String apiCaseId : apiCaseInfoList) {
                addTestPlanExecute(apiCaseId,testPlanReport,saveList,projectDTO);
            }
        }
    }

    //解析场景中步骤  及嵌套场景递归添加
    private void getApiCaseInfo(JSONObject jsonObject, TestPlanReport testPlanReport, List<StatisticsTestPlanApiCaseExecute> saveList, ProjectDTO projectDTO) {
        if (StringUtils.isNotEmpty(jsonObject.getString("type"))
                && StringUtils.isNotEmpty(jsonObject.getString("id"))
                && "HTTPSamplerProxy".equals(jsonObject.getString("type"))
                && "CASE".equals(jsonObject.getString("refType"))){
                addTestPlanExecute(jsonObject.getString("id"),testPlanReport,saveList,projectDTO);
        } else if (StringUtils.isNotEmpty(jsonObject.getString("type"))
                && StringUtils.isNotEmpty(jsonObject.getString("id"))
                && "scenario".equals(jsonObject.getString("type"))){
            //递归添加统计结果集
            JSONArray scenarioArray = jsonObject.getJSONArray("hashTree");
            if (CollectionUtils.isNotEmpty(scenarioArray)){
                for (Object step : scenarioArray) {
                    getApiCaseInfo(JSONObject.parseObject(JSONObject.toJSONString(step)),testPlanReport,saveList,projectDTO);
                }
            }
        }
    }

    //将结果添加至最终结果集
    private void addTestPlanExecute(String apiCaseId, TestPlanReport testPlanReport, List<StatisticsTestPlanApiCaseExecute> saveList, ProjectDTO projectDTO) {
        //设置统计信息
        StatisticsTestPlanApiCaseExecute statisticsTestPlanApiCaseExecute = new StatisticsTestPlanApiCaseExecute();
        statisticsTestPlanApiCaseExecute.setId(UUID.randomUUID().toString());
        statisticsTestPlanApiCaseExecute.setProjectId(projectDTO.getId());
        statisticsTestPlanApiCaseExecute.setProjectName(projectDTO.getName());
        statisticsTestPlanApiCaseExecute.setOrganizationName(projectDTO.getOrganizationName());
        statisticsTestPlanApiCaseExecute.setOrganizationId(projectDTO.getOrganizationId());
        statisticsTestPlanApiCaseExecute.setWorkspaceId(projectDTO.getWorkspaceId());
        statisticsTestPlanApiCaseExecute.setWorkspaceName(projectDTO.getWorkspaceName());
        statisticsTestPlanApiCaseExecute.setTestPlanId(testPlanReport.getTestPlanId());
        statisticsTestPlanApiCaseExecute.setExecTime(testPlanReport.getStartTime());
        statisticsTestPlanApiCaseExecute.setApiCaseId(apiCaseId);
        saveList.add(statisticsTestPlanApiCaseExecute);
    }

}
