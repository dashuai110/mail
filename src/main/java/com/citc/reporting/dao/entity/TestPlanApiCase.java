package com.citc.reporting.dao.entity;

import java.io.Serializable;

public class TestPlanApiCase implements Serializable {
    private String id;

    private String testPlanId;

    private String apiCaseId;

    private String status;

    private String environmentId;

    private Long createTime;

    private Long updateTime;

    private static final long serialVersionUID = 1L;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id == null ? null : id.trim();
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status == null ? null : status.trim();
    }

    public String getEnvironmentId() {
        return environmentId;
    }

    public void setEnvironmentId(String environmentId) {
        this.environmentId = environmentId == null ? null : environmentId.trim();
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
        TestPlanApiCase other = (TestPlanApiCase) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getTestPlanId() == null ? other.getTestPlanId() == null : this.getTestPlanId().equals(other.getTestPlanId()))
            && (this.getApiCaseId() == null ? other.getApiCaseId() == null : this.getApiCaseId().equals(other.getApiCaseId()))
            && (this.getStatus() == null ? other.getStatus() == null : this.getStatus().equals(other.getStatus()))
            && (this.getEnvironmentId() == null ? other.getEnvironmentId() == null : this.getEnvironmentId().equals(other.getEnvironmentId()))
            && (this.getCreateTime() == null ? other.getCreateTime() == null : this.getCreateTime().equals(other.getCreateTime()))
            && (this.getUpdateTime() == null ? other.getUpdateTime() == null : this.getUpdateTime().equals(other.getUpdateTime()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getTestPlanId() == null) ? 0 : getTestPlanId().hashCode());
        result = prime * result + ((getApiCaseId() == null) ? 0 : getApiCaseId().hashCode());
        result = prime * result + ((getStatus() == null) ? 0 : getStatus().hashCode());
        result = prime * result + ((getEnvironmentId() == null) ? 0 : getEnvironmentId().hashCode());
        result = prime * result + ((getCreateTime() == null) ? 0 : getCreateTime().hashCode());
        result = prime * result + ((getUpdateTime() == null) ? 0 : getUpdateTime().hashCode());
        return result;
    }
}