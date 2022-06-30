package com.citc.reporting.dao.entity;

import java.io.Serializable;

public class NetpdWcollectionStatisticsTestPlanApiCaseExecute implements Serializable {

    private String id;

    private String organizationId;

    private String organizationName;

    private String workspaceId;

    private String workspaceName;

    private String projectId;

    private String projectName;

    private String testPlanId;

    private String apiCaseId;

    private Long execTime;

    private static final long serialVersionUID = 1L;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id == null ? null : id.trim();
    }

    public String getOrganizationId() {
        return organizationId;
    }

    public void setOrganizationId(String organizationId) {
        this.organizationId = organizationId == null ? null : organizationId.trim();
    }

    public String getOrganizationName() {
        return organizationName;
    }

    public void setOrganizationName(String organizationName) {
        this.organizationName = organizationName == null ? null : organizationName.trim();
    }

    public String getWorkspaceId() {
        return workspaceId;
    }

    public void setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId == null ? null : workspaceId.trim();
    }

    public String getWorkspaceName() {
        return workspaceName;
    }

    public void setWorkspaceName(String workspaceName) {
        this.workspaceName = workspaceName == null ? null : workspaceName.trim();
    }

    public String getProjectId() {
        return projectId;
    }

    public void setProjectId(String projectId) {
        this.projectId = projectId == null ? null : projectId.trim();
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName == null ? null : projectName.trim();
    }

    public String getTestPlanId() {
        return testPlanId;
    }

    public void setTestPlanId(String testPlanId) {
        this.testPlanId = testPlanId == null ? null : testPlanId.trim();
    }

    public String getApiCaseId() {
        return apiCaseId;
    }

    public void setApiCaseId(String apiCaseId) {
        this.apiCaseId = apiCaseId == null ? null : apiCaseId.trim();
    }

    public Long getExecTime() {
        return execTime;
    }

    public void setExecTime(Long execTime) {
        this.execTime = execTime;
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
        NetpdWcollectionStatisticsTestPlanApiCaseExecute other = (NetpdWcollectionStatisticsTestPlanApiCaseExecute) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getOrganizationId() == null ? other.getOrganizationId() == null : this.getOrganizationId().equals(other.getOrganizationId()))
            && (this.getOrganizationName() == null ? other.getOrganizationName() == null : this.getOrganizationName().equals(other.getOrganizationName()))
            && (this.getWorkspaceId() == null ? other.getWorkspaceId() == null : this.getWorkspaceId().equals(other.getWorkspaceId()))
            && (this.getWorkspaceName() == null ? other.getWorkspaceName() == null : this.getWorkspaceName().equals(other.getWorkspaceName()))
            && (this.getProjectId() == null ? other.getProjectId() == null : this.getProjectId().equals(other.getProjectId()))
            && (this.getProjectName() == null ? other.getProjectName() == null : this.getProjectName().equals(other.getProjectName()))
            && (this.getTestPlanId() == null ? other.getTestPlanId() == null : this.getTestPlanId().equals(other.getTestPlanId()))
            && (this.getApiCaseId() == null ? other.getApiCaseId() == null : this.getApiCaseId().equals(other.getApiCaseId()))
            && (this.getExecTime() == null ? other.getExecTime() == null : this.getExecTime().equals(other.getExecTime()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getOrganizationId() == null) ? 0 : getOrganizationId().hashCode());
        result = prime * result + ((getOrganizationName() == null) ? 0 : getOrganizationName().hashCode());
        result = prime * result + ((getWorkspaceId() == null) ? 0 : getWorkspaceId().hashCode());
        result = prime * result + ((getWorkspaceName() == null) ? 0 : getWorkspaceName().hashCode());
        result = prime * result + ((getProjectId() == null) ? 0 : getProjectId().hashCode());
        result = prime * result + ((getProjectName() == null) ? 0 : getProjectName().hashCode());
        result = prime * result + ((getTestPlanId() == null) ? 0 : getTestPlanId().hashCode());
        result = prime * result + ((getApiCaseId() == null) ? 0 : getApiCaseId().hashCode());
        result = prime * result + ((getExecTime() == null) ? 0 : getExecTime().hashCode());
        return result;
    }
}