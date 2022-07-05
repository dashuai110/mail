package com.citc.reporting.service;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.citc.reporting.dao.entity.*;
import com.citc.reporting.dao.example.ApiTestCaseExample;
import com.citc.reporting.dao.example.TestCaseExample;
import com.citc.reporting.dao.example.TestPlanApiCaseExample;
import com.citc.reporting.dao.example.TestPlanApiScenarioExample;
import com.citc.reporting.dao.mapper.primary.*;
import com.citc.reporting.dao.mapper.secondary.*;
import com.citc.reporting.dao.mapper.secondary.ext.*;
import com.citc.reporting.reportingenum.ReportingEnum;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 接口执行统计
 *
 * @author shahaiinfo666
 */
@Slf4j
@Service
@Transactional(rollbackFor = Exception.class)
public class TestPlanExecuteService {
    @Resource
    private ProjectMapper projectMapper;

    @Resource
    private WorkspaceMapper workspaceMapper;
    @Resource
    private TestCaseAutomationRelevanceMapper testCaseAutomationRelevanceMapper;
    @Resource
    private OrganizationMapper organizationMapper;

    @Resource
    private TestPlanMapper testPlanMapper;

    @Resource
    private ApiDynamicAgileMapper apiDynamicAgileMapper;

    private static List<List<String>> segmentData = new ArrayList<List<String>>();

    private static List<List<String>> apiCaseData = new ArrayList<List<String>>();


    @Resource
    private TestPlanApiCaseMapper testPlanApiCaseMapper;

    @Resource
    private ApiTestCaseMapper apiTestCaseMapper;

    @Resource
    private TestPlanApiScenarioMapper testPlanApiScenarioMapper;

    @Resource
    private ApiScenarioMapper apiScenarioMapper;
    @Resource
    private ApiDefinitionMapper apiDefinitionMapper;

    @Resource
    private TestCaseRelevanceMapper testCaseRelevanceMapper;

    @Resource
    private StatisticsTestPlanExecuteMapper statisticsTestPlanExecuteMapper;


    @Resource
    private NetAfterStatisticsTestPlanApiCaseExecuteMapperExt netAfterStatisticsTestPlanApiCaseExecuteMapper;


    @Resource
    private NetCollectionStatisticsTestPlanApiCaseExecuteMapperExt netCollectionStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private NetAfterStatisticsTestPlanExecuteMapperExt netAfterStatisticsTestPlanExecuteMapper;

    @Resource
    private NetCollectionStatisticsTestPlanExecuteMapperExt netCollectionStatisticsTestPlanExecuteMapper;


    @Resource
    private NetrdCollectionStatisticsTestPlanExecuteMapperExt netrdCollectionStatisticsTestPlanExecuteMapper;

    @Resource
    private NetrdCollectionStatisticsTestPlanApiCaseExecuteMapperExt netrdCollectionStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private NetrdAfterStatisticsTestPlanExecuteMapperExt netrdAfterStatisticsTestPlanExecuteMapper;

    @Resource
    private NetrdAfterStatisticsTestPlanApiCaseExecuteMapperExt netrdAfterStatisticsTestPlanApiCaseExecuteMapper;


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
    private NetrdWcollectionAfterStatisticsTestPlanExecuteMapperExt netrdWcollectionAfterStatisticsTestPlanExecuteMapper;


    @Resource
    private NetrdWcollectionStatisticsTestPlanApiCaseExecuteMapperExt netrdWcollectionStatisticsTestPlanApiCaseExecuteMapper;

    @Resource
    private NetrdwAfterStatisticsTestPlanApiCaseExecuteMapperExt netrdwAfterStatisticsTestPlanApiCaseExecuteMapper;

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

    @Resource
    private StatisticsTestPlanApiCaseExecuteMapper statisticsTestPlanApiCaseExecuteMapper;

    private final Long HALF_NEXT_STATISTIC = 1656604800000L;


    /**
     * 记录测试计划关联接口执行信息(包含关联场景中的接口)
     *
     * @param testPlanId
     */

