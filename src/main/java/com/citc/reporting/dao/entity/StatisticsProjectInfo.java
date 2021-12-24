package com.citc.reporting.dao.entity;

import java.io.Serializable;

public class StatisticsProjectInfo implements Serializable {
    private String id;

    private String organizationName;

    private String projectName;

    private String organizationId;

    private String projectId;

    private Integer testCaseNum;

    private Integer apiCaseNum;

    private Integer scenarioNum;

    private Integer testPlanNum;

    private Integer loadTestNum;

    private Integer apiDefinitionNum;

    private String tfsProjectId;

    private String tfsCollectionName;

    private String tfsProjectName;

    private String coverageRage;

    private String coverageCount;

    private String uncoverageCount;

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

    public Integer getTestCaseNum() {
        return testCaseNum;
    }

    public void setTestCaseNum(Integer testCaseNum) {
        this.testCaseNum = testCaseNum;
    }

    public Integer getApiCaseNum() {
        return apiCaseNum;
    }

    public void setApiCaseNum(Integer apiCaseNum) {
        this.apiCaseNum = apiCaseNum;
    }

    public Integer getScenarioNum() {
        return scenarioNum;
    }

    public void setScenarioNum(Integer scenarioNum) {
        this.scenarioNum = scenarioNum;
    }

    public Integer getTestPlanNum() {
        return testPlanNum;
    }

    public void setTestPlanNum(Integer testPlanNum) {
        this.testPlanNum = testPlanNum;
    }

    public Integer getLoadTestNum() {
        return loadTestNum;
    }

    public void setLoadTestNum(Integer loadTestNum) {
        this.loadTestNum = loadTestNum;
    }

    public Integer getApiDefinitionNum() {
        return apiDefinitionNum;
    }

    public void setApiDefinitionNum(Integer apiDefinitionNum) {
        this.apiDefinitionNum = apiDefinitionNum;
    }

    public String getTfsProjectId() {
        return tfsProjectId;
    }

    public void setTfsProjectId(String tfsProjectId) {
        this.tfsProjectId = tfsProjectId == null ? null : tfsProjectId.trim();
    }

    public String getTfsCollectionName() {
        return tfsCollectionName;
    }

    public void setTfsCollectionName(String tfsCollectionName) {
        this.tfsCollectionName = tfsCollectionName == null ? null : tfsCollectionName.trim();
    }

    public String getTfsProjectName() {
        return tfsProjectName;
    }

    public void setTfsProjectName(String tfsProjectName) {
        this.tfsProjectName = tfsProjectName == null ? null : tfsProjectName.trim();
    }

    public String getCoverageRage() {
        return coverageRage;
    }

    public void setCoverageRage(String coverageRage) {
        this.coverageRage = coverageRage == null ? null : coverageRage.trim();
    }

    public String getCoverageCount() {
        return coverageCount;
    }

    public void setCoverageCount(String coverageCount) {
        this.coverageCount = coverageCount == null ? null : coverageCount.trim();
    }

    public String getUncoverageCount() {
        return uncoverageCount;
    }

    public void setUncoverageCount(String uncoverageCount) {
        this.uncoverageCount = uncoverageCount == null ? null : uncoverageCount.trim();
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
        StatisticsProjectInfo other = (StatisticsProjectInfo) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getOrganizationName() == null ? other.getOrganizationName() == null : this.getOrganizationName().equals(other.getOrganizationName()))
            && (this.getProjectName() == null ? other.getProjectName() == null : this.getProjectName().equals(other.getProjectName()))
            && (this.getOrganizationId() == null ? other.getOrganizationId() == null : this.getOrganizationId().equals(other.getOrganizationId()))
            && (this.getProjectId() == null ? other.getProjectId() == null : this.getProjectId().equals(other.getProjectId()))
            && (this.getTestCaseNum() == null ? other.getTestCaseNum() == null : this.getTestCaseNum().equals(other.getTestCaseNum()))
            && (this.getApiCaseNum() == null ? other.getApiCaseNum() == null : this.getApiCaseNum().equals(other.getApiCaseNum()))
            && (this.getScenarioNum() == null ? other.getScenarioNum() == null : this.getScenarioNum().equals(other.getScenarioNum()))
            && (this.getTestPlanNum() == null ? other.getTestPlanNum() == null : this.getTestPlanNum().equals(other.getTestPlanNum()))
            && (this.getLoadTestNum() == null ? other.getLoadTestNum() == null : this.getLoadTestNum().equals(other.getLoadTestNum()))
            && (this.getApiDefinitionNum() == null ? other.getApiDefinitionNum() == null : this.getApiDefinitionNum().equals(other.getApiDefinitionNum()))
            && (this.getTfsProjectId() == null ? other.getTfsProjectId() == null : this.getTfsProjectId().equals(other.getTfsProjectId()))
            && (this.getTfsCollectionName() == null ? other.getTfsCollectionName() == null : this.getTfsCollectionName().equals(other.getTfsCollectionName()))
            && (this.getTfsProjectName() == null ? other.getTfsProjectName() == null : this.getTfsProjectName().equals(other.getTfsProjectName()))
            && (this.getCoverageRage() == null ? other.getCoverageRage() == null : this.getCoverageRage().equals(other.getCoverageRage()))
            && (this.getCoverageCount() == null ? other.getCoverageCount() == null : this.getCoverageCount().equals(other.getCoverageCount()))
            && (this.getUncoverageCount() == null ? other.getUncoverageCount() == null : this.getUncoverageCount().equals(other.getUncoverageCount()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getOrganizationName() == null) ? 0 : getOrganizationName().hashCode());
        result = prime * result + ((getProjectName() == null) ? 0 : getProjectName().hashCode());
        result = prime * result + ((getOrganizationId() == null) ? 0 : getOrganizationId().hashCode());
        result = prime * result + ((getProjectId() == null) ? 0 : getProjectId().hashCode());
        result = prime * result + ((getTestCaseNum() == null) ? 0 : getTestCaseNum().hashCode());
        result = prime * result + ((getApiCaseNum() == null) ? 0 : getApiCaseNum().hashCode());
        result = prime * result + ((getScenarioNum() == null) ? 0 : getScenarioNum().hashCode());
        result = prime * result + ((getTestPlanNum() == null) ? 0 : getTestPlanNum().hashCode());
        result = prime * result + ((getLoadTestNum() == null) ? 0 : getLoadTestNum().hashCode());
        result = prime * result + ((getApiDefinitionNum() == null) ? 0 : getApiDefinitionNum().hashCode());
        result = prime * result + ((getTfsProjectId() == null) ? 0 : getTfsProjectId().hashCode());
        result = prime * result + ((getTfsCollectionName() == null) ? 0 : getTfsCollectionName().hashCode());
        result = prime * result + ((getTfsProjectName() == null) ? 0 : getTfsProjectName().hashCode());
        result = prime * result + ((getCoverageRage() == null) ? 0 : getCoverageRage().hashCode());
        result = prime * result + ((getCoverageCount() == null) ? 0 : getCoverageCount().hashCode());
        result = prime * result + ((getUncoverageCount() == null) ? 0 : getUncoverageCount().hashCode());
        return result;
    }
}