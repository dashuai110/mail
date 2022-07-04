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

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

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
    private  ApiCaseCountIdMapper apiCaseCountIdMapper;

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
    private ShrdcAfterStatisticsTestPlanApiCaseExecuteMapperExt  shrdcAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private ShrdcCollectionStatisticsTestPlanApiCaseExecuteMapperExt  shrdcCollectionStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private WlcptobAfterStatisticsTestPlanApiCaseExecuteMapperExt  wlcptobAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private WlcptobStatisticsTestPlanApiCaseExecuteMapperExt wlcptobStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private  WlcptocAfterStatisticsTestPlanApiCaseExecuteMapperExt  wlcptocAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private  WlcptocStatisticsTestPlanApiCaseExecuteMapperExt wlcptocStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private StatisticsTestPlanApiCaseExecuteMapper statisticsTestPlanApiCaseExecuteMapper;




    @Test
    public void execute(){
        String apiId = "111";
        List<ApiDefinitionDto> apiDefinitionDtos=new ArrayList<>();
        ApiDefinitionDto organization = new ApiDefinitionDto();
        organization.setId("222");
        organization.setWorspaceName("333");
        organization.setWorspaceId("workspaceid");
        organization.setProjectId("projectid");
        organization.setOrganizationName("orgnizationn");
        apiDefinitionDtos.add(organization);
        String testPlanId = "888";
        List<Project>  projectListData = new ArrayList<>();
        Project project=new Project();
        project.setId("id");
        project.setDescription("description");
        project.setName("name");
        project.setJiraKey("key");
        project.setTapdId("tapid");
        project.setRepeatable(false);
        project.setWorkspaceId("aaa");
        projectListData.add(project);
        Workspace workspace=new Workspace();
        workspace.setName("name");
        workspace.setOrganizationId("id");
        workspace.setTfsId(2);
        workspace.setId("id");
        workspace.setTfsProjectId("tfsprojectid");
        Organization organizationData=new Organization();
        organizationData.setTfsId(3);
        organizationData.setName("name");
        organizationData.setCreateTime(System.currentTimeMillis());
        List<ApiTestCase> apiTestCaseList = new ArrayList<>();
        ApiTestCase apiTestCase=new ApiTestCase();
        apiTestCase.setApiDefinitionId("apidefinitionid");
        apiTestCase.setCreateTime(System.currentTimeMillis());
        apiTestCase.setCreateUserId("userId");
        apiTestCase.setDescription("description");
        apiTestCase.setPriority("2");
        apiTestCase.setProjectId("projectid");
        apiTestCaseList.add(apiTestCase);
        Mockito.when(apiTestCaseMapper.selectAllProjectId(null)).thenReturn(apiTestCaseList);
        Mockito.when(projectMapper.selectByPrimaryKey("projectid")).thenReturn(project);

        Mockito.when(workspaceMapper.selectByPrimaryKey("aaa")).thenReturn(workspace);
        Mockito.when(organizationMapper.selectByPrimaryKey("id")).thenReturn(organizationData);
        statisticsApiCaseInfoService.execute();
    }


    @Test
    public void switchCollectionName(){
        String apiId = "111";
        List<String> apiDefinitionDtos=new ArrayList<>();
        apiDefinitionDtos.add("222");
        apiDefinitionDtos.add("333");
        apiDefinitionDtos.add("444");
        String testPlanId = "888";
        List<Project>  projectListData = new ArrayList<>();
        Project project=new Project();
        project.setId("id");
        project.setDescription("description");
        project.setName("name");
        project.setJiraKey("key");
        project.setTapdId("tapid");
        project.setRepeatable(false);
        project.setWorkspaceId("aaa");
        projectListData.add(project);
        Workspace workspace=new Workspace();
        workspace.setName("name");
        workspace.setOrganizationId("id");
        workspace.setTfsId(2);
        workspace.setId("id");
        workspace.setTfsProjectId("tfsprojectid");
        Organization organizationData=new Organization();
        organizationData.setTfsId(3);
        organizationData.setName("name");
        organizationData.setCreateTime(System.currentTimeMillis());
        List<ApiTestCase> apiTestCaseList = new ArrayList<>();
        ApiTestCase apiTestCase=new ApiTestCase();
        apiTestCase.setApiDefinitionId("apidefinitionid");
        apiTestCase.setCreateTime(System.currentTimeMillis());
        apiTestCase.setCreateUserId("userId");
        apiTestCase.setDescription("description");
        apiTestCase.setPriority("2");
        apiTestCase.setProjectId("projectid");
        apiTestCaseList.add(apiTestCase);

        ReflectionTestUtils.invokeMethod(statisticsApiCaseInfoService,"switchCollectionName",1, apiDefinitionDtos,1856604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiCaseInfoService,"switchCollectionName",2, apiDefinitionDtos,1856604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiCaseInfoService,"switchCollectionName",3, apiDefinitionDtos,1856604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiCaseInfoService,"switchCollectionName",4, apiDefinitionDtos,1856604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiCaseInfoService,"switchCollectionName",5, apiDefinitionDtos,1856604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiCaseInfoService,"switchCollectionName",6, apiDefinitionDtos,1856604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiCaseInfoService,"switchCollectionName",7, apiDefinitionDtos,1856604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiCaseInfoService,"switchCollectionName",1, apiDefinitionDtos,1356604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiCaseInfoService,"switchCollectionName",2, apiDefinitionDtos,1356604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiCaseInfoService,"switchCollectionName",3, apiDefinitionDtos,1356604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiCaseInfoService,"switchCollectionName",4, apiDefinitionDtos,1356604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiCaseInfoService,"switchCollectionName",5, apiDefinitionDtos,1356604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiCaseInfoService,"switchCollectionName",6, apiDefinitionDtos,1356604800000L);
        ReflectionTestUtils.invokeMethod(statisticsApiCaseInfoService,"switchCollectionName",7, apiDefinitionDtos,1356604800000L);
    }

    
    
}
