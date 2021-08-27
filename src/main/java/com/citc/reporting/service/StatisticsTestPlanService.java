package com.citc.reporting.service;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.citc.reporting.dao.entity.ApiScenario;
import com.citc.reporting.dao.entity.ApiTestCase;
import com.citc.reporting.dao.entity.Organization;
import com.citc.reporting.dao.entity.Project;
import com.citc.reporting.dao.entity.StatisticsTestPlan;
import com.citc.reporting.dao.entity.TestPlan;
import com.citc.reporting.dao.entity.TestPlanApiCase;
import com.citc.reporting.dao.entity.TestPlanApiScenario;
import com.citc.reporting.dao.entity.TestPlanReport;
import com.citc.reporting.dao.entity.TestPlanReportData;
import com.citc.reporting.dao.entity.Workspace;
import com.citc.reporting.dao.example.ApiTestCaseExample;
import com.citc.reporting.dao.example.TestPlanApiCaseExample;
import com.citc.reporting.dao.example.TestPlanApiScenarioExample;
import com.citc.reporting.dao.example.TestPlanExample;
import com.citc.reporting.dao.example.TestPlanReportDataExample;
import com.citc.reporting.dao.example.TestPlanReportExample;
import com.citc.reporting.dao.mapper.primary.ApiScenarioMapper;
import com.citc.reporting.dao.mapper.primary.ApiTestCaseMapper;
import com.citc.reporting.dao.mapper.primary.OrganizationMapper;
import com.citc.reporting.dao.mapper.primary.ProjectMapper;
import com.citc.reporting.dao.mapper.primary.TestPlanApiCaseMapper;
import com.citc.reporting.dao.mapper.primary.TestPlanApiScenarioMapper;
import com.citc.reporting.dao.mapper.secondary.StatisticsTestPlanMapper;
import com.citc.reporting.dao.mapper.primary.TestPlanMapper;
import com.citc.reporting.dao.mapper.primary.TestPlanReportDataMapper;
import com.citc.reporting.dao.mapper.primary.TestPlanReportMapper;
import com.citc.reporting.dao.mapper.primary.WorkspaceMapper;
import com.citc.reporting.dao.pojo.Issues;
import com.citc.reporting.dto.ProjectDTO;
import com.citc.reporting.dto.TestCaseReportAdvanceStatusResultDTO;
import com.citc.reporting.dto.TestCaseReportStatusResultDTO;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;


@Service
public class StatisticsTestPlanService {

    @Resource
    private ProjectMapper projectMapper;

    @Resource
    private TestPlanReportMapper testPlanReportMapper;

    @Resource
    private TestPlanReportDataMapper testPlanReportDataMapper;

    @Resource
    private StatisticsTestPlanMapper statisticsTestPlanMapper;

    @Resource
    private WorkspaceMapper workspaceMapper;

    @Resource
    private OrganizationMapper organizationMapper;

    @Resource
    private TestPlanMapper testPlanMapper;

    @Resource
    private ApiScenarioMapper apiScenarioMapper;

    @Resource
    private ApiTestCaseMapper apiTestCaseMapper;

    @Resource
    private TestPlanApiScenarioMapper testPlanApiScenarioMapper;

    @Resource
    private TestPlanApiCaseMapper testPlanApiCaseMapper;


    private static final String PASS = "Pass";

    private static final String FAILURE = "Failure";

    private static final String SKIP = "Skip";

    //每页查询条数
    private static final int PAGE_SIZE = 200;

    //批量入库条数
    private static final int BATH_INSERT_NUM = 100;

