package com.citc.reporting.service;

import com.citc.reporting.dao.entity.Organization;
import com.citc.reporting.dao.entity.Project;
import com.citc.reporting.dao.entity.StatisticsTestPlanExecute;
import com.citc.reporting.dao.entity.TestPlan;
import com.citc.reporting.dao.entity.Workspace;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.ArrayList;
import java.util.List;

@ExtendWith(MockitoExtension.class)
public class TestPlanExecuteServiceTest {

    @InjectMocks
    private TestPlanExecuteService testPlanExecuteService;

    @Test
    public void addTestPlanExecute(){
        String apiId = "111";
        List<StatisticsTestPlanExecute> testPlanExecuteList =  new ArrayList<>();
        Organization organization = new Organization();
        organization.setId("222");
        organization.setName("333");
        Workspace workspace = new Workspace();
        workspace.setId("444");
        workspace.setName("555");
        Project project = new Project();
        project.setName("666");
        TestPlan testPlan = new TestPlan();
        testPlan.setProjectId("777");
        String testPlanId = "888";
        long execTime=132465798123L;
        ReflectionTestUtils.invokeMethod(testPlanExecuteService,"addTestPlanExecute",apiId,testPlanExecuteList,organization,workspace,project,testPlan,testPlanId,execTime);

    }


}
