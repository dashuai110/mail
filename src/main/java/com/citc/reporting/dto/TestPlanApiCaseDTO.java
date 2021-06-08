package com.citc.reporting.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TestPlanApiCaseDTO extends ApiTestCaseDTO {

    private String environmentId;

    private String caseId;

    private String execResult;

}
