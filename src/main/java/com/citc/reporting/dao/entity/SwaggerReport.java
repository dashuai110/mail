package com.citc.reporting.dao.entity;

import java.io.Serializable;

public class SwaggerReport implements Serializable {
    private Long id;

    private String countApi;

    private String type;

    private String projectId;

    private String projectName;

    private Integer tfsWorkspaceId;

    private String workspaceName;

    private String orizationName;

    private Integer tfsOrizationId;

    private Long createTime;

    private Long updateTime;

    private String triggered;

    private String importSwaggerId;

    private static final long serialVersionUID = 1L;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCountApi() {
        return countApi;
    }

    public void setCountApi(String countApi) {
        this.countApi = countApi == null ? null : countApi.trim();
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type == null ? null : type.trim();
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

    public Integer getTfsWorkspaceId() {
        return tfsWorkspaceId;
    }

    public void setTfsWorkspaceId(Integer tfsWorkspaceId) {
        this.tfsWorkspaceId = tfsWorkspaceId;
    }

    public String getWorkspaceName() {
        return workspaceName;
    }

    public void setWorkspaceName(String workspaceName) {
        this.workspaceName = workspaceName == null ? null : workspaceName.trim();
    }

    public String getOrizationName() {
        return orizationName;
    }

    public void setOrizationName(String orizationName) {
        this.orizationName = orizationName == null ? null : orizationName.trim();
    }

    public Integer getTfsOrizationId() {
        return tfsOrizationId;
    }

    public void setTfsOrizationId(Integer tfsOrizationId) {
        this.tfsOrizationId = tfsOrizationId;
    }

    public Long getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Long createTime) {
        this.createTime = createTime;
    }

    public Long getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Long updateTime) {
        this.updateTime = updateTime;
    }

    public String getTriggered() {
        return triggered;
    }

    public void setTriggered(String triggered) {
        this.triggered = triggered == null ? null : triggered.trim();
    }

    public String getImportSwaggerId() {
        return importSwaggerId;
    }

    public void setImportSwaggerId(String importSwaggerId) {
        this.importSwaggerId = importSwaggerId == null ? null : importSwaggerId.trim();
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
        SwaggerReport other = (SwaggerReport) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getCountApi() == null ? other.getCountApi() == null : this.getCountApi().equals(other.getCountApi()))
            && (this.getType() == null ? other.getType() == null : this.getType().equals(other.getType()))
            && (this.getProjectId() == null ? other.getProjectId() == null : this.getProjectId().equals(other.getProjectId()))
            && (this.getProjectName() == null ? other.getProjectName() == null : this.getProjectName().equals(other.getProjectName()))
            && (this.getTfsWorkspaceId() == null ? other.getTfsWorkspaceId() == null : this.getTfsWorkspaceId().equals(other.getTfsWorkspaceId()))
            && (this.getWorkspaceName() == null ? other.getWorkspaceName() == null : this.getWorkspaceName().equals(other.getWorkspaceName()))
            && (this.getOrizationName() == null ? other.getOrizationName() == null : this.getOrizationName().equals(other.getOrizationName()))
            && (this.getTfsOrizationId() == null ? other.getTfsOrizationId() == null : this.getTfsOrizationId().equals(other.getTfsOrizationId()))
            && (this.getCreateTime() == null ? other.getCreateTime() == null : this.getCreateTime().equals(other.getCreateTime()))
            && (this.getUpdateTime() == null ? other.getUpdateTime() == null : this.getUpdateTime().equals(other.getUpdateTime()))
            && (this.getTriggered() == null ? other.getTriggered() == null : this.getTriggered().equals(other.getTriggered()))
            && (this.getImportSwaggerId() == null ? other.getImportSwaggerId() == null : this.getImportSwaggerId().equals(other.getImportSwaggerId()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getCountApi() == null) ? 0 : getCountApi().hashCode());
        result = prime * result + ((getType() == null) ? 0 : getType().hashCode());
        result = prime * result + ((getProjectId() == null) ? 0 : getProjectId().hashCode());
        result = prime * result + ((getProjectName() == null) ? 0 : getProjectName().hashCode());
        result = prime * result + ((getTfsWorkspaceId() == null) ? 0 : getTfsWorkspaceId().hashCode());
        result = prime * result + ((getWorkspaceName() == null) ? 0 : getWorkspaceName().hashCode());
        result = prime * result + ((getOrizationName() == null) ? 0 : getOrizationName().hashCode());
        result = prime * result + ((getTfsOrizationId() == null) ? 0 : getTfsOrizationId().hashCode());
        result = prime * result + ((getCreateTime() == null) ? 0 : getCreateTime().hashCode());
        result = prime * result + ((getUpdateTime() == null) ? 0 : getUpdateTime().hashCode());
        result = prime * result + ((getTriggered() == null) ? 0 : getTriggered().hashCode());
        result = prime * result + ((getImportSwaggerId() == null) ? 0 : getImportSwaggerId().hashCode());
        return result;
    }
}