    public void saveResult(String testPlanId) {
        log.info("测试计划id" + testPlanId);
        //生成执行时间
        long execTime = System.currentTimeMillis();
        //获取该测试计划对应的组织、工作空间、项目信息
        TestPlan testPlan = testPlanMapper.selectByPrimaryKey(testPlanId);
        Workspace workspace = null;
        if (StringUtils.isNotEmpty(testPlan.getWorkspaceId())) {
            workspace = workspaceMapper.selectByPrimaryKey(testPlan.getWorkspaceId());
        }
        Organization organization = null;
        if (workspace != null) {
            organization = organizationMapper.selectByPrimaryKey(workspace.getOrganizationId());
        }
        Project project = null;
        if (StringUtils.isNotEmpty(testPlan.getProjectId())) {
            project = projectMapper.selectByPrimaryKey(testPlan.getProjectId());
        }

        List<StatisticsTestPlanExecute> testPlanExecuteList = new ArrayList<>();
        List<StatisticsTestPlanApiCaseExecute> testPlanApiCaseExecuteList = new ArrayList<>();
        List<String> apidefinitionsize = new ArrayList<>();
        List<String> apiCaseDataList = new ArrayList<>();
        //统计测试计划关联接口
        TestPlanApiCaseExample testPlanApiCaseExample = new TestPlanApiCaseExample();
        testPlanApiCaseExample.createCriteria().andTestPlanIdEqualTo(testPlanId);
        List<TestPlanApiCase> testPlanApiCases = testPlanApiCaseMapper.selectByExample(testPlanApiCaseExample);
        if (CollectionUtils.isNotEmpty(testPlanApiCases)) {
            for (TestPlanApiCase testPlanApiCase : testPlanApiCases) {
                ApiTestCaseExample apiTestCaseExample = new ApiTestCaseExample();
                apiTestCaseExample.createCriteria().andIdEqualTo(testPlanApiCase.getApiCaseId());
                List<ApiTestCase> apiTestCases = apiTestCaseMapper.selectByExample(apiTestCaseExample);
                if (CollectionUtils.isNotEmpty(apiTestCases)) {
                    for (ApiTestCase apiTestCase : apiTestCases) {
                        apiCaseDataList.add(apiTestCase.getId());
                    }
                    ApiDefinition apiDefinition = apiDefinitionMapper.selectByPrimaryKey(apiTestCases.get(0).getApiDefinitionId());
                    if (apiDefinition != null) {
                        apidefinitionsize.add(apiDefinition.getId());
                    }
                    addTestPlanExecute(apiTestCases.get(0).getApiDefinitionId(), testPlanExecuteList, organization, workspace, project, testPlan, testPlanId, execTime);
                    addTestPlanApiCaseExecute(apiTestCases.get(0).getId(), testPlanApiCaseExecuteList, organization, workspace, project, testPlan, testPlanId, execTime);
                }
            }
        }

        //统计测试计划关联场景中包含的接口
        TestPlanApiScenarioExample testPlanApiScenarioExample = new TestPlanApiScenarioExample();
        testPlanApiScenarioExample.createCriteria().andTestPlanIdEqualTo(testPlanId);
        List<TestPlanApiScenario> testPlanApiScenarios = testPlanApiScenarioMapper.selectByExample(testPlanApiScenarioExample);
        if (CollectionUtils.isNotEmpty(testPlanApiScenarios)) {
            for (TestPlanApiScenario testPlanApiScenario : testPlanApiScenarios) {
                ApiScenario apiScenario = apiScenarioMapper.selectByPrimaryKey(testPlanApiScenario.getApiScenarioId());
                if (apiScenario == null) {
                    continue;
                }
                //获取场景中关联的api或case或scenario
                String scenarioDefinition = apiScenario.getScenarioDefinition();
                JSONObject element = JSON.parseObject(scenarioDefinition);
                if (element != null && StringUtils.isNotEmpty(element.getString("hashTree"))) {
                    JSONArray elements = element.getJSONArray("hashTree");
                    if (CollectionUtils.isEmpty(elements)) {
                        continue;
                    }
                    //获取到场景关联的每个步骤
                    for (Object jsonObject : elements) {
                        getDefinitionApiInfo((JSONObject) jsonObject, testPlanExecuteList, organization, workspace, project, testPlan, testPlanId, execTime, apidefinitionsize, apiCaseDataList, testPlanApiCaseExecuteList);
                    }

                }
            }
        }

        if (CollectionUtils.isNotEmpty(testPlanExecuteList)) {
            statisticsTestPlanExecuteMapper.bathInsertStatisticsTestPlanExecute(testPlanExecuteList);
            if (StringUtils.isNotEmpty(organization.getTfsId() + "")) {
                switchCollectionName(String.valueOf(organization.getTfsId()), execTime, testPlanExecuteList, null);
            }
        }

        if (CollectionUtils.isNotEmpty(testPlanApiCaseExecuteList)) {
            statisticsTestPlanApiCaseExecuteMapper.batchInsertApiCaseExecute(testPlanApiCaseExecuteList);
            if (StringUtils.isNotEmpty(organization.getTfsId() + "")) {
                switchCollectionName(String.valueOf(organization.getTfsId()), execTime, null, testPlanApiCaseExecuteList);
            }
        }

    }

