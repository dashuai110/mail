package com.citc.reporting.example;

import com.citc.reporting.dao.entity.ApiDefinitionExample;
import com.citc.reporting.dao.entity.StatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.TestPlanReport;
import com.citc.reporting.dao.example.ApiScenarioExample;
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
public class ApiDefinitionExampleTest {
    @InjectMocks
    private ApiDefinitionExample apiDefinitionExample;

    @Test
    public void setRelevanceApiCaseInfo(){
        TestPlanReport testPlanReport=new TestPlanReport();
        testPlanReport.setStatus("status");
        testPlanReport.setId("id");
        List<StatisticsTestPlanApiCaseExecute> saveList=new ArrayList<>();
        ProjectDTO projectDTO=new ProjectDTO();

        ReflectionTestUtils.invokeMethod(apiDefinitionExample.createCriteria(),"addCriterion","aaa");

        ReflectionTestUtils.invokeMethod(apiDefinitionExample.createCriteria(),"addCriterion","aaa","fffff","ddddaa","kkkkk");
        ReflectionTestUtils.invokeMethod(apiDefinitionExample.createCriteria(),"addCriterion","aaa","fffff","ddddaa","kkkkk");

        ReflectionTestUtils.invokeMethod(apiDefinitionExample.createCriteria(),"addCriterion","aaa","fffff","dddd");
        ReflectionTestUtils.invokeMethod(apiDefinitionExample.createCriteria(),"andIdIsNotNull");

        ReflectionTestUtils.invokeMethod(apiDefinitionExample.createCriteria(),"andIdEqualTo","aaa");

        ReflectionTestUtils.invokeMethod(apiDefinitionExample.createCriteria(),"andIdNotEqualTo","aaa");

        ReflectionTestUtils.invokeMethod(apiDefinitionExample.createCriteria(),"andIdGreaterThan","aaa");
        apiDefinitionExample.or();
        apiDefinitionExample.clear();
        String data= apiDefinitionExample.getOrderByClause();
        apiDefinitionExample.setDistinct(false);
        assertThat(data).isEqualTo(null);
        apiDefinitionExample.getOrderByClause();
        boolean isOrder= apiDefinitionExample.isDistinct();
        assertThat(isOrder).isEqualTo(false);

    }

}
