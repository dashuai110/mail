package com.citc.reporting.example;

import com.citc.reporting.dao.entity.StatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.TestPlanReport;
import com.citc.reporting.dao.example.ApiScenarioExample;
import com.citc.reporting.dto.ProjectDTO;
import com.citc.reporting.service.StatisticsTestPlanService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.ArrayList;
import java.util.List;

@ExtendWith(MockitoExtension.class)
public class ApiScenarioExampleTest {
    @InjectMocks
    private ApiScenarioExample apiScenarioExample;

    @Test
    public void setRelevanceApiCaseInfo(){
        TestPlanReport testPlanReport=new TestPlanReport();
        testPlanReport.setStatus("status");
        testPlanReport.setId("id");
        List<StatisticsTestPlanApiCaseExecute> saveList=new ArrayList<>();
        ProjectDTO projectDTO=new ProjectDTO();

        ReflectionTestUtils.invokeMethod(apiScenarioExample.createCriteria(),"addCriterion","aaa");


    }

    @Test
    public void addCriterion(){
        TestPlanReport testPlanReport=new TestPlanReport();
        testPlanReport.setStatus("status");
        testPlanReport.setId("id");
        List<StatisticsTestPlanApiCaseExecute> saveList=new ArrayList<>();
        ProjectDTO projectDTO=new ProjectDTO();

        ReflectionTestUtils.invokeMethod(apiScenarioExample.createCriteria(),"addCriterion","aaa","fffff","ddddaa","kkkkk");


    }


    @Test
    public void addCriterionData(){
        TestPlanReport testPlanReport=new TestPlanReport();
        testPlanReport.setStatus("status");
        testPlanReport.setId("id");
        List<StatisticsTestPlanApiCaseExecute> saveList=new ArrayList<>();
        ProjectDTO projectDTO=new ProjectDTO();

        ReflectionTestUtils.invokeMethod(apiScenarioExample.createCriteria(),"addCriterion","aaa","fffff","dddd");


    }



}
