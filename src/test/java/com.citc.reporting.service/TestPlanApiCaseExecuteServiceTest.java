package com.citc.reporting.service;

import com.citc.reporting.dao.entity.StatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.TestPlanReport;
import com.citc.reporting.dto.ProjectDTO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.ArrayList;
import java.util.List;

@ExtendWith(MockitoExtension.class)
public class TestPlanApiCaseExecuteServiceTest {

    @InjectMocks
    private TestPlanApiCaseExecuteService testPlanApiCaseExecuteService;


    @Test
    public void addTestPlanExecute(){
        String apiCaseId = "111";
        TestPlanReport testPlanReport=new TestPlanReport();
        testPlanReport.setTestPlanId("222");
        testPlanReport.setStartTime(1652695283000L);
        List< StatisticsTestPlanApiCaseExecute > saveList = new ArrayList<>();
        ProjectDTO projectDTO = new ProjectDTO();
        projectDTO.setId("333");
        projectDTO.setName("444");
        projectDTO.setOrganizationName("555");
        projectDTO.setOrganizationId("666");
        projectDTO.setWorkspaceId("777");
        projectDTO.setWorkspaceName("888");
        ReflectionTestUtils.invokeMethod(testPlanApiCaseExecuteService,"addTestPlanExecute",apiCaseId,testPlanReport,saveList,projectDTO);
    }

}
