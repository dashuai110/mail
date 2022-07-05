package com.citc.reporting.example;

import com.citc.reporting.dao.entity.StatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.TestPlanReport;
import com.citc.reporting.dao.entity.WlcptobStatisticsTestPlanExecuteExample;
import com.citc.reporting.dao.entity.WlcptocAfterStatisticsTestPlanApiCaseExecuteExample;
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
public class WlcptocAfterStatisticsTestPlanApiCaseExecuteExampleTest {

    @InjectMocks
    private WlcptocAfterStatisticsTestPlanApiCaseExecuteExample apiScenarioExample;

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

        ReflectionTestUtils.invokeMethod(apiScenarioExample.createCriteria(),"andIdEqualTo","aaa");

        ReflectionTestUtils.invokeMethod(apiScenarioExample.createCriteria(),"andIdNotEqualTo","aaa");

        ReflectionTestUtils.invokeMethod(apiScenarioExample.createCriteria(),"andIdGreaterThan","aaa");

        ReflectionTestUtils.invokeMethod(apiScenarioExample.createCriteria(),"andIdGreaterThanOrEqualTo","aaa");

        ReflectionTestUtils.invokeMethod(apiScenarioExample.createCriteria(),"andIdLessThan","aaa");
        ReflectionTestUtils.invokeMethod(apiScenarioExample.createCriteria(),"andIdLessThanOrEqualTo","aaa");

        ReflectionTestUtils.invokeMethod(apiScenarioExample.createCriteria(),"andIdLike","aaa");
        ReflectionTestUtils.invokeMethod(apiScenarioExample.createCriteria(),"andIdNotLike","aaa");
        ReflectionTestUtils.invokeMethod(apiScenarioExample.createCriteria(),"andIdBetween","aaa","ffff");
        ReflectionTestUtils.invokeMethod(apiScenarioExample.createCriteria(),"andIdNotBetween","aaa","ffff");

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
