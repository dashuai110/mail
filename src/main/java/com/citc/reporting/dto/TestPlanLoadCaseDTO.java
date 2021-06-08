package com.citc.reporting.dto;

import com.citc.reporting.dao.pojo.TestPlanLoadCase;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TestPlanLoadCaseDTO extends TestPlanLoadCase {

    private String userName;

    private String caseName;

    private String projectName;

    private String caseStatus;

    private String num;

}
