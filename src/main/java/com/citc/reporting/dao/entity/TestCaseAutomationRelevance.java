package com.citc.reporting.dao.entity;

import java.io.Serializable;

public class TestCaseAutomationRelevance implements Serializable {
    private String id;

    private String planAutomationId;

    private String apiDefinitionId;

    private String apiTestplanId;

    private static final long serialVersionUID = 1L;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id == null ? null : id.trim();
    }

    public String getPlanAutomationId() {
        return planAutomationId;
    }

    public void setPlanAutomationId(String planAutomationId) {
        this.planAutomationId = planAutomationId == null ? null : planAutomationId.trim();
    }

    public String getApiDefinitionId() {
        return apiDefinitionId;
    }

    public void setApiDefinitionId(String apiDefinitionId) {
        this.apiDefinitionId = apiDefinitionId == null ? null : apiDefinitionId.trim();
    }

    public String getApiTestplanId() {
        return apiTestplanId;
    }

    public void setApiTestplanId(String apiTestplanId) {
        this.apiTestplanId = apiTestplanId == null ? null : apiTestplanId.trim();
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
        TestCaseAutomationRelevance other = (TestCaseAutomationRelevance) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getPlanAutomationId() == null ? other.getPlanAutomationId() == null : this.getPlanAutomationId().equals(other.getPlanAutomationId()))
            && (this.getApiDefinitionId() == null ? other.getApiDefinitionId() == null : this.getApiDefinitionId().equals(other.getApiDefinitionId()))
            && (this.getApiTestplanId() == null ? other.getApiTestplanId() == null : this.getApiTestplanId().equals(other.getApiTestplanId()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getPlanAutomationId() == null) ? 0 : getPlanAutomationId().hashCode());
        result = prime * result + ((getApiDefinitionId() == null) ? 0 : getApiDefinitionId().hashCode());
        result = prime * result + ((getApiTestplanId() == null) ? 0 : getApiTestplanId().hashCode());
        return result;
    }
}