    /**
     * 测试计划动态查询入库
     */
    public void saveDynamicAgile(String testPlanId) {
        try {
            //生成执行时间
            log.info("对应的是否存在接口id" + testPlanId + "执行的时间戳" + System.currentTimeMillis());
            long execTime = System.currentTimeMillis();
            //获取该测试计划对应的组织、工作空间、项目信息 从backend端发送来的id肯定是complete
            TestPlan testPlan = testPlanMapper.selectByPrimaryKey(testPlanId);
            TestPlanApiScenarioExample testPlanApiScenarioExample = new TestPlanApiScenarioExample();
            testPlanApiScenarioExample.createCriteria().andTestPlanIdEqualTo(testPlanId);
            List<TestPlanApiScenario> testPlanApiScenarios = testPlanApiScenarioMapper.selectByExample(testPlanApiScenarioExample);
            //统计测试计划关联接口
            List<String> testPlanExecuteList;
            List<TestCaseAutomationRelevance> TestCaseAutomationRelevancelist = new ArrayList<>();
            List<TestCaseRelevance> testCaseRelevanceList = new ArrayList<>();
            ApiDynamicAgileExample example = new ApiDynamicAgileExample();
            example.createCriteria().andTestPlanIdEqualTo(testPlanId);
            List<ApiDynamicAgile> apiDynamicAgileList = apiDynamicAgileMapper.selectByExample(example);
            String testpalnaopi = UUID.randomUUID().toString();
            ApiDynamicAgile apiDynamicAgile = new ApiDynamicAgile();
            apiDynamicAgile.setTestPlanId(testPlanId);
            apiDynamicAgile.setCreateTime(execTime);
            apiDynamicAgile.setUpdateTime(execTime);
            apiDynamicAgile.setProjectId(testPlan.getProjectId());
            apiDynamicAgile.setWorkSpaceId(testPlan.getWorkspaceId());
            apiDynamicAgile.setId(testpalnaopi);
            if (CollectionUtils.isNotEmpty(testPlanApiScenarios)) {
                TestPlanApiScenarioExample testPlanApiScenarioExamplScenior = new TestPlanApiScenarioExample();
                testPlanApiScenarioExamplScenior.createCriteria().andTestPlanIdEqualTo(testPlanId);
                List<TestPlanApiScenario> testPlanApiScenariosList = testPlanApiScenarioMapper.selectByExample(testPlanApiScenarioExamplScenior);
                apiDynamicAgile.setExecScenarioTestNum(testPlanApiScenariosList.size());
            }
            if (segmentData.size() != 0) {
                testPlanExecuteList = segmentData.get(0);
                List<String> exit_list_apidefinition = new ArrayList<>();
                for (String test_palna_list : testPlanExecuteList) {
                    ApiDefinitionExample example_defintion_list = new ApiDefinitionExample();
                    example_defintion_list.createCriteria().andIdEqualTo(test_palna_list).andProjectIdEqualTo(apiDynamicAgile.getProjectId());
                    List<ApiDefinition> apiDefinition = apiDefinitionMapper.selectByExample(example_defintion_list);
                    if (apiDefinition != null && apiDefinition.size() != 0) {
                        log.info("进来了存在接口表中" + test_palna_list);
                        exit_list_apidefinition.add(test_palna_list);
                    }
                }
                apiDynamicAgile.setExecApiNum(exit_list_apidefinition.size());
                List<String> distinctList = testPlanExecuteList.stream().distinct().collect(Collectors.toList());
                apiDynamicAgile.setTestApiNum(distinctList.size());
                apiDynamicAgile.setApiTestRate(distinctList.size() / (testPlanExecuteList.size() * 1.0));
                for (String apidefinid : distinctList) {
                    ApiDefinitionExample example_defintion_list = new ApiDefinitionExample();
                    example_defintion_list.createCriteria().andIdEqualTo(apidefinid).andProjectIdEqualTo(apiDynamicAgile.getProjectId());
                    List<ApiDefinition> apiDefinition = apiDefinitionMapper.selectByExample(example_defintion_list);
                    log.info("对应的是否存在接口id" + apidefinid);
                    if (apiDefinition != null && apiDefinition.size() != 0) {
                        log.info("进来了存在值" + apidefinid);
                        TestCaseAutomationRelevance testCaseAutomationRelevance = new TestCaseAutomationRelevance();
                        testCaseAutomationRelevance.setApiDefinitionId(apidefinid);
                        testCaseAutomationRelevance.setPlanAutomationId(testpalnaopi);
                        testCaseAutomationRelevance.setId(UUID.randomUUID().toString());
                        testCaseAutomationRelevance.setApiTestplanId(testPlanId);
                        TestCaseAutomationRelevanceExample testCaseAutomationRelevancelist = new TestCaseAutomationRelevanceExample();
                        testCaseAutomationRelevancelist.createCriteria().andApiTestplanIdEqualTo(testPlanId);
                        List<TestCaseAutomationRelevance> listDefinitionall = testCaseAutomationRelevanceMapper.selectByExample(testCaseAutomationRelevancelist);
                        List<String> apidefinlist = listDefinitionall.stream().map(TestCaseAutomationRelevance::getApiDefinitionId).collect(Collectors.toList());
                        log.info("进来了存在值测试计划id" + testPlanId);
                        if (apidefinlist != null && apidefinlist.size() != 0) {
                            if (!apidefinlist.contains(apidefinid)) {
                                log.info("存在关联表当中inininin" + apidefinid);
                                TestCaseAutomationRelevancelist.add(testCaseAutomationRelevance);
                            } else {
                                TestCaseAutomationRelevancelist.add(testCaseAutomationRelevance);
                            }
                        } else {
                            log.info("没有存在关联表当中" + apidefinid);
                            TestCaseAutomationRelevancelist.add(testCaseAutomationRelevance);
                        }

                    }
                }
            }
            if (CollectionUtils.isNotEmpty(apiCaseData)) {
                List<String> apiTestCaseList = apiCaseData.get(0);
                Set<String> testCaseExecList = new HashSet<>();
                //去除掉已经删除的且去重
                for (String apiTestCaseId : apiTestCaseList) {
                    ApiTestCaseExample apiTestCaseExample = new ApiTestCaseExample();
                    apiTestCaseExample.createCriteria().andIdEqualTo(apiTestCaseId).andProjectIdEqualTo(apiDynamicAgile.getProjectId());
                    List<ApiTestCase> apiTestCases = apiTestCaseMapper.selectByapiCaseId(apiTestCaseId);
                    if (CollectionUtils.isNotEmpty(apiTestCases)) {
                        log.info("------------存在apiTestCaseId为--------" + apiTestCaseId);
                        testCaseExecList.add(apiTestCaseId);
                    }
                }
                apiDynamicAgile.setExecCaseNum(testCaseExecList.size());
                List<String> apiTestCaseIds = apiTestCaseList.stream().distinct().collect(Collectors.toList());
                for (String apiTestCaseId : apiTestCaseIds) {
                    ApiTestCaseExample apiTestCaseExample = new ApiTestCaseExample();
                    apiTestCaseExample.createCriteria().andIdEqualTo(apiTestCaseId).andProjectIdEqualTo(apiDynamicAgile.getProjectId());
                    List<ApiTestCase> apiTestCases = apiTestCaseMapper.selectByapiCaseId(apiTestCaseId);
                    if (CollectionUtils.isNotEmpty(apiTestCases)) {
                        TestCaseRelevance testCaseRelevance = new TestCaseRelevance();
                        testCaseRelevance.setId(UUID.randomUUID().toString());
                        testCaseRelevance.setApiDynamicAgileId(testpalnaopi);
                        testCaseRelevance.setExecCaseId(apiTestCaseId);
                        testCaseRelevance.setApiTestplanId(testPlanId);

                        testCaseRelevanceList.add(testCaseRelevance);
                    }
                }
            }
            if (TestCaseAutomationRelevancelist != null && TestCaseAutomationRelevancelist.size() != 0) {
                testCaseAutomationRelevanceMapper.bathInsertStatisticsProjectInfo(TestCaseAutomationRelevancelist);
            }
            if (CollectionUtils.isNotEmpty(testCaseRelevanceList)) {
                testCaseRelevanceMapper.bathInsertStatisticsProjectInfo(testCaseRelevanceList);
            }
            apiDynamicAgileMapper.insert(apiDynamicAgile);
        } catch (Exception e) {
            log.info("没有存在关联表当中" + e);
        } finally {
            segmentData.clear();
            apiCaseData.clear();
        }
    }

