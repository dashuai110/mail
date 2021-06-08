package com.citc.reporting.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TestPlanCaseDTO extends TestCaseWithDTO {

    private String executor;

    private String executorName;

    private String status;

    private String results;

    private String planId;

    private String planName;

    private String caseId;

    private String issues;

    private String reportId;

    private String model;

    private String projectName;

}
