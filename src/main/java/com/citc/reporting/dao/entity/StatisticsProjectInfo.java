package com.citc.reporting.dao.entity;

import lombok.Data;

import java.io.Serializable;

@Data
public class StatisticsProjectInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String id;

    private String organizationName;

    private String projectName;

    private Integer testCaseNum;

    private Integer apiCaseNum;

    private Integer scenarioNum;

    private Integer testPlanNum;

    private Integer loadTestNum;
}
