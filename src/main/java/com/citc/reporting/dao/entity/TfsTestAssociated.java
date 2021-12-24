package com.citc.reporting.dao.entity;

import java.io.Serializable;

public class TfsTestAssociated implements Serializable {
    private String id;

    private String organizationName;

    private String projectName;

    private String organizationId;

    private String projectId;

    private String worspaceId;

    private String tfsProjectId;

    private String tfsOrizationId;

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

    public String getWorspaceId() {
        return worspaceId;
    }

    public void setWorspaceId(String worspaceId) {
        this.worspaceId = worspaceId == null ? null : worspaceId.trim();
    }

    public String getTfsProjectId() {
        return tfsProjectId;
    }

    public void setTfsProjectId(String tfsProjectId) {
        this.tfsProjectId = tfsProjectId == null ? null : tfsProjectId.trim();
    }

    public String getTfsOrizationId() {
        return tfsOrizationId;
    }

    public void setTfsOrizationId(String tfsOrizationId) {
        this.tfsOrizationId = tfsOrizationId == null ? null : tfsOrizationId.trim();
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
        TfsTestAssociated other = (TfsTestAssociated) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getOrganizationName() == null ? other.getOrganizationName() == null : this.getOrganizationName().equals(other.getOrganizationName()))
            && (this.getProjectName() == null ? other.getProjectName() == null : this.getProjectName().equals(other.getProjectName()))
            && (this.getOrganizationId() == null ? other.getOrganizationId() == null : this.getOrganizationId().equals(other.getOrganizationId()))
            && (this.getProjectId() == null ? other.getProjectId() == null : this.getProjectId().equals(other.getProjectId()))
            && (this.getWorspaceId() == null ? other.getWorspaceId() == null : this.getWorspaceId().equals(other.getWorspaceId()))
            && (this.getTfsProjectId() == null ? other.getTfsProjectId() == null : this.getTfsProjectId().equals(other.getTfsProjectId()))
            && (this.getTfsOrizationId() == null ? other.getTfsOrizationId() == null : this.getTfsOrizationId().equals(other.getTfsOrizationId()));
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
        result = prime * result + ((getWorspaceId() == null) ? 0 : getWorspaceId().hashCode());
        result = prime * result + ((getTfsProjectId() == null) ? 0 : getTfsProjectId().hashCode());
        result = prime * result + ((getTfsOrizationId() == null) ? 0 : getTfsOrizationId().hashCode());
        return result;
    }
}