    /**
     * 每日统计-测试计划执行信息
     */
//    @Transactional(rollbackFor = Exception.class)
//    public void execute() {
//        //查询所有项目及对应的组织名称
//        List<ProjectDTO> projectDTOList = new ArrayList<>();
//        List<Project> projects = projectMapper.selectByExample(null);
//        //获取所有工作空间
//        Map<String, String> workspaceMap = new HashMap<>();
//        List<Workspace> workspaces = workspaceMapper.selectByExample(null);
//        for (Workspace workspace : workspaces) {
//            workspaceMap.put(workspace.getId(), workspace.getOrganizationId());
//        }
//        //获取所有组织
//        Map<String, String> organizationMap = new HashMap<>();
//        List<Organization> organizations = organizationMapper.selectByExample(null);
//        for (Organization organization : organizations) {
//            organizationMap.put(organization.getId(), organization.getName());
//        }
//        //根据项目id 查询项目对应的组织名称
//        for (Project project : projects) {
//            String organizationId = workspaceMap.get(project.getWorkspaceId());
//            String organizationName = organizationMap.get(organizationId);
//            ProjectDTO projectDTO = new ProjectDTO();
//            projectDTO.setId(project.getId());
//            projectDTO.setName(project.getName());
//            projectDTO.setOrganizationName(organizationName);
//            projectDTO.setOrganizationId(organizationId);
//            projectDTOList.add(projectDTO);
//        }
//        //项目为空则结束任务
//        if (CollectionUtils.isEmpty(projectDTOList)) {
//            return;
//        }
//        //获取当天0点的毫秒值
//        Calendar calendar = Calendar.getInstance();
//        calendar.setTime(new Date());
//        calendar.set(Calendar.HOUR_OF_DAY, 0);
//        calendar.set(Calendar.MINUTE, 0);
//        calendar.set(Calendar.SECOND, 0);
//        long endTime = calendar.getTimeInMillis();
//        //获取1天前的毫秒值
//        long startTime = endTime - 24 * 60 * 60 * 1000L;
//        //查询每个项目对应测试报告数据
//        for (ProjectDTO projectDTO : projectDTOList) {
//            //查询每个项目下所对应的所有的测试计划信息
//            TestPlanExample testPlanExample = new TestPlanExample();
//            testPlanExample.createCriteria().andProjectIdEqualTo(projectDTO.getId());
//            List<TestPlan> testPlanList = testPlanMapper.selectByExample(testPlanExample);
//            if (CollectionUtils.isEmpty(testPlanList)) {
//                continue;
//            }
//            //创建项目中-关联测试计划-关联api执行数量的集合
//            Set<String> uniqueApiSet = new HashSet<>();
//            //查询该项目下所有的case信息
//            ApiTestCaseExample apiTestCaseExample = new ApiTestCaseExample();
//            apiTestCaseExample.createCriteria().andProjectIdEqualTo(projectDTO.getId());
//            List<ApiTestCase> apiTestCaseList = apiTestCaseMapper.selectByExample(apiTestCaseExample);
//            Map<String,String> caseMap = new HashMap<>();
//            if (CollectionUtils.isNotEmpty(apiTestCaseList)) {
//                for (ApiTestCase apiTestCase : apiTestCaseList) {
//                    caseMap.put(apiTestCase.getId(),apiTestCase.getApiDefinitionId());
//                }
//            }
//            for (TestPlan testPlan : testPlanList) {
//                //根据测试计划id 分页查询一天内新增的测试报告信息
//                TestPlanReportExample testPlanReportExample = new TestPlanReportExample();
//                testPlanReportExample.createCriteria().andTestPlanIdEqualTo(testPlan.getId()).andStartTimeBetween(startTime, endTime);
//                long reportCount = testPlanReportMapper.countByExample(testPlanReportExample);
//                if (reportCount <= 0) {
//                    continue;
//                }
//                int pageNum = 1;
//                //得出分页查询次数
//                int findNum = ((int) reportCount) / PAGE_SIZE + 1;
//                for (int i = 0; i < findNum; i++) {
//                    PageInfo<TestPlanReport> pageInfo = PageHelper.startPage(pageNum, PAGE_SIZE).doSelectPageInfo(
//                            () -> testPlanReportMapper.selectByExample(testPlanReportExample));
//                    pageNum++;
//                    List<TestPlanReport> testPlanReportList = pageInfo.getList();
//                    if (CollectionUtils.isNotEmpty(testPlanReportList)) {
//                        //项目测试计划执行数据不为空  设置统计信息
//                        List<StatisticsTestPlan> statisticsTestPlanList = new ArrayList<>();
//                        for (TestPlanReport testPlanReport : testPlanReportList) {
//                            StatisticsTestPlan statisticsTestPlan = new StatisticsTestPlan();
//                            //设置id
//                            statisticsTestPlan.setId(UUID.randomUUID().toString());
//                            //设置项目名称
//                            statisticsTestPlan.setProjectName(projectDTO.getName());
//                            //设置组织名称
//                            statisticsTestPlan.setOrganizationName(projectDTO.getOrganizationName());
//                            //设置测试计划名称
//                            statisticsTestPlan.setTestPlanName(testPlanReport.getName().substring(0, testPlanReport.getName().indexOf("-")));
//                            //设置测试计划报告名称
//                            statisticsTestPlan.setTestPlanReportName(testPlanReport.getName());
//                            //设置执行类型
//                            statisticsTestPlan.setTriggerMode(testPlanReport.getTriggerMode());
//                            //设置执行开始时间
//                            statisticsTestPlan.setStartTime(new Date(testPlanReport.getStartTime()));
//                            //设置执行结束时间
//                            statisticsTestPlan.setEndTime(new Date(testPlanReport.getEndTime()));
//                            //设置测试计划执行信息中的具体执行结果及缺陷数量
////                            setTestPlanReportCountInfo(statisticsTestPlan, testPlanReport);
//                            //设置测试计划关联的场景中api及case数量
//                            setScenarioRelevanceApiAndCaseNum(statisticsTestPlan,testPlanReport,uniqueApiSet,caseMap);
//                            //加入入库集合
//                            statisticsTestPlanList.add(statisticsTestPlan);
//                        }
//                        //分批次批量入库
//                        if (!CollectionUtils.isEmpty(statisticsTestPlanList)) {
//                            if (statisticsTestPlanList.size() > BATH_INSERT_NUM) {
//                                List<List<StatisticsTestPlan>> partitionList = Lists.partition(statisticsTestPlanList, BATH_INSERT_NUM);
//                                for (List<StatisticsTestPlan> statisticsTestPlans : partitionList) {
//                                    statisticsTestPlanMapper.bathInsertStatisticsTestPlan(statisticsTestPlans);
//                                }
//                            } else {
//                                statisticsTestPlanMapper.bathInsertStatisticsTestPlan(statisticsTestPlanList);
//                            }
//                        }
//                    }
//                }
//            }
//            //将api执行次数入库
//            StatisticsApiDefinition statisticsApiDefinition = new StatisticsApiDefinition();
//            statisticsApiDefinition.setId(UUID.randomUUID().toString());
//            statisticsApiDefinition.setOrganizationName(projectDTO.getOrganizationName());
//            statisticsApiDefinition.setProjectName(projectDTO.getName());
//            statisticsApiDefinition.setProjectId(projectDTO.getId());
//            if (CollectionUtils.isNotEmpty(uniqueApiSet)){
//                statisticsApiDefinition.setApiDefinitionExecuteNum(uniqueApiSet.size());
//            }else {
//                statisticsApiDefinition.setApiDefinitionExecuteNum(0);
//            }
//            statisticsApiDefinition.setCreateTime(System.currentTimeMillis());
//            statisticsApiDefinitionMapper.insert(statisticsApiDefinition);
//        }
//    }
    /**
    * 每日统计-测试计划执行信息
    */
    @Transactional(rollbackFor = Exception.class)
    public void execute() {
        //查询所有项目及对应的组织名称
        List<ProjectDTO> projectDTOList = new ArrayList<>();
        List<Project> projects = projectMapper.selectByExample(null);
        //获取所有工作空间
        Map<String, String> workspaceMap = new HashMap<>();
        List<Workspace> workspaces = workspaceMapper.selectByExample(null);
        for (Workspace workspace : workspaces) {
            workspaceMap.put(workspace.getId(), workspace.getOrganizationId());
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
            projectDTOList.add(projectDTO);
        }
        //项目为空则结束任务
        if (CollectionUtils.isEmpty(projectDTOList)) {
            return;
        }
        //获取当天0点的毫秒值
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        long endTime = calendar.getTimeInMillis();
        //获取1天前的毫秒值
        long startTime = endTime - 24 * 60 * 60 * 1000L;
        //查询每个项目对应测试报告数据
        for (ProjectDTO projectDTO : projectDTOList) {
            //查询每个项目下所对应的所有的测试计划信息
            TestPlanExample testPlanExample = new TestPlanExample();
            testPlanExample.createCriteria().andProjectIdEqualTo(projectDTO.getId());
            List<TestPlan> testPlanList = testPlanMapper.selectByExample(testPlanExample);
            if (CollectionUtils.isEmpty(testPlanList)) {
                continue;
            }
            //创建项目中-关联测试计划-关联api,case执行数量的集合
            Set<String> uniqueApiSet = new HashSet<>();
            Set<String> uniqueCaseSet = new HashSet<>();
            List<String> scenarioList = new ArrayList<>();
            List<String> testPlanNumList = new ArrayList<>();
            //查询该项目下所有的case信息
            ApiTestCaseExample apiTestCaseExample = new ApiTestCaseExample();
            apiTestCaseExample.createCriteria().andProjectIdEqualTo(projectDTO.getId());
            List<ApiTestCase> apiTestCaseList = apiTestCaseMapper.selectByExample(apiTestCaseExample);
            Map<String,String> caseMap = new HashMap<>();
            if (CollectionUtils.isNotEmpty(apiTestCaseList)) {
                for (ApiTestCase apiTestCase : apiTestCaseList) {
                    caseMap.put(apiTestCase.getId(),apiTestCase.getApiDefinitionId());
                }
            }
            //生成该项目下的统计数据
            //项目测试计划执行数据不为空  设置统计信息
            StatisticsTestPlan statisticsTestPlan = new StatisticsTestPlan();
            //设置id
            statisticsTestPlan.setId(UUID.randomUUID().toString());
            //设置项目名称
            statisticsTestPlan.setProjectName(projectDTO.getName());
            //设置组织名称
            statisticsTestPlan.setOrganizationName(projectDTO.getOrganizationName());
            //设置组织id项目id
            statisticsTestPlan.setOrganizationId(projectDTO.getOrganizationId());
            statisticsTestPlan.setProjectId(projectDTO.getId());
            statisticsTestPlan.setCreateTime(endTime-10L);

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
                int findNum = ((int) reportCount) / PAGE_SIZE + 1;
                for (int i = 0; i < findNum; i++) {
                    PageInfo<TestPlanReport> pageInfo = PageHelper.startPage(pageNum, PAGE_SIZE).doSelectPageInfo(
                            () -> testPlanReportMapper.selectByExample(testPlanReportExample));
                    pageNum++;
                    List<TestPlanReport> testPlanReportList = pageInfo.getList();
                    if (CollectionUtils.isNotEmpty(testPlanReportList)) {
                        for (TestPlanReport testPlanReport : testPlanReportList) {
                            //记录测试计划执行id
                            testPlanNumList.add(testPlanReport.getTestPlanId());
                            //设置测试计划关联的场景中api及case数量
                            setScenarioRelevanceApiAndCaseNum(testPlanReport,uniqueApiSet,uniqueCaseSet,caseMap,scenarioList);
                        }
                    }
                }
            }
            //分批次批量入库
            if (CollectionUtils.isNotEmpty(uniqueApiSet)){
                statisticsTestPlan.setApiDefinitionNum(uniqueApiSet.size());
            }else {
                statisticsTestPlan.setApiDefinitionNum(0);
            }
            if (CollectionUtils.isNotEmpty(uniqueCaseSet)){
                statisticsTestPlan.setApiCaseNum(uniqueCaseSet.size());
            }else {
                statisticsTestPlan.setApiCaseNum(0);
            }
            if (CollectionUtils.isNotEmpty(scenarioList)){
                statisticsTestPlan.setScenarioNum(scenarioList.size());
            }else {
                statisticsTestPlan.setScenarioNum(0);
            }
            if (CollectionUtils.isNotEmpty(testPlanNumList)){
                statisticsTestPlan.setTestPlanNum(testPlanNumList.size());
            }else {
                statisticsTestPlan.setTestPlanNum(0);
            }
            statisticsTestPlanMapper.insert(statisticsTestPlan);
        }
    }

    /**
     * 查询测试计划关联的场景中api及case数量
     * @param testPlanReport 测试报告
     * @param uniqueApiSet  api接口集合
     * @param uniqueCaseSet  case接口集合
     * @param caseMap   接口用例集合
     */
    private void setScenarioRelevanceApiAndCaseNum(TestPlanReport testPlanReport, Set<String> uniqueApiSet, Set<String> uniqueCaseSet, Map<String,String> caseMap,List<String> scenarioList) {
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

        if (CollectionUtils.isNotEmpty(scenarioInfoList)){
            for (String scenarioId : scenarioInfoList) {
                //查询测试计划关联场景的详细信息
                ApiScenario apiScenario = apiScenarioMapper.selectByPrimaryKey(scenarioId);
                //记录场景信息
                if (apiScenario == null){
                    continue;
                }
                scenarioList.add(apiScenario.getId());
                //获取场景中关联的api和case
                String scenarioDefinition = apiScenario.getScenarioDefinition();
                JSONObject element = JSON.parseObject(scenarioDefinition);
                if (element != null && StringUtils.isNotEmpty(element.getString("hashTree"))){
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
                    if (CollectionUtils.isEmpty(elements)){
                        continue;
                    }
                    //获取到场景关联的每个步骤
                    for (JSONObject jsonObject : elements) {
                        if (StringUtils.isNotEmpty(jsonObject.getString("refType"))
                                && StringUtils.isNotEmpty(jsonObject.getString("id"))
                                && "API".equals(jsonObject.getString("refType"))){
                            uniqueApiSet.add(jsonObject.getString("id"));
                        }else if (StringUtils.isNotEmpty(jsonObject.getString("refType"))
                                && StringUtils.isNotEmpty(jsonObject.getString("id"))
                                && "CASE".equals(jsonObject.getString("refType"))){
                            String apiId = caseMap.get(jsonObject.getString("id"));
                            if (StringUtils.isNotEmpty(apiId)){
                                uniqueApiSet.add(apiId);
                            }
                            uniqueCaseSet.add(jsonObject.getString("id"));
                        }
                    }
                }
            }
        }
        //查询测试计划关联用例 并查询关联apiId添加到set集合
        if (CollectionUtils.isNotEmpty(apiCaseInfoList)){
            for (String apiCaseId : apiCaseInfoList) {
                if (StringUtils.isNotEmpty(apiCaseId)){
                    uniqueCaseSet.add(apiCaseId);
                    String apiId = caseMap.get(apiCaseId);
                    if (StringUtils.isNotEmpty(apiId)){
                        uniqueApiSet.add(apiId);
                    }
                }
            }
        }
    }


    /**
     * 设置测试计划执行信息中的具体执行结果及缺陷数量
     *
     * @param statisticsTestPlan 统计信息对象
     * @param testPlanReport     测试计划报告对象
     */
