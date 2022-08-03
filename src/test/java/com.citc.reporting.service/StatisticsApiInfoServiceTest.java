package com.citc.reporting.service;

import com.citc.reporting.dao.entity.*;
import com.citc.reporting.dao.mapper.primary.ApiDefinitionMapper;
import com.citc.reporting.dao.mapper.primary.OrganizationMapper;
import com.citc.reporting.dao.mapper.primary.ProjectMapper;
import com.citc.reporting.dao.mapper.primary.WorkspaceMapper;
import com.citc.reporting.dao.mapper.secondary.ApiCountIdMapper;
import com.citc.reporting.dao.mapper.secondary.StatisticsTestPlanExecuteMapper;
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
public class StatisticsApiInfoServiceTest {
    @InjectMocks
    private StatisticsApiInfoService statisticsApiInfoService;

    @Mock
    private ApiDefinitionMapper apiDefinitionMapper;

    @Mock
    private WorkspaceMapper workspaceMapper;

    @Mock
    private ProjectMapper projectMapper;

    @Mock
    private OrganizationMapper organizationMapper;

    @Mock
    private NetAfterStatisticsTestPlanApiCaseExecuteMapperExt netAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private NetCollectionStatisticsTestPlanApiCaseExecuteMapperExt netCollectionStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private NetAfterStatisticsTestPlanExecuteMapperExt netAfterStatisticsTestPlanExecuteMapper;

    @Mock
    private NetCollectionStatisticsTestPlanExecuteMapperExt netCollectionStatisticsTestPlanExecuteMapper;

    @Mock
    private WlcptocAfterStatisticsTestPlanApiCaseExecuteMapperExt wlcptocAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private WlcptocAfterStatisticsTestPlanExecuteMapperExt wlcptocAfterStatisticsTestPlanExecuteMapper;

    @Mock
    private WlcptocStatisticsTestPlanApiCaseExecuteMapperExt wlcptocStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private WlcptocStatisticsTestPlanExecuteMapperExt wlcptocStatisticsTestPlanExecuteMapper;

    @Mock
    private NetrdCollectionStatisticsTestPlanExecuteMapperExt netrdCollectionStatisticsTestPlanExecuteMapper;

    @Mock
    private NetrdCollectionStatisticsTestPlanApiCaseExecuteMapperExt netrdCollectionStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private NetrdAfterStatisticsTestPlanExecuteMapperExt netrdAfterStatisticsTestPlanExecuteMapper;

    @Mock
    private NetrdAfterStatisticsTestPlanApiCaseExecuteMapperExt netrdAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private ShrdcAfterStatisticsTestPlanApiCaseExecuteMapperExt shrdcAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private ShrdcAfterStatisticsTestPlanExecuteMapperExt shrdcAfterStatisticsTestPlanExecuteMapper;

    @Mock
    private ShrdcCollectionStatisticsTestPlanApiCaseExecuteMapperExt shrdcCollectionStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private ShrdcCollectionStatisticsTestPlanExecuteMapperExt shrdcCollectionStatisticsTestPlanExecuteMapper;

    @Mock
    private WlcptobAfterStatisticsTestPlanApiCaseExecuteMapperExt wlcptobAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private WlcptobAfterStatisticsTestPlanExecuteMapperExt wlcptobAfterStatisticsTestPlanExecuteMapper;

    @Mock
    private WlcptobStatisticsTestPlanApiCaseExecuteMapperExt wlcptobStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private WlcptobStatisticsTestPlanExecuteMapperExt wlcptobStatisticsTestPlanExecuteMapper;

    @Mock
    private NetpdAfterStatisticsTestPlanApiCaseExecuteMapperExt netpdAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private NetpdAfterStatisticsTestPlanExecuteMapperExt netpdAfterStatisticsTestPlanExecuteMapper;

    @Mock
    private NetpdCollectionStatisticsTestPlanApiCaseExecuteMapperExt netpdCollectionStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private NetpdCollectionStatisticsTestPlanExecuteMapperExt netpdCollectionStatisticsTestPlanExecuteMapper;

