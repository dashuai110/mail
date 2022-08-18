package com.citc.reporting.service;

import com.citc.reporting.dao.entity.ApiTestCase;
import com.citc.reporting.dao.entity.Organization;
import com.citc.reporting.dao.entity.Project;
import com.citc.reporting.dao.entity.Workspace;
import com.citc.reporting.dao.mapper.primary.ApiTestCaseMapper;
import com.citc.reporting.dao.mapper.primary.OrganizationMapper;
import com.citc.reporting.dao.mapper.primary.ProjectMapper;
import com.citc.reporting.dao.mapper.primary.WorkspaceMapper;
import com.citc.reporting.dao.mapper.secondary.ApiCaseCountIdMapper;
import com.citc.reporting.dao.mapper.secondary.StatisticsTestPlanApiCaseExecuteMapper;
import com.citc.reporting.dao.mapper.secondary.ext.*;
import com.citc.reporting.dto.ApiDefinitionDto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
public class StatisticsApiCaseInfoServiceTest {
    @InjectMocks
    private StatisticsApiCaseInfoService statisticsApiCaseInfoService;

    @Mock
    private ApiTestCaseMapper apiTestCaseMapper;

    @Mock
    private WorkspaceMapper workspaceMapper;

    @Mock
    private ProjectMapper projectMapper;

    @Mock
    private OrganizationMapper organizationMapper;

    @Mock
    private ApiCaseCountIdMapper apiCaseCountIdMapper;

    @Mock
    private FiveAfterStatisticsTestPlanApiCaseExecuteMapperExt fiveAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private FiveCollectionStatisticsTestPlanApiCaseExecuteMapperExt fiveCollectionStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private NetAfterStatisticsTestPlanApiCaseExecuteMapperExt netAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private NetCollectionStatisticsTestPlanApiCaseExecuteMapperExt netCollectionStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private NetpdAfterStatisticsTestPlanApiCaseExecuteMapperExt netpdAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private NetpdCollectionStatisticsTestPlanApiCaseExecuteMapperExt netpdCollectionStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private NetrdCollectionStatisticsTestPlanApiCaseExecuteMapperExt netrdCollectionStatisticsTestPlanApiCaseExecuteMapper;


    @Mock
    private NetrdAfterStatisticsTestPlanApiCaseExecuteMapperExt netrdAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private ShrdcAfterStatisticsTestPlanApiCaseExecuteMapperExt shrdcAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private ShrdcCollectionStatisticsTestPlanApiCaseExecuteMapperExt shrdcCollectionStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private WlcptobAfterStatisticsTestPlanApiCaseExecuteMapperExt wlcptobAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private WlcptobStatisticsTestPlanApiCaseExecuteMapperExt wlcptobStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private WlcptocAfterStatisticsTestPlanApiCaseExecuteMapperExt wlcptocAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private WlcptocStatisticsTestPlanApiCaseExecuteMapperExt wlcptocStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private StatisticsTestPlanApiCaseExecuteMapper statisticsTestPlanApiCaseExecuteMapper;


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
        project.setJiraKey("jiraKey");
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
        List<ApiTestCase> apiTestCaseList = new ArrayList<>();
        ApiTestCase apiTestCase = new ApiTestCase();
        apiTestCase.setApiDefinitionId("apiDefinitionId");
        apiTestCase.setCreateTime(System.currentTimeMillis());
        apiTestCase.setCreateUserId("createUserId");
        apiTestCase.setDescription("description");
        apiTestCase.setPriority("2");
        apiTestCase.setProjectId("projectId");
        apiTestCaseList.add(apiTestCase);
        Mockito.when(apiTestCaseMapper.selectAllProjectId(null)).thenReturn(apiTestCaseList);
        Mockito.when(projectMapper.selectByPrimaryKey(any())).thenReturn(project);

        Mockito.when(workspaceMapper.selectByPrimaryKey(any())).thenReturn(workspace);
        Mockito.when(organizationMapper.selectByPrimaryKey(any())).thenReturn(organizationData);
        statisticsApiCaseInfoService.execute();
    }


    @Test
    public void switchCollectionName() {
        String apiId = "apiId";
        List<String> apiDefinitionDtos = new ArrayList<>();
        apiDefinitionDtos.add("apiDefinitionDto1");
        apiDefinitionDtos.add("apiDefinitionDto2");
        apiDefinitionDtos.add("apiDefinitionDto3");
        String testPlanId = "testPlanId";
        List<Project> projectListData = new ArrayList<>();
        Project project = new Project();
        project.setId("id");
        project.setDescription("description");
        project.setName("name");
        project.setJiraKey("jiraKey");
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
        List<ApiTestCase> apiTestCaseList = new ArrayList<>();
        ApiTestCase apiTestCase = new ApiTestCase();
        apiTestCase.setApiDefinitionId("apiDefinitionId");
        apiTestCase.setCreateTime(System.currentTimeMillis());
        apiTestCase.setCreateUserId("createUserId");
        apiTestCase.setDescription("description");
        apiTestCase.setPriority("priority");
        apiTestCase.setProjectId("projectId");
        apiTestCaseList.add(apiTestCase);

        ReflectionTestUtils.invokeMethod(statisticsApiCaseInfoService, "switchCollectionName", 1, apiDefinitionDtos, 1856604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiCaseInfoService, "switchCollectionName", 2, apiDefinitionDtos, 1856604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiCaseInfoService, "switchCollectionName", 3, apiDefinitionDtos, 1856604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiCaseInfoService, "switchCollectionName", 4, apiDefinitionDtos, 1856604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiCaseInfoService, "switchCollectionName", 5, apiDefinitionDtos, 1856604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiCaseInfoService, "switchCollectionName", 6, apiDefinitionDtos, 1856604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiCaseInfoService, "switchCollectionName", 7, apiDefinitionDtos, 1856604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiCaseInfoService, "switchCollectionName", 1, apiDefinitionDtos, 1356604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiCaseInfoService, "switchCollectionName", 2, apiDefinitionDtos, 1356604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiCaseInfoService, "switchCollectionName", 3, apiDefinitionDtos, 1356604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiCaseInfoService, "switchCollectionName", 4, apiDefinitionDtos, 1356604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiCaseInfoService, "switchCollectionName", 5, apiDefinitionDtos, 1356604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiCaseInfoService, "switchCollectionName", 6, apiDefinitionDtos, 1356604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiCaseInfoService, "switchCollectionName", 7, apiDefinitionDtos, 1356604800000L);
    }


}
