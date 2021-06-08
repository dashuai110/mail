package com.citc.reporting.dao.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
public class StatisticsTestPlan implements Serializable {

    private String id;

    private String organizationName;

    private String projectName;

    private String testPlanName;

    private String testPlanReportName;

    private String triggerMode;

    private Date startTime;

    private Date endTime;

    private Integer scenarioNum;

    private Integer apiCaseNum;

    private Integer testCaseNum;

    private Integer loadTestNum;

    private Integer successScenarioNum;

    private Integer successApiCaseNum;

    private Integer successTestCaseNum;

    private Integer successLoadTestNum;

    private Integer failureScenarioNum;

    private Integer failureApiCaseNum;

    private Integer failureTestCaseNum;

    private Integer failureLoadTestNum;

    private Float successScenarioRate;

    private Float successApiCaseRate;

    private Float successTestCaseRate;

    private Float successLoadTestRate;

    private Integer skipTestCaseNum;

    private Integer issuesNum;

    private static final long serialVersionUID = 1L;

}