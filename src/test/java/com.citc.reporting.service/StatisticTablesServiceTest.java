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
    private NetpdwAfterStatisticsTestPlanApiCaseExecuteMapperExt netpdwAfterStatisticsTestPlanApiCaseExecuteMapper;

    @Mock
    private NetpdWcollectionStatisticsTestPlanApiCaseExecuteMapperExt netpdWcollectionStatisticsTestPlanApiCaseExecuteMapper;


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
    public void addTestPlanApiCaseExecute(){
        List<String> projectIds=new ArrayList<>();
        projectIds.add("id");
        projectIds.add("test");
        projectIds.add("test");
        ApiOldDynamicAgilePlanDto  apiOldDynamicAgilePlanDtoList=null;

        ApiOldDynamicAgilePlanDto  apiOldDynamicAgilePlanDto=  statisticTablesService.selectTables("1656604800000L","1656604800000L",projectIds,null);
        assertThat(apiOldDynamicAgilePlanDto).isEqualTo(apiOldDynamicAgilePlanDtoList);

    }

    @Test
    public void transferAfterTables(){
        List<String> projectIds=new ArrayList<>();
        projectIds.add("id");
        projectIds.add("test");
        projectIds.add("test");
        ApiOldDynamicAgilePlanDto  apiOldDynamicAgilePlanDtoList=null;
        Organization organization = new Organization();
        organization.setTfsId(1);
        Mockito.when(organizationMapper.selectByPrimaryKey("organizationId")).thenReturn(organization);

//        statisticTablesService.transferAfterTables("organizationId",System.currentTimeMillis(),System.currentTimeMillis());

    }

//    @Test
//    public void switchCollectionName(){
//        String apiId = "111";
//        List<StatisticsTestPlanApiCaseExecute> testPlanApiCaseExecutes=new ArrayList<>();
//        Organization organization = new Organization();
//        organization.setId("222");
//        organization.setName("333");
//        Workspace workspace = new Workspace();
//        workspace.setId("444");
//        workspace.setName("555");
//        Project project = new Project();
//        project.setName("666");
//        TestPlan testPlan = new TestPlan();
//        testPlan.setProjectId("777");
//        String testPlanId = "888";
//        long execTime=132465798123L;
//        List<StatisticsTestPlanExecute> testPlanExecuteList=new ArrayList<>();
//        StatisticsTestPlanExecute statisticsTestPlanExecute=new StatisticsTestPlanExecute();
//        statisticsTestPlanExecute.setWorkspaceId("w");
//        testPlanExecuteList.add(statisticsTestPlanExecute);
//        List<StatisticsTestPlanApiCaseExecute> testPlanApiCaseExecuteList=new ArrayList<>();
//        StatisticsTestPlanApiCaseExecute statisticsTestPlanApiCaseExecute=new StatisticsTestPlanApiCaseExecute();
//        statisticsTestPlanApiCaseExecute.setApiCaseId("apicaseid");
//        testPlanApiCaseExecuteList.add(statisticsTestPlanApiCaseExecute);
//        statisticTablesService.switchCollectionAfterName("1",1656604800000L,testPlanExecuteList,testPlanApiCaseExecuteList);
//        statisticTablesService.switchCollectionAfterName("2",1656604800000L,testPlanExecuteList,testPlanApiCaseExecuteList);
//        statisticTablesService.switchCollectionAfterName("3",1656604800000L,testPlanExecuteList,testPlanApiCaseExecuteList);
//        statisticTablesService.switchCollectionAfterName("4",1656604800000L,testPlanExecuteList,testPlanApiCaseExecuteList);
//        statisticTablesService.switchCollectionAfterName("5",1656604800000L,testPlanExecuteList,testPlanApiCaseExecuteList);
//        statisticTablesService.switchCollectionAfterName("6",1656604800000L,testPlanExecuteList,testPlanApiCaseExecuteList);
//        statisticTablesService.switchCollectionAfterName("7",1656604800000L,testPlanExecuteList,testPlanApiCaseExecuteList);
//    }

    }

