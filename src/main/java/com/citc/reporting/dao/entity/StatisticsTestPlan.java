package com.citc.reporting.dao.entity;

import java.io.Serializable;
import java.util.Date;

public class StatisticsTestPlan implements Serializable {
    private String id;

    private String organizationName;

    private String projectName;

    private String testPlanName;

    private String testPlanReportName;

    private String triggerMode;

    private Date startTime;

    private Date endTime;

    private Integer testPlanNum;

    private Integer apiDefinitionNum;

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

    public String getTestPlanName() {
        return testPlanName;
    }

    public void setTestPlanName(String testPlanName) {
        this.testPlanName = testPlanName == null ? null : testPlanName.trim();
    }

    public String getTestPlanReportName() {
        return testPlanReportName;
    }

    public void setTestPlanReportName(String testPlanReportName) {
        this.testPlanReportName = testPlanReportName == null ? null : testPlanReportName.trim();
    }

    public String getTriggerMode() {
        return triggerMode;
    }

    public void setTriggerMode(String triggerMode) {
        this.triggerMode = triggerMode == null ? null : triggerMode.trim();
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Date getEndTime() {
        return endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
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

    public Integer getSuccessScenarioNum() {
        return successScenarioNum;
    }

    public void setSuccessScenarioNum(Integer successScenarioNum) {
        this.successScenarioNum = successScenarioNum;
    }

    public Integer getSuccessApiCaseNum() {
        return successApiCaseNum;
    }

    public void setSuccessApiCaseNum(Integer successApiCaseNum) {
        this.successApiCaseNum = successApiCaseNum;
    }

    public Integer getSuccessTestCaseNum() {
        return successTestCaseNum;
    }

    public void setSuccessTestCaseNum(Integer successTestCaseNum) {
        this.successTestCaseNum = successTestCaseNum;
    }

    public Integer getSuccessLoadTestNum() {
        return successLoadTestNum;
    }

    public void setSuccessLoadTestNum(Integer successLoadTestNum) {
        this.successLoadTestNum = successLoadTestNum;
    }

    public Integer getFailureScenarioNum() {
        return failureScenarioNum;
    }

    public void setFailureScenarioNum(Integer failureScenarioNum) {
        this.failureScenarioNum = failureScenarioNum;
    }

    public Integer getFailureApiCaseNum() {
        return failureApiCaseNum;
    }

    public void setFailureApiCaseNum(Integer failureApiCaseNum) {
        this.failureApiCaseNum = failureApiCaseNum;
    }

    public Integer getFailureTestCaseNum() {
        return failureTestCaseNum;
    }

    public void setFailureTestCaseNum(Integer failureTestCaseNum) {
        this.failureTestCaseNum = failureTestCaseNum;
    }

    public Integer getFailureLoadTestNum() {
        return failureLoadTestNum;
    }

    public void setFailureLoadTestNum(Integer failureLoadTestNum) {
        this.failureLoadTestNum = failureLoadTestNum;
    }

    public Float getSuccessScenarioRate() {
        return successScenarioRate;
    }

    public void setSuccessScenarioRate(Float successScenarioRate) {
        this.successScenarioRate = successScenarioRate;
    }

    public Float getSuccessApiCaseRate() {
        return successApiCaseRate;
    }

    public void setSuccessApiCaseRate(Float successApiCaseRate) {
        this.successApiCaseRate = successApiCaseRate;
    }

    public Float getSuccessTestCaseRate() {
        return successTestCaseRate;
    }

    public void setSuccessTestCaseRate(Float successTestCaseRate) {
        this.successTestCaseRate = successTestCaseRate;
    }

    public Float getSuccessLoadTestRate() {
        return successLoadTestRate;
    }

    public void setSuccessLoadTestRate(Float successLoadTestRate) {
        this.successLoadTestRate = successLoadTestRate;
    }

    public Integer getSkipTestCaseNum() {
        return skipTestCaseNum;
    }

    public void setSkipTestCaseNum(Integer skipTestCaseNum) {
        this.skipTestCaseNum = skipTestCaseNum;
    }

    public Integer getIssuesNum() {
        return issuesNum;
    }

    public void setIssuesNum(Integer issuesNum) {
        this.issuesNum = issuesNum;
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
            && (this.getTestPlanName() == null ? other.getTestPlanName() == null : this.getTestPlanName().equals(other.getTestPlanName()))
            && (this.getTestPlanReportName() == null ? other.getTestPlanReportName() == null : this.getTestPlanReportName().equals(other.getTestPlanReportName()))
            && (this.getTriggerMode() == null ? other.getTriggerMode() == null : this.getTriggerMode().equals(other.getTriggerMode()))
            && (this.getStartTime() == null ? other.getStartTime() == null : this.getStartTime().equals(other.getStartTime()))
            && (this.getEndTime() == null ? other.getEndTime() == null : this.getEndTime().equals(other.getEndTime()))
            && (this.getTestPlanNum() == null ? other.getTestPlanNum() == null : this.getTestPlanNum().equals(other.getTestPlanNum()))
            && (this.getApiDefinitionNum() == null ? other.getApiDefinitionNum() == null : this.getApiDefinitionNum().equals(other.getApiDefinitionNum()))
            && (this.getScenarioNum() == null ? other.getScenarioNum() == null : this.getScenarioNum().equals(other.getScenarioNum()))
            && (this.getApiCaseNum() == null ? other.getApiCaseNum() == null : this.getApiCaseNum().equals(other.getApiCaseNum()))
            && (this.getTestCaseNum() == null ? other.getTestCaseNum() == null : this.getTestCaseNum().equals(other.getTestCaseNum()))
            && (this.getLoadTestNum() == null ? other.getLoadTestNum() == null : this.getLoadTestNum().equals(other.getLoadTestNum()))
            && (this.getSuccessScenarioNum() == null ? other.getSuccessScenarioNum() == null : this.getSuccessScenarioNum().equals(other.getSuccessScenarioNum()))
            && (this.getSuccessApiCaseNum() == null ? other.getSuccessApiCaseNum() == null : this.getSuccessApiCaseNum().equals(other.getSuccessApiCaseNum()))
            && (this.getSuccessTestCaseNum() == null ? other.getSuccessTestCaseNum() == null : this.getSuccessTestCaseNum().equals(other.getSuccessTestCaseNum()))
            && (this.getSuccessLoadTestNum() == null ? other.getSuccessLoadTestNum() == null : this.getSuccessLoadTestNum().equals(other.getSuccessLoadTestNum()))
            && (this.getFailureScenarioNum() == null ? other.getFailureScenarioNum() == null : this.getFailureScenarioNum().equals(other.getFailureScenarioNum()))
            && (this.getFailureApiCaseNum() == null ? other.getFailureApiCaseNum() == null : this.getFailureApiCaseNum().equals(other.getFailureApiCaseNum()))
            && (this.getFailureTestCaseNum() == null ? other.getFailureTestCaseNum() == null : this.getFailureTestCaseNum().equals(other.getFailureTestCaseNum()))
            && (this.getFailureLoadTestNum() == null ? other.getFailureLoadTestNum() == null : this.getFailureLoadTestNum().equals(other.getFailureLoadTestNum()))
            && (this.getSuccessScenarioRate() == null ? other.getSuccessScenarioRate() == null : this.getSuccessScenarioRate().equals(other.getSuccessScenarioRate()))
            && (this.getSuccessApiCaseRate() == null ? other.getSuccessApiCaseRate() == null : this.getSuccessApiCaseRate().equals(other.getSuccessApiCaseRate()))
            && (this.getSuccessTestCaseRate() == null ? other.getSuccessTestCaseRate() == null : this.getSuccessTestCaseRate().equals(other.getSuccessTestCaseRate()))
            && (this.getSuccessLoadTestRate() == null ? other.getSuccessLoadTestRate() == null : this.getSuccessLoadTestRate().equals(other.getSuccessLoadTestRate()))
            && (this.getSkipTestCaseNum() == null ? other.getSkipTestCaseNum() == null : this.getSkipTestCaseNum().equals(other.getSkipTestCaseNum()))
            && (this.getIssuesNum() == null ? other.getIssuesNum() == null : this.getIssuesNum().equals(other.getIssuesNum()))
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
        result = prime * result + ((getTestPlanName() == null) ? 0 : getTestPlanName().hashCode());
        result = prime * result + ((getTestPlanReportName() == null) ? 0 : getTestPlanReportName().hashCode());
        result = prime * result + ((getTriggerMode() == null) ? 0 : getTriggerMode().hashCode());
        result = prime * result + ((getStartTime() == null) ? 0 : getStartTime().hashCode());
        result = prime * result + ((getEndTime() == null) ? 0 : getEndTime().hashCode());
        result = prime * result + ((getTestPlanNum() == null) ? 0 : getTestPlanNum().hashCode());
        result = prime * result + ((getApiDefinitionNum() == null) ? 0 : getApiDefinitionNum().hashCode());
        result = prime * result + ((getScenarioNum() == null) ? 0 : getScenarioNum().hashCode());
        result = prime * result + ((getApiCaseNum() == null) ? 0 : getApiCaseNum().hashCode());
        result = prime * result + ((getTestCaseNum() == null) ? 0 : getTestCaseNum().hashCode());
        result = prime * result + ((getLoadTestNum() == null) ? 0 : getLoadTestNum().hashCode());
        result = prime * result + ((getSuccessScenarioNum() == null) ? 0 : getSuccessScenarioNum().hashCode());
        result = prime * result + ((getSuccessApiCaseNum() == null) ? 0 : getSuccessApiCaseNum().hashCode());
        result = prime * result + ((getSuccessTestCaseNum() == null) ? 0 : getSuccessTestCaseNum().hashCode());
        result = prime * result + ((getSuccessLoadTestNum() == null) ? 0 : getSuccessLoadTestNum().hashCode());
        result = prime * result + ((getFailureScenarioNum() == null) ? 0 : getFailureScenarioNum().hashCode());
        result = prime * result + ((getFailureApiCaseNum() == null) ? 0 : getFailureApiCaseNum().hashCode());
        result = prime * result + ((getFailureTestCaseNum() == null) ? 0 : getFailureTestCaseNum().hashCode());
        result = prime * result + ((getFailureLoadTestNum() == null) ? 0 : getFailureLoadTestNum().hashCode());
        result = prime * result + ((getSuccessScenarioRate() == null) ? 0 : getSuccessScenarioRate().hashCode());
        result = prime * result + ((getSuccessApiCaseRate() == null) ? 0 : getSuccessApiCaseRate().hashCode());
        result = prime * result + ((getSuccessTestCaseRate() == null) ? 0 : getSuccessTestCaseRate().hashCode());
        result = prime * result + ((getSuccessLoadTestRate() == null) ? 0 : getSuccessLoadTestRate().hashCode());
        result = prime * result + ((getSkipTestCaseNum() == null) ? 0 : getSkipTestCaseNum().hashCode());
        result = prime * result + ((getIssuesNum() == null) ? 0 : getIssuesNum().hashCode());
        result = prime * result + ((getOrganizationId() == null) ? 0 : getOrganizationId().hashCode());
        result = prime * result + ((getProjectId() == null) ? 0 : getProjectId().hashCode());
        result = prime * result + ((getCreateTime() == null) ? 0 : getCreateTime().hashCode());
        return result;
    }
}