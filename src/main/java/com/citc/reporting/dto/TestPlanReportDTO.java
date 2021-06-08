package com.citc.reporting.dto;

import com.citc.reporting.dao.pojo.Issues;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class TestPlanReportDTO {

    private String id;

    private String testPlanId;

    private String name;

    private String testPlanName;

    private String creator;

    private long createTime;

    private String triggerMode;

    private String status;

    private String reportComponents;

    private TestCaseReportAdvanceStatusResultDTO executeResult;

    private List<TestCaseReportModuleResultDTO> moduleExecuteResult;

    private FailureTestCasesAdvanceDTO failureTestCases;

    private List<Issues> Issues;

    private List<String> executors;

    private String principal;

    private Long startTime;

    private Long endTime;

    private String projectName;

}