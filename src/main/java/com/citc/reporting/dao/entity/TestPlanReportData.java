package com.citc.reporting.dao.entity;

import lombok.Data;

import java.io.Serializable;

@Data
public class TestPlanReportData implements Serializable {

    private String id;

    private String testPlanReportId;

    private String executeResult;

    private String failurTestCases;

    private String moduleExecuteResult;

    private String apiCaseInfo;

    private String scenarioInfo;

    private String performanceInfo;

    private String issuesInfo;

    private static final long serialVersionUID = 1L;

}