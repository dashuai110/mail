package com.citc.reporting.dao.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
public class StatisticsTestPlan implements Serializable {

    private static final long serialVersionUID = 1L;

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

    public StatisticsTestPlan() {
        this.scenarioNum = 0;
        this.apiCaseNum = 0;
        this.testCaseNum = 0;
        this.loadTestNum = 0;
        this.successScenarioNum = 0;
        this.successApiCaseNum = 0;
        this.successTestCaseNum = 0;
        this.successLoadTestNum = 0;
        this.failureScenarioNum = 0;
        this.failureApiCaseNum = 0;
        this.failureTestCaseNum = 0;
        this.failureLoadTestNum = 0;
        this.successScenarioRate = 0f;
        this.successApiCaseRate = 0f;
        this.successTestCaseRate = 0f;
        this.successLoadTestRate = 0f;
        this.skipTestCaseNum = 0;
        this.issuesNum = 0;
    }
}