    @Mock
    private FiveAfterStatisticsTestPlanApiCaseExecuteMapperExt fiveAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private FiveAfterStatisticsTestPlanExecuteMapperExt fiveAfterStatisticsTestPlanExecuteMapper;

    @Mock
    private FiveCollectionStatisticsTestPlanApiCaseExecuteMapperExt fiveCollectionStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private FiveCollectionStatisticsTestPlanExecuteMapperExt fiveCollectionStatisticsTestPlanExecuteMapper;

    @Mock
    ApiCountIdMapper apiCountIdMapper;

    @Mock
    StatisticsTestPlanExecuteMapper statisticsTestPlanExecuteMapper;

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
        List<ApiDefinition> apiTestCaseList = new ArrayList<>();
        ApiDefinition apiDefinition = new ApiDefinition();
        apiDefinition.setId("apiDefinitionId");
        apiDefinition.setCreateTime(System.currentTimeMillis());
        apiDefinition.setUserId("userId");
        apiDefinition.setDescription("description");
        apiDefinition.setEnvironmentId("2");
        apiDefinition.setProjectId("projectId");
        apiTestCaseList.add(apiDefinition);
        Mockito.when(apiDefinitionMapper.selectByExample(null)).thenReturn(apiTestCaseList);
        Mockito.when(projectMapper.selectByPrimaryKey(any())).thenReturn(project);

        Mockito.when(workspaceMapper.selectByPrimaryKey(any())).thenReturn(workspace);
        Mockito.when(organizationMapper.selectByPrimaryKey(any())).thenReturn(organizationData);
        statisticsApiInfoService.execute();
    }

    @Test
    public void switchCollectionName() {
        String apiId = "apiId";
        List<ApiDefinitionDto> apiDefinitionDtos = new ArrayList<>();
        ApiDefinitionDto apiDefinitionDto = new ApiDefinitionDto();
        apiDefinitionDto.setId("id");
        apiDefinitionDto.setWorspaceName("workspaceName");
        apiDefinitionDto.setWorspaceId("workspaceId");
        apiDefinitionDto.setProjectId("projectId");
        apiDefinitionDto.setOrganizationName("organizationName");
        apiDefinitionDtos.add(apiDefinitionDto);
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
        List<ApiDefinition> apiDefinitionList = new ArrayList<>();
        ApiDefinition apiDefinition = new ApiDefinition();
        apiDefinition.setId("apiDefinitionId");
        apiDefinition.setCreateTime(System.currentTimeMillis());
        apiDefinition.setUserId("userId");
        apiDefinition.setDescription("description");
        apiDefinition.setEnvironmentId("2");
        apiDefinition.setProjectId("projectId");
        apiDefinitionList.add(apiDefinition);

        ReflectionTestUtils.invokeMethod(statisticsApiInfoService, "switchCollectionName", 1, apiDefinitionDtos, 1856604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiInfoService, "switchCollectionName", 2, apiDefinitionDtos, 1856604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiInfoService, "switchCollectionName", 3, apiDefinitionDtos, 1856604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiInfoService, "switchCollectionName", 4, apiDefinitionDtos, 1856604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiInfoService, "switchCollectionName", 5, apiDefinitionDtos, 1856604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiInfoService, "switchCollectionName", 6, apiDefinitionDtos, 1856604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiInfoService, "switchCollectionName", 7, apiDefinitionDtos, 1856604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiInfoService, "switchCollectionName", 1, apiDefinitionDtos, 1356604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiInfoService, "switchCollectionName", 2, apiDefinitionDtos, 1356604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiInfoService, "switchCollectionName", 3, apiDefinitionDtos, 1356604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiInfoService, "switchCollectionName", 4, apiDefinitionDtos, 1356604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiInfoService, "switchCollectionName", 5, apiDefinitionDtos, 1356604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiInfoService, "switchCollectionName", 6, apiDefinitionDtos, 1356604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiInfoService, "switchCollectionName", 7, apiDefinitionDtos, 1356604800000L);
    }

}
