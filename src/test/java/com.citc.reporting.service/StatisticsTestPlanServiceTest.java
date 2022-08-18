package com.citc.reporting.service;

import com.citc.reporting.dao.entity.*;
import com.citc.reporting.dao.mapper.primary.*;
import com.citc.reporting.dao.mapper.secondary.StatisticsTestPlanMapper;
import com.citc.reporting.dto.ApiDefinitionDto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.*;

import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
public class StatisticsTestPlanServiceTest {
    @InjectMocks
    private StatisticsTestPlanService statisticsTestPlanService;


    @Mock
    private ProjectMapper projectMapper;

    @Mock
    private TestPlanReportMapper testPlanReportMapper;

    @Mock
    private TestPlanReportDataMapper testPlanReportDataMapper;

    @Mock
    private StatisticsTestPlanMapper statisticsTestPlanMapper;

    @Mock
    private WorkspaceMapper workspaceMapper;

    @Mock
    private OrganizationMapper organizationMapper;

    @Mock
    private TestPlanMapper testPlanMapper;

    @Mock
    private ApiScenarioMapper apiScenarioMapper;

    @Mock
    private ApiTestCaseMapper apiTestCaseMapper;

    @Mock
    private TestPlanApiScenarioMapper testPlanApiScenarioMapper;

    @Mock
    private TestPlanApiCaseMapper testPlanApiCaseMapper;


    @Test
    public void execute() {
        String apiId = "apiId";
        List<ApiDefinitionDto> apiDefinitionDtos = new ArrayList<>();
        ApiDefinitionDto organization = new ApiDefinitionDto();
        organization.setId("id");
        organization.setWorspaceName("workspaceName");
        organization.setWorspaceId("workspaceId");
        organization.setProjectId("projectId");
        organization.setOrganizationName("organizationName");
        apiDefinitionDtos.add(organization);
        String testPlanId = "testPlanId";
        List<Project> projectListData = new ArrayList<>();
        Project project = new Project();
        project.setId("id");
        project.setDescription("description");
        project.setName("name");
        project.setJiraKey("key");
        project.setTapdId("tapdId");
        project.setRepeatable(false);
        project.setWorkspaceId("workspaceId");
        projectListData.add(project);
        Workspace workspace = new Workspace();
        workspace.setName("name");
        workspace.setOrganizationId("organizationId");
        workspace.setTfsId(2);
        workspace.setId("id");
        workspace.setTfsProjectId("tfsProjectId");
        Organization organizationData = new Organization();
        organizationData.setTfsId(3);
        organizationData.setName("name");
        organizationData.setCreateTime(System.currentTimeMillis());
        List<ApiDefinition> apiTestCaseList = new ArrayList<>();
        ApiDefinition apiDefinition = new ApiDefinition();
        apiDefinition.setId("apiDefinitionId");
        apiDefinition.setCreateTime(System.currentTimeMillis());
        apiDefinition.setUserId("userId");
        apiDefinition.setDescription("description");
        apiDefinition.setEnvironmentId("2");
        apiDefinition.setProjectId("projectId");
        apiTestCaseList.add(apiDefinition);
        List<Workspace> workspaces = new ArrayList<>();
        List<Organization> organizations = new ArrayList<>();
        organizations.add(organizationData);
        workspaces.add(workspace);
        Mockito.when(projectMapper.selectByExample(any())).thenReturn(projectListData);

        Mockito.when(workspaceMapper.selectByExample(any())).thenReturn(workspaces);
        Mockito.when(organizationMapper.selectByExample(any())).thenReturn(organizations);
        statisticsTestPlanService.execute();
    }