    private void getDefinitionApiInfo(JSONObject jsonObject, List<StatisticsTestPlanExecute> testPlanExecuteList,
                                      Organization organization, Workspace workspace, Project project,
                                      TestPlan testPlan, String testPlanId, long execTime,
                                      List<String> apidefinitionsize, List<String> apiCaseDataList,
                                      List<StatisticsTestPlanApiCaseExecute> testPlanApiCaseExecuteList) {
        if (StringUtils.isNotEmpty(jsonObject.getString("type"))
                && StringUtils.isNotEmpty(jsonObject.getString("id"))
                && "HTTPSamplerProxy".equals(jsonObject.getString("type"))
                && "API".equals(jsonObject.getString("refType")) && true == jsonObject.getBoolean("enable")) {
            //添加到统计结果集 如果场景里面把这个接口删除了还是在统计里面
            apidefinitionsize.add(jsonObject.getString("id"));
            addTestPlanExecute(jsonObject.getString("id"), testPlanExecuteList, organization, workspace, project, testPlan, testPlanId, execTime);

        } else if (StringUtils.isNotEmpty(jsonObject.getString("type"))
                && StringUtils.isNotEmpty(jsonObject.getString("id"))
                && "HTTPSamplerProxy".equals(jsonObject.getString("type"))
                && "CASE".equals(jsonObject.getString("refType"))) {
            //case不反查是否存在, 场景里有就入库
            log.info("case统计");
            addTestPlanApiCaseExecute(jsonObject.getString("id"), testPlanApiCaseExecuteList, organization, workspace, project, testPlan, testPlanId, execTime);
            //根据case查询api信息
            ApiTestCaseExample apiTestCaseExample = new ApiTestCaseExample();
            apiTestCaseExample.createCriteria().andIdEqualTo(jsonObject.getString("id"));
            List<ApiTestCase> apiTestCases = apiTestCaseMapper.selectByExample(apiTestCaseExample);
            if (CollectionUtils.isNotEmpty(apiTestCases)) {
                for (ApiTestCase apiTestCase : apiTestCases) {
                    apiCaseDataList.add(apiTestCase.getId());
                }
                ApiDefinition apiDefinition = apiDefinitionMapper.selectByPrimaryKey(apiTestCases.get(0).getApiDefinitionId());
                if (apiDefinition != null) {
                    apidefinitionsize.add(apiDefinition.getId());
                }
                addTestPlanExecute(apiTestCases.get(0).getApiDefinitionId(), testPlanExecuteList, organization, workspace, project, testPlan, testPlanId, execTime);
            }
        } else if (StringUtils.isNotEmpty(jsonObject.getString("type"))
                && StringUtils.isNotEmpty(jsonObject.getString("id"))
                && "scenario".equals(jsonObject.getString("type"))) {
            log.info("递归统计场景下的接口入库");
            //递归添加统计结果集
            JSONArray scenarioArray = jsonObject.getJSONArray("hashTree");
            if (CollectionUtils.isNotEmpty(scenarioArray)) {
                for (Object step : scenarioArray) {
                    getDefinitionApiInfo((JSONObject) step, testPlanExecuteList, organization, workspace, project, testPlan, testPlanId, execTime, apidefinitionsize, apiCaseDataList, testPlanApiCaseExecuteList);
                }
            }
        }
    }