//    private void setTestPlanReportCountInfo(StatisticsTestPlan statisticsTestPlan, TestPlanReport testPlanReport) {
//        //查询测试计划报告对应的报告详情数据
//        TestPlanReportDataExample example = new TestPlanReportDataExample();
//        example.createCriteria().andTestPlanReportIdEqualTo(testPlanReport.getId());
//        List<TestPlanReportData> reportDataList = testPlanReportDataMapper.selectByExampleWithBLOBs(example);
//        TestCaseReportAdvanceStatusResultDTO executeResult = null;
//        List<Issues> issuesList = null;
//        //获取测试报告数据及缺陷数
//        if (CollectionUtils.isNotEmpty(reportDataList)) {
//            TestPlanReportData testPlanReportData = reportDataList.get(0);
//            if (StringUtils.isNotEmpty(testPlanReportData.getExecuteResult())) {
//                executeResult = JSON.parseObject(testPlanReportData.getExecuteResult(), TestCaseReportAdvanceStatusResultDTO.class);
//            }
//            if (StringUtils.isNotEmpty(testPlanReportData.getIssuesInfo())) {
//                issuesList = JSON.parseArray(testPlanReportData.getIssuesInfo(), Issues.class);
//            }
//        }
//        if (executeResult != null) {
//            //设置接口用例相关数据
//            List<TestCaseReportStatusResultDTO> apiResultList = executeResult.getApiResult();
//            int apiCaseNum = 0;
//            int successApiCaseNum = 0;
//            int failureApiCaseNum = 0;
//            if (!apiResultList.isEmpty()) {
//                for (TestCaseReportStatusResultDTO statusResultDTO : apiResultList) {
//                    int count = statusResultDTO.getCount();
//                    apiCaseNum += count;
//                    if (PASS.equals(statusResultDTO.getStatus())) {
//                        successApiCaseNum += count;
//                    } else if (FAILURE.equals(statusResultDTO.getStatus())) {
//                        failureApiCaseNum += count;
//                    }
//                }
//            }
//            statisticsTestPlan.setApiCaseNum(apiCaseNum);
//            statisticsTestPlan.setSuccessApiCaseNum(successApiCaseNum);
//            statisticsTestPlan.setFailureApiCaseNum(failureApiCaseNum);
//            if (apiCaseNum > 0) {
//                statisticsTestPlan.setSuccessApiCaseRate((float) successApiCaseNum / apiCaseNum);
//            }
//
//            //设置测试用例相关数据
//            List<TestCaseReportStatusResultDTO> functionalResultList = executeResult.getFunctionalResult();
//            int testCaseNum = 0;
//            int successTestCaseNum = 0;
//            int failureTestCaseNum = 0;
//            int skipTestCaseNum = 0;
//            if (CollectionUtils.isNotEmpty(functionalResultList)) {
//                for (TestCaseReportStatusResultDTO statusResultDTO : functionalResultList) {
//                    int count = statusResultDTO.getCount();
//                    testCaseNum += count;
//                    if (PASS.equals(statusResultDTO.getStatus())) {
//                        successTestCaseNum += count;
//                    } else if (FAILURE.equals(statusResultDTO.getStatus())) {
//                        failureTestCaseNum += count;
//                    } else if (SKIP.equals(statusResultDTO.getStatus())) {
//                        skipTestCaseNum += count;
//                    }
//                }
//            }
//            statisticsTestPlan.setTestCaseNum(testCaseNum);
//            statisticsTestPlan.setSuccessTestCaseNum(successTestCaseNum);
//            statisticsTestPlan.setFailureTestCaseNum(failureTestCaseNum);
//            statisticsTestPlan.setSkipTestCaseNum(skipTestCaseNum);
//            if (testCaseNum > 0) {
//                statisticsTestPlan.setSuccessTestCaseRate((float) successTestCaseNum / testCaseNum);
//            }
//
//            //设置场景测试相关数据
//            List<TestCaseReportStatusResultDTO> scenarioResultList = executeResult.getScenarioResult();
//            int scenarioNum = 0;
//            int successScenarioNum = 0;
//            int failureScenarioNum = 0;
//            if (CollectionUtils.isNotEmpty(scenarioResultList)) {
//                for (TestCaseReportStatusResultDTO statusResultDTO : scenarioResultList) {
//                    int count = statusResultDTO.getCount();
//                    scenarioNum += count;
//                    if (PASS.equals(statusResultDTO.getStatus())) {
//                        successScenarioNum += count;
//                    } else if (FAILURE.equals(statusResultDTO.getStatus())) {
//                        failureScenarioNum += count;
//                    }
//                }
//            }
//            statisticsTestPlan.setScenarioNum(scenarioNum);
//            statisticsTestPlan.setSuccessScenarioNum(successScenarioNum);
//            statisticsTestPlan.setFailureScenarioNum(failureScenarioNum);
//            if (scenarioNum > 0) {
//                statisticsTestPlan.setSuccessScenarioRate((float) successScenarioNum / scenarioNum);
//            }
//
//            //设置性能测试相关数据
//            List<TestCaseReportStatusResultDTO> loadResultList = executeResult.getLoadResult();
//            int loadTestNum = 0;
//            int successLoadTestNum = 0;
//            int failureLoadTestNum = 0;
//            if (CollectionUtils.isNotEmpty(loadResultList)) {
//                for (TestCaseReportStatusResultDTO statusResultDTO : loadResultList) {
//                    int count = statusResultDTO.getCount();
//                    loadTestNum += count;
//                    if (PASS.equals(statusResultDTO.getStatus())) {
//                        successLoadTestNum += count;
//                    } else if (FAILURE.equals(statusResultDTO.getStatus())) {
//                        failureLoadTestNum += count;
//                    }
//                }
//            }
//            statisticsTestPlan.setLoadTestNum(loadTestNum);
//            statisticsTestPlan.setSuccessLoadTestNum(successLoadTestNum);
//            statisticsTestPlan.setFailureLoadTestNum(failureLoadTestNum);
//            if (loadTestNum > 0) {
//                statisticsTestPlan.setSuccessLoadTestRate((float) successLoadTestNum / loadTestNum);
//            }
//        }
//        //设置缺陷数
//        if (CollectionUtils.isNotEmpty(issuesList)) {
//            statisticsTestPlan.setIssuesNum(issuesList.size());
//        }
//    }


    /**
     * 清洗并重置7月25日至8月25日数据
     */
    @Transactional(rollbackFor = Exception.class)
    public void testPlanResetting() {
        //清除数据库数据
        statisticsTestPlanMapper.deleteByExample(null);
        //查询所有项目及对应的组织名称
        List<ProjectDTO> projectDTOList = new ArrayList<>();
        List<Project> projects = projectMapper.selectByExample(null);
        //获取所有工作空间
        Map<String, String> workspaceMap = new HashMap<>();
        List<Workspace> workspaces = workspaceMapper.selectByExample(null);
        for (Workspace workspace : workspaces) {
            workspaceMap.put(workspace.getId(), workspace.getOrganizationId());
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
            projectDTOList.add(projectDTO);
        }
        //项目为空则结束任务
        if (CollectionUtils.isEmpty(projectDTOList)) {
            return;
        }
        //按照新的字段生成规则重置添加7月25日至8月25日数据
        int year= 2021;
        int[] months={6,7};
        int[] date7 = {25,26,27,28,29,30,31};
        int[] date8 = {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25,26};
        //先获取7月25日至8月25日之间开始和结束的毫秒值
        List<Map<String,String>> timeList = new ArrayList<>();
        Calendar calenda = Calendar.getInstance();
        calenda.clear();
        for (int month : months) {
            if (month==6){
                for (int date : date7) {
                    calenda.set(year,month,date);
                    long startTime = calenda.getTimeInMillis();
                    long endTime = startTime + 24 * 60 * 60 * 1000L;
                    Map<String,String> map = new HashMap<>();
                    map.put("startTime", String.valueOf(startTime));
                    map.put("endTime", String.valueOf(endTime));
                    timeList.add(map);
                }
            }else if (month==7){
                for (int date : date8) {
                    calenda.set(year,month,date);
                    long startTime = calenda.getTimeInMillis();
                    long endTime = startTime + 24 * 60 * 60 * 1000L;
                    Map<String,String> map = new HashMap<>();
                    map.put("startTime", String.valueOf(startTime));
                    map.put("endTime", String.valueOf(endTime));
                    timeList.add(map);
                }
            }
        }

        //循环添加数据入库
        for (Map<String, String> map : timeList) {
            //查询每个项目对应测试报告数据
            for (ProjectDTO projectDTO : projectDTOList) {
                //查询每个项目下所对应的所有的测试计划信息
                TestPlanExample testPlanExample = new TestPlanExample();
                testPlanExample.createCriteria().andProjectIdEqualTo(projectDTO.getId());
                List<TestPlan> testPlanList = testPlanMapper.selectByExample(testPlanExample);
                if (CollectionUtils.isEmpty(testPlanList)) {
                    continue;
                }
                //创建项目中-关联测试计划-关联api,case执行数量的集合
                Set<String> uniqueApiSet = new HashSet<>();
                Set<String> uniqueCaseSet = new HashSet<>();
                List<String> scenarioList = new ArrayList<>();
                List<String> testPlanNumList = new ArrayList<>();
                //查询该项目下所有的case信息
                ApiTestCaseExample apiTestCaseExample = new ApiTestCaseExample();
                apiTestCaseExample.createCriteria().andProjectIdEqualTo(projectDTO.getId());
                List<ApiTestCase> apiTestCaseList = apiTestCaseMapper.selectByExample(apiTestCaseExample);
                Map<String,String> caseMap = new HashMap<>();
                if (CollectionUtils.isNotEmpty(apiTestCaseList)) {
                    for (ApiTestCase apiTestCase : apiTestCaseList) {
                        caseMap.put(apiTestCase.getId(),apiTestCase.getApiDefinitionId());
                    }
                }
                //生成该项目下的统计数据
                //项目测试计划执行数据不为空  设置统计信息
                StatisticsTestPlan statisticsTestPlan = new StatisticsTestPlan();
                //设置id
                statisticsTestPlan.setId(UUID.randomUUID().toString());
                //设置项目名称
                statisticsTestPlan.setProjectName(projectDTO.getName());
                //设置组织名称
                statisticsTestPlan.setOrganizationName(projectDTO.getOrganizationName());
                //设置组织id项目id
                statisticsTestPlan.setOrganizationId(projectDTO.getOrganizationId());
                statisticsTestPlan.setProjectId(projectDTO.getId());
                statisticsTestPlan.setCreateTime(Long.parseLong(map.get("endTime"))-10L);

                for (TestPlan testPlan : testPlanList) {
                    //根据测试计划id 分页查询一天内新增的测试报告信息
                    TestPlanReportExample testPlanReportExample = new TestPlanReportExample();
                    testPlanReportExample.createCriteria().andTestPlanIdEqualTo(testPlan.getId()).andStartTimeBetween(Long.parseLong(map.get("startTime")),Long.parseLong(map.get("endTime")));
                    long reportCount = testPlanReportMapper.countByExample(testPlanReportExample);
                    if (reportCount <= 0) {
                        continue;
                    }
                    int pageNum = 1;
                    //得出分页查询次数
                    int findNum = ((int) reportCount) / PAGE_SIZE + 1;
                    for (int i = 0; i < findNum; i++) {
                        PageInfo<TestPlanReport> pageInfo = PageHelper.startPage(pageNum, PAGE_SIZE).doSelectPageInfo(
                                () -> testPlanReportMapper.selectByExample(testPlanReportExample));
                        pageNum++;
                        List<TestPlanReport> testPlanReportList = pageInfo.getList();
                        if (CollectionUtils.isNotEmpty(testPlanReportList)) {
                            for (TestPlanReport testPlanReport : testPlanReportList) {
                                //记录测试计划执行id
                                testPlanNumList.add(testPlanReport.getTestPlanId());
                                //设置测试计划关联的场景中api及case数量
                                setScenarioRelevanceApiAndCaseNum(testPlanReport,uniqueApiSet,uniqueCaseSet,caseMap,scenarioList);
                            }
                        }
                    }
                }
                //分批次批量入库
                if (CollectionUtils.isNotEmpty(uniqueApiSet)){
                    statisticsTestPlan.setApiDefinitionNum(uniqueApiSet.size());
                }else {
                    statisticsTestPlan.setApiDefinitionNum(0);
                }
                if (CollectionUtils.isNotEmpty(uniqueCaseSet)){
                    statisticsTestPlan.setApiCaseNum(uniqueCaseSet.size());
                }else {
                    statisticsTestPlan.setApiCaseNum(0);
                }
                if (CollectionUtils.isNotEmpty(scenarioList)){
                    statisticsTestPlan.setScenarioNum(scenarioList.size());
                }else {
                    statisticsTestPlan.setScenarioNum(0);
                }
                if (CollectionUtils.isNotEmpty(testPlanNumList)){
                    statisticsTestPlan.setTestPlanNum(testPlanNumList.size());
                }else {
                    statisticsTestPlan.setTestPlanNum(0);
                }
                statisticsTestPlanMapper.insert(statisticsTestPlan);
            }

        }

    }

}
