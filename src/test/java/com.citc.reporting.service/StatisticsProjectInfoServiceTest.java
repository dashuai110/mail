package com.citc.reporting.service;

import com.citc.reporting.dao.entity.ApiDefinition;
import com.citc.reporting.dao.entity.Organization;
import com.citc.reporting.dao.entity.Project;
import com.citc.reporting.dao.entity.Workspace;
import com.citc.reporting.dao.mapper.primary.*;
import com.citc.reporting.dao.mapper.secondary.StatisticsProjectInfoMapper;
import com.citc.reporting.dao.mapper.secondary.TfsTestAssociatedMapper;
import com.citc.reporting.dto.ApiDefinitionDto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
public class StatisticsProjectInfoServiceTest {
    @InjectMocks
    private StatisticsProjectInfoService statisticsProjectInfoService;

    @Mock
    private StatisticsProjectInfoMapper statisticsProjectInfoMapper;

    @Mock
    private ProjectMapper projectMapper;

    @Mock
    private TestPlanMapper testPlanMapper;

    @Mock
    private LoadTestMapper loadTestMapper;

    @Mock
    private TestCaseMapper testCaseMapper;

    @Mock
    private ApiTestCaseMapper apiTestCaseMapper;

    @Mock
    private TfsTestAssociatedMapper tfsTestAssociatedMapper;

    @Mock
    private ExtApiDefinitionMapper extApiDefinitionMapper;

    @Mock
    private ApiScenarioMapper apiScenarioMapper;

    @Mock
    private WorkspaceMapper workspaceMapper;

    @Mock
    private OrganizationMapper organizationMapper;

    @Mock
    private ApiDefinitionMapper apiDefinitionMapper;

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
        statisticsProjectInfoService.execute();
    }
}