    private void addTestPlanExecute(String apiId, List<StatisticsTestPlanExecute> testPlanExecuteList,
                                    Organization organization, Workspace workspace, Project project,
                                    TestPlan testPlan, String testPlanId, long execTime) {
        StatisticsTestPlanExecute testPlanExecute = new StatisticsTestPlanExecute();
        if (organization != null) {
            testPlanExecute.setOrganizationId(organization.getId());
            testPlanExecute.setOrganizationName(organization.getName());
        }
        if (workspace != null) {
            testPlanExecute.setWorkspaceId(workspace.getId());
            testPlanExecute.setWorkspaceName(workspace.getName());
        }
        if (project != null) {
            testPlanExecute.setProjectName(project.getName());
        }
        testPlanExecute.setProjectId(testPlan.getProjectId());
        testPlanExecute.setTestPlanId(testPlanId);
        testPlanExecute.setApiId(apiId);
        testPlanExecute.setId(UUID.randomUUID().toString());
        testPlanExecute.setExecTime(execTime);
        testPlanExecuteList.add(testPlanExecute);
    }


    private void addTestPlanApiCaseExecute(String apiCaseId, List<StatisticsTestPlanApiCaseExecute> testPlanApiCaseExecutes,
                                           Organization organization, Workspace workspace, Project project,
                                           TestPlan testPlan, String testPlanId, long execTime) {
        StatisticsTestPlanApiCaseExecute testPlanApiCaseExecute = new StatisticsTestPlanApiCaseExecute();
        if (organization != null) {
            testPlanApiCaseExecute.setOrganizationId(organization.getId());
            testPlanApiCaseExecute.setOrganizationName(organization.getName());
        }
        if (workspace != null) {
            testPlanApiCaseExecute.setWorkspaceId(workspace.getId());
            testPlanApiCaseExecute.setWorkspaceName(workspace.getName());
        }
        if (project != null) {
            testPlanApiCaseExecute.setProjectName(project.getName());
        }

        testPlanApiCaseExecute.setProjectId(testPlan.getProjectId());
        testPlanApiCaseExecute.setTestPlanId(testPlanId);
        testPlanApiCaseExecute.setApiCaseId(apiCaseId);
        testPlanApiCaseExecute.setId(UUID.randomUUID().toString());
        testPlanApiCaseExecute.setExecTime(execTime);
        testPlanApiCaseExecutes.add(testPlanApiCaseExecute);
    }

