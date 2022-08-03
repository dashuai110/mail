package com.citc.reporting.service;

import com.citc.reporting.dao.entity.*;
import com.citc.reporting.dao.mapper.primary.OrganizationMapper;
import com.citc.reporting.dao.mapper.secondary.*;
import com.citc.reporting.dao.mapper.secondary.ext.*;
import com.citc.reporting.dto.ApiOldDynamicAgilePlanDto;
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

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
public class StatisticTablesServiceTest {

    @InjectMocks
    private StatisticTablesService statisticTablesService;

    @Mock
    StatisticsTestPlanApiCaseExecuteMapper statisticsTestPlanApiCaseExecuteMapper;

    @Mock
    ApiCaseCountIdMapper apiCaseCountIdMapper;

    @Mock
    StatisticsTestPlanExecuteMapper statisticsTestPlanExecuteMapper;

    @Mock
    ApiCountIdMapper apiCountIdMapper;

    @Mock
    StatisticsProjectInfoMapper statisticsProjectInfoMapper;

    @Mock
    private TestPlanExecuteService testPlanExecuteService;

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
    private ShrdcAfterStatisticsTestPlanApiCaseExecuteMapperExt shrdcAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private ShrdcAfterStatisticsTestPlanExecuteMapperExt shrdcAfterStatisticsTestPlanExecuteMapper;

    @Mock
    private ShrdcCollectionStatisticsTestPlanApiCaseExecuteMapperExt shrdcCollectionStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private ShrdcCollectionStatisticsTestPlanExecuteMapperExt shrdcCollectionStatisticsTestPlanExecuteMapper;

    @Mock
    private NetrdCollectionStatisticsTestPlanExecuteMapperExt netrdCollectionStatisticsTestPlanExecuteMapper;

    @Mock
    private NetrdCollectionStatisticsTestPlanApiCaseExecuteMapperExt netrdCollectionStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private NetrdAfterStatisticsTestPlanExecuteMapperExt netrdAfterStatisticsTestPlanExecuteMapper;

    @Mock
    private NetrdAfterStatisticsTestPlanApiCaseExecuteMapperExt netrdAfterStatisticsTestPlanApiCaseExecuteMapper;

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
    private OrganizationMapper organizationMapper;

    @Test
    public void addTestPlanApiCaseExecute() {
        List<String> projectIds = new ArrayList<>();
        projectIds.add("id");
        projectIds.add("test");
        projectIds.add("test2");
        ApiOldDynamicAgilePlanDto apiOldDynamicAgilePlanDtoList = null;

        ApiOldDynamicAgilePlanDto apiOldDynamicAgilePlanDto = statisticTablesService.selectTables("1656604800000L", "1656604800000L", projectIds, null);
        assertThat(apiOldDynamicAgilePlanDto).isEqualTo(apiOldDynamicAgilePlanDtoList);

    }


    @Test
    public void switchCollectionName() {
        String apiId = "apiId";
        List<String> apiDefinitionDtos = new ArrayList<>();
        apiDefinitionDtos.add("apiDefinitionDto");
        apiDefinitionDtos.add("apiDefinitionDto2");
        apiDefinitionDtos.add("apiDefinitionDto4");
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
        List<ApiTestCase> apiTestCaseList = new ArrayList<>();
        ApiTestCase apiTestCase = new ApiTestCase();
        apiTestCase.setApiDefinitionId("apiDefinitionId");
        apiTestCase.setCreateTime(System.currentTimeMillis());
        apiTestCase.setCreateUserId("userId");
        apiTestCase.setDescription("description");
        apiTestCase.setPriority("priority");
        apiTestCase.setProjectId("projectId");
        apiTestCaseList.add(apiTestCase);

        ReflectionTestUtils.invokeMethod(statisticTablesService, "switchCollectionName", "1", "1356604800000", "1856604800000", apiDefinitionDtos);
        ReflectionTestUtils.invokeMethod(statisticTablesService, "switchCollectionName", "2", "1356604800000", "1856604800000", apiDefinitionDtos);
        ReflectionTestUtils.invokeMethod(statisticTablesService, "switchCollectionName", "3", "1356604800000", "1856604800000", apiDefinitionDtos);
        ReflectionTestUtils.invokeMethod(statisticTablesService, "switchCollectionName", "4", "1356604800000", "1856604800000", apiDefinitionDtos);
        ReflectionTestUtils.invokeMethod(statisticTablesService, "switchCollectionName", "5", "1356604800000", "1856604800000", apiDefinitionDtos);
        ReflectionTestUtils.invokeMethod(statisticTablesService, "switchCollectionName", "6", "1356604800000", "1856604800000", apiDefinitionDtos);
        ReflectionTestUtils.invokeMethod(statisticTablesService, "switchCollectionName", "7", "1356604800000", "1856604800000", apiDefinitionDtos);
    }

}