    @Test
    public void testPlanResetting() {
        String apiId = "apiId";
        List<ApiDefinitionDto> apiDefinitionDtos = new ArrayList<>();
        ApiDefinitionDto organization = new ApiDefinitionDto();
        organization.setId("id");
        organization.setWorspaceName("workspaceName");
        organization.setWorspaceId("workspaceId");
        organization.setProjectId("projectId");
        organization.setOrganizationName("organizationName");
        apiDefinitionDtos.add(organization);
        String testPlanId = "testPlanId";
        List<Project> projectListData = new ArrayList<>();
        Project project = new Project();
        project.setId("id");
        project.setDescription("description");
        project.setName("name");
        project.setJiraKey("key");
        project.setTapdId("tapdId");
        project.setRepeatable(false);
        project.setWorkspaceId("workspaceId");
        projectListData.add(project);
        Workspace workspace = new Workspace();
        workspace.setName("name");
        workspace.setOrganizationId("organizationId");
        workspace.setTfsId(2);
        workspace.setId("id");
        workspace.setTfsProjectId("tfsProjectId");
        Organization organizationData = new Organization();
        organizationData.setTfsId(3);
        organizationData.setName("name");
        organizationData.setCreateTime(System.currentTimeMillis());
        List<ApiDefinition> apiTestCaseList = new ArrayList<>();
        ApiDefinition apiDefinition = new ApiDefinition();
        apiDefinition.setId("apiDefinitionId");
        apiDefinition.setCreateTime(System.currentTimeMillis());
        apiDefinition.setUserId("userId");
        apiDefinition.setDescription("description");
        apiDefinition.setEnvironmentId("2");
        apiDefinition.setProjectId("projectId");
        apiTestCaseList.add(apiDefinition);
        List<Workspace> workspaces = new ArrayList<>();
        List<Organization> organizations = new ArrayList<>();
        organizations.add(organizationData);
        workspaces.add(workspace);
        Mockito.when(projectMapper.selectByExample(any())).thenReturn(projectListData);

        Mockito.when(workspaceMapper.selectByExample(any())).thenReturn(workspaces);
        Mockito.when(organizationMapper.selectByExample(any())).thenReturn(organizations);
        statisticsTestPlanService.testPlanResetting();
    }


    @Test
    public void setScenarioRelevanceApiAndCaseNum() {
        String apiId = "apiId";
        List<ApiDefinitionDto> apiDefinitionDtos = new ArrayList<>();
        ApiDefinitionDto organization = new ApiDefinitionDto();
        organization.setId("id");
        organization.setWorspaceName("workspaceName");
        organization.setWorspaceId("workspaceId");
        organization.setProjectId("projectId");
        organization.setOrganizationName("organizationName");
        apiDefinitionDtos.add(organization);
        String testPlanId = "testPlanId";
        List<Project> projectListData = new ArrayList<>();
        Project project = new Project();
        project.setId("id");
        project.setDescription("description");
        project.setName("name");
        project.setJiraKey("key");
        project.setTapdId("tapdId");
        project.setRepeatable(false);
        project.setWorkspaceId("workspaceId");
        projectListData.add(project);
        Workspace workspace = new Workspace();
        workspace.setName("name");
        workspace.setOrganizationId("organizationId");
        workspace.setTfsId(2);
        workspace.setId("id");
        workspace.setTfsProjectId("tfsProjectId");
        Organization organizationData = new Organization();
        organizationData.setTfsId(3);
        organizationData.setName("name");
        organizationData.setCreateTime(System.currentTimeMillis());
        List<ApiDefinition> apiTestCaseList = new ArrayList<>();
        ApiDefinition apiDefinition = new ApiDefinition();
        apiDefinition.setId("apiDefinitionId");
        apiDefinition.setCreateTime(System.currentTimeMillis());
        apiDefinition.setUserId("userId");
        apiDefinition.setDescription("description");
        apiDefinition.setEnvironmentId("2");
        apiDefinition.setProjectId("projectId");
        apiTestCaseList.add(apiDefinition);
        List<Workspace> workspaces = new ArrayList<>();
        List<Organization> organizations = new ArrayList<>();
        organizations.add(organizationData);
        workspaces.add(workspace);
        TestPlanReport testPlanReport = new TestPlanReport();
        testPlanReport.setId("id");
        testPlanReport.setStatus("status");
        testPlanReport.setStartTime(System.currentTimeMillis());
        testPlanReport.setTestPlanId("testPlanId");
        Set<String> uniqueCaseSet = new HashSet<>();
        Set<String> uniqueCaseSetList = new HashSet<>();
        Map<String, String> caseMap = new HashMap<>();
        List<String> scenarioList = new ArrayList<>();
        ReflectionTestUtils.invokeMethod(statisticsTestPlanService, "setScenarioRelevanceApiAndCaseNum", testPlanReport, uniqueCaseSet, uniqueCaseSetList, caseMap
                , scenarioList);
    }


}