    public void switchCollectionName(String tfsId, Long execTime, List<StatisticsTestPlanExecute> testPlanExecuteList, List<StatisticsTestPlanApiCaseExecute> testPlanApiCaseExecuteList) {
        switch (Objects.requireNonNull(ReportingEnum.getById(String.valueOf(tfsId)))) {
            case NET_COLLECTION:
                if (execTime > HALF_NEXT_STATISTIC) {

                    if (CollectionUtils.isNotEmpty(testPlanExecuteList)) {
                        netAfterStatisticsTestPlanExecuteMapper.bathInsertStatisticsTestPlanExecute(testPlanExecuteList);
                    }
                    if (CollectionUtils.isNotEmpty(testPlanApiCaseExecuteList)) {
                        netAfterStatisticsTestPlanApiCaseExecuteMapper.batchInsertApiCaseExecute(testPlanApiCaseExecuteList);
                    }

                } else {
                    if (CollectionUtils.isNotEmpty(testPlanExecuteList)) {
                        netCollectionStatisticsTestPlanExecuteMapper.bathInsertStatisticsTestPlanExecute(testPlanExecuteList);
                    }
                    if (CollectionUtils.isNotEmpty(testPlanApiCaseExecuteList)) {
                        netCollectionStatisticsTestPlanApiCaseExecuteMapper.batchInsertApiCaseExecute(testPlanApiCaseExecuteList);
                    }
                }
                break;
            case FIVE_COLLECTION:
                if (execTime > HALF_NEXT_STATISTIC) {

                    if (CollectionUtils.isNotEmpty(testPlanExecuteList)) {
                        fiveAfterStatisticsTestPlanExecuteMapper.bathInsertStatisticsTestPlanExecute(testPlanExecuteList);
                    }
                    if (CollectionUtils.isNotEmpty(testPlanApiCaseExecuteList)) {
                        fiveAfterStatisticsTestPlanApiCaseExecuteMapper.batchInsertApiCaseExecute(testPlanApiCaseExecuteList);
                    }

                } else {
                    if (CollectionUtils.isNotEmpty(testPlanExecuteList)) {
                        fiveCollectionStatisticsTestPlanExecuteMapper.bathInsertStatisticsTestPlanExecute(testPlanExecuteList);
                    }
                    if (CollectionUtils.isNotEmpty(testPlanApiCaseExecuteList)) {
                        fiveCollectionStatisticsTestPlanApiCaseExecuteMapper.batchInsertApiCaseExecute(testPlanApiCaseExecuteList);
                    }
                }
                break;
            case NETPD_COLLECTION:
                if (execTime > HALF_NEXT_STATISTIC) {
                    if (CollectionUtils.isNotEmpty(testPlanExecuteList)) {
                        netpdAfterStatisticsTestPlanExecuteMapper.bathInsertStatisticsTestPlanExecute(testPlanExecuteList);
                    }
                    if (CollectionUtils.isNotEmpty(testPlanApiCaseExecuteList)) {
                        netpdAfterStatisticsTestPlanApiCaseExecuteMapper.batchInsertApiCaseExecute(testPlanApiCaseExecuteList);
                    }

                } else {
                    if (CollectionUtils.isNotEmpty(testPlanExecuteList)) {
                        netpdCollectionStatisticsTestPlanExecuteMapper.bathInsertStatisticsTestPlanExecute(testPlanExecuteList);
                    }
                    if (CollectionUtils.isNotEmpty(testPlanApiCaseExecuteList)) {
                        netpdCollectionStatisticsTestPlanApiCaseExecuteMapper.batchInsertApiCaseExecute(testPlanApiCaseExecuteList);
                    }
                }
                break;
            case NETRD_WCOLLECTION:
                if (execTime > HALF_NEXT_STATISTIC) {

                    if (CollectionUtils.isNotEmpty(testPlanExecuteList)) {
                        netrdAfterStatisticsTestPlanExecuteMapper.bathInsertStatisticsTestPlanExecute(testPlanExecuteList);
                    }
                    if (CollectionUtils.isNotEmpty(testPlanApiCaseExecuteList)) {
                        netrdAfterStatisticsTestPlanApiCaseExecuteMapper.batchInsertApiCaseExecute(testPlanApiCaseExecuteList);
                    }

                } else {
                    if (CollectionUtils.isNotEmpty(testPlanExecuteList)) {
                        netrdCollectionStatisticsTestPlanExecuteMapper.bathInsertStatisticsTestPlanExecute(testPlanExecuteList);
                    }
                    if (CollectionUtils.isNotEmpty(testPlanApiCaseExecuteList)) {
                        netrdCollectionStatisticsTestPlanApiCaseExecuteMapper.batchInsertApiCaseExecute(testPlanApiCaseExecuteList);
                    }

                }
                break;
            case SHRDC_COLLECTION:
                if (execTime > HALF_NEXT_STATISTIC) {
                    if (CollectionUtils.isNotEmpty(testPlanExecuteList)) {
                        shrdcAfterStatisticsTestPlanExecuteMapper.bathInsertStatisticsTestPlanExecute(testPlanExecuteList);
                    }
                    if (CollectionUtils.isNotEmpty(testPlanApiCaseExecuteList)) {
                        shrdcAfterStatisticsTestPlanApiCaseExecuteMapper.batchInsertApiCaseExecute(testPlanApiCaseExecuteList);
                    }

                } else {
                    if (CollectionUtils.isNotEmpty(testPlanExecuteList)) {
                        shrdcCollectionStatisticsTestPlanExecuteMapper.bathInsertStatisticsTestPlanExecute(testPlanExecuteList);
                    }
                    if (CollectionUtils.isNotEmpty(testPlanApiCaseExecuteList)) {
                        shrdcCollectionStatisticsTestPlanApiCaseExecuteMapper.batchInsertApiCaseExecute(testPlanApiCaseExecuteList);
                    }
                }
                break;
            case WLCP_COLLECTION_TOB:
                if (execTime > HALF_NEXT_STATISTIC) {
                    if (CollectionUtils.isNotEmpty(testPlanExecuteList)) {
                        wlcptobAfterStatisticsTestPlanExecuteMapper.bathInsertStatisticsTestPlanExecute(testPlanExecuteList);
                    }
                    if (CollectionUtils.isNotEmpty(testPlanApiCaseExecuteList)) {
                        wlcptobAfterStatisticsTestPlanApiCaseExecuteMapper.batchInsertApiCaseExecute(testPlanApiCaseExecuteList);
                    }

                } else {
                    if (CollectionUtils.isNotEmpty(testPlanExecuteList)) {
                        wlcptobStatisticsTestPlanExecuteMapper.bathInsertStatisticsTestPlanExecute(testPlanExecuteList);
                    }
                    if (CollectionUtils.isNotEmpty(testPlanApiCaseExecuteList)) {
                        wlcptobStatisticsTestPlanApiCaseExecuteMapper.batchInsertApiCaseExecute(testPlanApiCaseExecuteList);
                    }

                }
                break;
            case WLCP_COLLECTION_TOC:
                if (execTime > HALF_NEXT_STATISTIC) {

                    if (CollectionUtils.isNotEmpty(testPlanExecuteList)) {
                        wlcptocAfterStatisticsTestPlanExecuteMapper.bathInsertStatisticsTestPlanExecute(testPlanExecuteList);
                    }
                    if (CollectionUtils.isNotEmpty(testPlanApiCaseExecuteList)) {
                        wlcptocAfterStatisticsTestPlanApiCaseExecuteMapper.batchInsertApiCaseExecute(testPlanApiCaseExecuteList);
                    }
                } else {

                    if (CollectionUtils.isNotEmpty(testPlanExecuteList)) {
                        wlcptocStatisticsTestPlanExecuteMapper.bathInsertStatisticsTestPlanExecute(testPlanExecuteList);
                    }
                    if (CollectionUtils.isNotEmpty(testPlanApiCaseExecuteList)) {
                        wlcptocStatisticsTestPlanApiCaseExecuteMapper.batchInsertApiCaseExecute(testPlanApiCaseExecuteList);

                    }
                }
                break;
            default:
                break;
        }
    }
}
