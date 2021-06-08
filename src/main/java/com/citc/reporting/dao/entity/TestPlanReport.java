package com.citc.reporting.dao.entity;

import lombok.Data;

import java.io.Serializable;

@Data
public class TestPlanReport implements Serializable {

    private String id;

    private String testPlanId;

    private Long createTime;

    private Long updateTime;

    private String name;

    private String status;

    private String triggerMode;

    private String creator;

    private Long startTime;

    private Long endTime;

    private Byte isApiCaseExecuting;

    private Byte isScenarioExecuting;

    private Byte isPerformanceExecuting;

    private String principal;

    private String components;

    private static final long serialVersionUID = 1L;

}