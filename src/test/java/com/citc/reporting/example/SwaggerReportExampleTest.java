package com.citc.reporting.example;

import com.citc.reporting.dao.entity.StatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.StatisticsTestPlanExecuteExample;
import com.citc.reporting.dao.entity.SwaggerReportExample;
import com.citc.reporting.dao.entity.TestPlanReport;
import com.citc.reporting.dto.ProjectDTO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
public class SwaggerReportExampleTest {

    @InjectMocks
    private SwaggerReportExample apiScenarioExample;
    @Test
    public void setRelevanceApiCaseInfo(){
        TestPlanReport testPlanReport=new TestPlanReport();
        testPlanReport.setStatus("status");
        testPlanReport.setId("id");
        List<StatisticsTestPlanApiCaseExecute> saveList=new ArrayList<>();
        ProjectDTO projectDTO=new ProjectDTO();

        ReflectionTestUtils.invokeMethod(apiScenarioExample.createCriteria(),"addCriterion","aaa");

        ReflectionTestUtils.invokeMethod(apiScenarioExample.createCriteria(),"addCriterion","aaa","fffff","ddddaa","kkkkk");
        ReflectionTestUtils.invokeMethod(apiScenarioExample.createCriteria(),"addCriterion","aaa","fffff","ddddaa","kkkkk");

        ReflectionTestUtils.invokeMethod(apiScenarioExample.createCriteria(),"addCriterion","aaa","fffff","dddd");
        ReflectionTestUtils.invokeMethod(apiScenarioExample.createCriteria(),"andIdIsNotNull");

        ReflectionTestUtils.invokeMethod(apiScenarioExample.createCriteria(),"andIdEqualTo",100L);

        ReflectionTestUtils.invokeMethod(apiScenarioExample.createCriteria(),"andIdNotEqualTo",100L);

        ReflectionTestUtils.invokeMethod(apiScenarioExample.createCriteria(),"andIdGreaterThan",100L);

        ReflectionTestUtils.invokeMethod(apiScenarioExample.createCriteria(),"andIdGreaterThanOrEqualTo",100L);
        ReflectionTestUtils.invokeMethod(apiScenarioExample.createCriteria(),"andIdLessThan",100L);
        ReflectionTestUtils.invokeMethod(apiScenarioExample.createCriteria(),"andIdLessThanOrEqualTo",100L);
        
        apiScenarioExample.or();
        apiScenarioExample.clear();

        String data= apiScenarioExample.getOrderByClause();
        apiScenarioExample.setDistinct(false);
        apiScenarioExample.setOrderByClause("data");
        assertThat(data).isEqualTo(null);
        apiScenarioExample.getOrderByClause();
        boolean isOrder= apiScenarioExample.isDistinct();
        assertThat(isOrder).isEqualTo(false);
    }
}
