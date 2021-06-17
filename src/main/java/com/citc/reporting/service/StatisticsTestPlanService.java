package com.citc.reporting.service;

import com.alibaba.fastjson.JSON;
import com.citc.reporting.dao.entity.Organization;
import com.citc.reporting.dao.entity.Project;
import com.citc.reporting.dao.entity.StatisticsTestPlan;
import com.citc.reporting.dao.entity.TestPlan;
import com.citc.reporting.dao.entity.TestPlanReport;
import com.citc.reporting.dao.entity.TestPlanReportData;
import com.citc.reporting.dao.entity.Workspace;
import com.citc.reporting.dao.example.TestPlanExample;
import com.citc.reporting.dao.example.TestPlanReportDataExample;
import com.citc.reporting.dao.example.TestPlanReportExample;
import com.citc.reporting.dao.mapper.primary.OrganizationMapper;
import com.citc.reporting.dao.mapper.primary.ProjectMapper;
import com.citc.reporting.dao.mapper.secondary.StatisticsTestPlanMapper;
import com.citc.reporting.dao.mapper.primary.TestPlanMapper;
import com.citc.reporting.dao.mapper.primary.TestPlanReportDataMapper;
import com.citc.reporting.dao.mapper.primary.TestPlanReportMapper;
import com.citc.reporting.dao.mapper.primary.WorkspaceMapper;
import com.citc.reporting.dao.pojo.Issues;
import com.citc.reporting.dto.ProjectDTO;
import com.citc.reporting.dto.TestCaseReportAdvanceStatusResultDTO;
import com.citc.reporting.dto.TestCaseReportStatusResultDTO;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.google.common.collect.Lists;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
                        //项目测试计划执行数据不为空  设置统计信息
                        List<StatisticsTestPlan> statisticsTestPlanList = new ArrayList<>();
                        for (TestPlanReport testPlanReport : testPlanReportList) {
                            StatisticsTestPlan statisticsTestPlan = new StatisticsTestPlan();
                            //设置id
                            statisticsTestPlan.setId(UUID.randomUUID().toString());
                            //设置项目名称
                            statisticsTestPlan.setProjectName(projectDTO.getName());
                            //设置组织名称
                            statisticsTestPlan.setOrganizationName(projectDTO.getOrganizationName());
                            //设置测试计划名称
                            statisticsTestPlan.setTestPlanName(testPlanReport.getName().substring(0, testPlanReport.getName().indexOf("-")));
                            //设置测试计划报告名称
                            statisticsTestPlan.setTestPlanReportName(testPlanReport.getName());
                            //设置执行类型
                            statisticsTestPlan.setTriggerMode(testPlanReport.getTriggerMode());
                            //设置执行开始时间
                            statisticsTestPlan.setStartTime(new Date(testPlanReport.getStartTime()));
                            //设置执行结束时间
                            statisticsTestPlan.setEndTime(new Date(testPlanReport.getEndTime()));
                            //设置测试计划执行信息中的具体执行结果及缺陷数量
                            setTestPlanReportCountInfo(statisticsTestPlan, testPlanReport);
                            //加入入库集合
                            statisticsTestPlanList.add(statisticsTestPlan);
                        }
                        //分批次批量入库
                        if (!CollectionUtils.isEmpty(statisticsTestPlanList)) {
                            if (statisticsTestPlanList.size() > BATH_INSERT_NUM) {
                                List<List<StatisticsTestPlan>> partitionList = Lists.partition(statisticsTestPlanList, BATH_INSERT_NUM);
                                for (List<StatisticsTestPlan> statisticsTestPlans : partitionList) {
                                    statisticsTestPlanMapper.bathInsertStatisticsTestPlan(statisticsTestPlans);
                                }
                            } else {
                                statisticsTestPlanMapper.bathInsertStatisticsTestPlan(statisticsTestPlanList);
                            }
                        }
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
    private void setTestPlanReportCountInfo(StatisticsTestPlan statisticsTestPlan, TestPlanReport testPlanReport) {
        //查询测试计划报告对应的报告详情数据
        TestPlanReportDataExample example = new TestPlanReportDataExample();
        example.createCriteria().andTestPlanReportIdEqualTo(testPlanReport.getId());
        List<TestPlanReportData> reportDataList = testPlanReportDataMapper.selectByExampleWithBLOBs(example);
        TestCaseReportAdvanceStatusResultDTO executeResult = null;
        List<Issues> issuesList = null;
        //获取测试报告数据及缺陷数
        if (CollectionUtils.isNotEmpty(reportDataList)) {
            TestPlanReportData testPlanReportData = reportDataList.get(0);
            if (StringUtils.isNotEmpty(testPlanReportData.getExecuteResult())) {
                executeResult = JSON.parseObject(testPlanReportData.getExecuteResult(), TestCaseReportAdvanceStatusResultDTO.class);
            }
            if (StringUtils.isNotEmpty(testPlanReportData.getIssuesInfo())) {
                issuesList = JSON.parseArray(testPlanReportData.getIssuesInfo(), Issues.class);
            }
        }
        if (executeResult != null) {
            //设置接口用例相关数据
            List<TestCaseReportStatusResultDTO> apiResultList = executeResult.getApiResult();
            int apiCaseNum = 0;
            int successApiCaseNum = 0;
            int failureApiCaseNum = 0;
            if (!apiResultList.isEmpty()) {
                for (TestCaseReportStatusResultDTO statusResultDTO : apiResultList) {
                    int count = statusResultDTO.getCount();
                    apiCaseNum += count;
                    if (PASS.equals(statusResultDTO.getStatus())) {
                        successApiCaseNum += count;
                    } else if (FAILURE.equals(statusResultDTO.getStatus())) {
                        failureApiCaseNum += count;
                    }
                }
            }
            statisticsTestPlan.setApiCaseNum(apiCaseNum);
            statisticsTestPlan.setSuccessApiCaseNum(successApiCaseNum);
            statisticsTestPlan.setFailureApiCaseNum(failureApiCaseNum);
            if (apiCaseNum > 0) {
                statisticsTestPlan.setSuccessApiCaseRate((float) successApiCaseNum / apiCaseNum);
            }

            //设置测试用例相关数据
            List<TestCaseReportStatusResultDTO> functionalResultList = executeResult.getFunctionalResult();
            int testCaseNum = 0;
            int successTestCaseNum = 0;
            int failureTestCaseNum = 0;
            int skipTestCaseNum = 0;
            if (CollectionUtils.isNotEmpty(functionalResultList)) {
                for (TestCaseReportStatusResultDTO statusResultDTO : functionalResultList) {
                    int count = statusResultDTO.getCount();
                    testCaseNum += count;
                    if (PASS.equals(statusResultDTO.getStatus())) {
                        successTestCaseNum += count;
                    } else if (FAILURE.equals(statusResultDTO.getStatus())) {
                        failureTestCaseNum += count;
                    } else if (SKIP.equals(statusResultDTO.getStatus())) {
                        skipTestCaseNum += count;
                    }
                }
            }
            statisticsTestPlan.setTestCaseNum(testCaseNum);
            statisticsTestPlan.setSuccessTestCaseNum(successTestCaseNum);
            statisticsTestPlan.setFailureTestCaseNum(failureTestCaseNum);
            statisticsTestPlan.setSkipTestCaseNum(skipTestCaseNum);
            if (testCaseNum > 0) {
                statisticsTestPlan.setSuccessTestCaseRate((float) successTestCaseNum / testCaseNum);
            }

            //设置场景测试相关数据
            List<TestCaseReportStatusResultDTO> scenarioResultList = executeResult.getScenarioResult();
            int scenarioNum = 0;
            int successScenarioNum = 0;
            int failureScenarioNum = 0;
            if (CollectionUtils.isNotEmpty(scenarioResultList)) {
                for (TestCaseReportStatusResultDTO statusResultDTO : scenarioResultList) {
                    int count = statusResultDTO.getCount();
                    scenarioNum += count;
                    if (PASS.equals(statusResultDTO.getStatus())) {
                        successScenarioNum += count;
                    } else if (FAILURE.equals(statusResultDTO.getStatus())) {
                        failureScenarioNum += count;
                    }
                }
            }
            statisticsTestPlan.setScenarioNum(scenarioNum);
            statisticsTestPlan.setSuccessScenarioNum(successScenarioNum);
            statisticsTestPlan.setFailureScenarioNum(failureScenarioNum);
            if (scenarioNum > 0) {
                statisticsTestPlan.setSuccessScenarioRate((float) successScenarioNum / scenarioNum);
            }

            //设置性能测试相关数据
            List<TestCaseReportStatusResultDTO> loadResultList = executeResult.getLoadResult();
            int loadTestNum = 0;
            int successLoadTestNum = 0;
            int failureLoadTestNum = 0;
            if (CollectionUtils.isNotEmpty(loadResultList)) {
                for (TestCaseReportStatusResultDTO statusResultDTO : loadResultList) {
                    int count = statusResultDTO.getCount();
                    loadTestNum += count;
                    if (PASS.equals(statusResultDTO.getStatus())) {
                        successLoadTestNum += count;
                    } else if (FAILURE.equals(statusResultDTO.getStatus())) {
                        failureLoadTestNum += count;
                    }
                }
            }
            statisticsTestPlan.setLoadTestNum(loadTestNum);
            statisticsTestPlan.setSuccessLoadTestNum(successLoadTestNum);
            statisticsTestPlan.setFailureLoadTestNum(failureLoadTestNum);
            if (loadTestNum > 0) {
                statisticsTestPlan.setSuccessLoadTestRate((float) successLoadTestNum / loadTestNum);
            }
        }
        //设置缺陷数
        if (CollectionUtils.isNotEmpty(issuesList)) {
            statisticsTestPlan.setIssuesNum(issuesList.size());
        }
    }

}
