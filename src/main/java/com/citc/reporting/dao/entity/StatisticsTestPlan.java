package com.citc.reporting.dao.entity;

import java.io.Serializable;

public class StatisticsTestPlan implements Serializable {
    private String id;

    private String organizationName;

    private String projectName;

    private Integer testPlanNum;

    private Integer apiDefinitionNum;

    private Integer scenarioNum;

    private Integer apiCaseNum;

    private Integer testCaseNum;

    private Integer loadTestNum;

    private String organizationId;

    private String projectId;

    private Long createTime;

    private static final long serialVersionUID = 1L;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id == null ? null : id.trim();
    }

    public String getOrganizationName() {
        return organizationName;
    }

    public void setOrganizationName(String organizationName) {
        this.organizationName = organizationName == null ? null : organizationName.trim();
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName == null ? null : projectName.trim();
    }

    public Integer getTestPlanNum() {
        return testPlanNum;
    }

    public void setTestPlanNum(Integer testPlanNum) {
        this.testPlanNum = testPlanNum;
    }

    public Integer getApiDefinitionNum() {
        return apiDefinitionNum;
    }

    public void setApiDefinitionNum(Integer apiDefinitionNum) {
        this.apiDefinitionNum = apiDefinitionNum;
    }

    public Integer getScenarioNum() {
        return scenarioNum;
    }

    public void setScenarioNum(Integer scenarioNum) {
        this.scenarioNum = scenarioNum;
    }

    public Integer getApiCaseNum() {
        return apiCaseNum;
    }

    public void setApiCaseNum(Integer apiCaseNum) {
        this.apiCaseNum = apiCaseNum;
    }

    public Integer getTestCaseNum() {
        return testCaseNum;
    }

    public void setTestCaseNum(Integer testCaseNum) {
        this.testCaseNum = testCaseNum;
    }

    public Integer getLoadTestNum() {
        return loadTestNum;
    }

    public void setLoadTestNum(Integer loadTestNum) {
        this.loadTestNum = loadTestNum;
    }

    public String getOrganizationId() {
        return organizationId;
    }

    public void setOrganizationId(String organizationId) {
        this.organizationId = organizationId == null ? null : organizationId.trim();
    }

    public String getProjectId() {
        return projectId;
    }

    public void setProjectId(String projectId) {
        this.projectId = projectId == null ? null : projectId.trim();
    }

    public Long getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Long createTime) {
        this.createTime = createTime;
    }

    @Override
    public boolean equals(Object that) {
        if (this == that) {
            return true;
        }
        if (that == null) {
            return false;
        }
        if (getClass() != that.getClass()) {
            return false;
        }
        StatisticsTestPlan other = (StatisticsTestPlan) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getOrganizationName() == null ? other.getOrganizationName() == null : this.getOrganizationName().equals(other.getOrganizationName()))
            && (this.getProjectName() == null ? other.getProjectName() == null : this.getProjectName().equals(other.getProjectName()))
            && (this.getTestPlanNum() == null ? other.getTestPlanNum() == null : this.getTestPlanNum().equals(other.getTestPlanNum()))
            && (this.getApiDefinitionNum() == null ? other.getApiDefinitionNum() == null : this.getApiDefinitionNum().equals(other.getApiDefinitionNum()))
            && (this.getScenarioNum() == null ? other.getScenarioNum() == null : this.getScenarioNum().equals(other.getScenarioNum()))
            && (this.getApiCaseNum() == null ? other.getApiCaseNum() == null : this.getApiCaseNum().equals(other.getApiCaseNum()))
            && (this.getTestCaseNum() == null ? other.getTestCaseNum() == null : this.getTestCaseNum().equals(other.getTestCaseNum()))
            && (this.getLoadTestNum() == null ? other.getLoadTestNum() == null : this.getLoadTestNum().equals(other.getLoadTestNum()))
            && (this.getOrganizationId() == null ? other.getOrganizationId() == null : this.getOrganizationId().equals(other.getOrganizationId()))
            && (this.getProjectId() == null ? other.getProjectId() == null : this.getProjectId().equals(other.getProjectId()))
            && (this.getCreateTime() == null ? other.getCreateTime() == null : this.getCreateTime().equals(other.getCreateTime()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getOrganizationName() == null) ? 0 : getOrganizationName().hashCode());
        result = prime * result + ((getProjectName() == null) ? 0 : getProjectName().hashCode());
        result = prime * result + ((getTestPlanNum() == null) ? 0 : getTestPlanNum().hashCode());
        result = prime * result + ((getApiDefinitionNum() == null) ? 0 : getApiDefinitionNum().hashCode());
        result = prime * result + ((getScenarioNum() == null) ? 0 : getScenarioNum().hashCode());
        result = prime * result + ((getApiCaseNum() == null) ? 0 : getApiCaseNum().hashCode());
        result = prime * result + ((getTestCaseNum() == null) ? 0 : getTestCaseNum().hashCode());
        result = prime * result + ((getLoadTestNum() == null) ? 0 : getLoadTestNum().hashCode());
        result = prime * result + ((getOrganizationId() == null) ? 0 : getOrganizationId().hashCode());
        result = prime * result + ((getProjectId() == null) ? 0 : getProjectId().hashCode());
        result = prime * result + ((getCreateTime() == null) ? 0 : getCreateTime().hashCode());
        return result;
    }
}