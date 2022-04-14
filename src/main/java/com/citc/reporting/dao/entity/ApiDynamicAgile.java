package com.citc.reporting.dao.entity;

import java.io.Serializable;

public class ApiDynamicAgile implements Serializable {
    private String id;

    private String testPlanId;

    private Integer execScenarioTestNum;

    private Integer execApiNum;

    private Integer testApiNum;

    private Double apiTestRate;

    private String workSpaceId;

    private String projectId;

    private Long createTime;

    private Long updateTime;

    private Integer execCaseNum;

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

    public Integer getExecScenarioTestNum() {
        return execScenarioTestNum;
    }

    public void setExecScenarioTestNum(Integer execScenarioTestNum) {
        this.execScenarioTestNum = execScenarioTestNum;
    }

    public Integer getExecApiNum() {
        return execApiNum;
    }

    public void setExecApiNum(Integer execApiNum) {
        this.execApiNum = execApiNum;
    }

    public Integer getTestApiNum() {
        return testApiNum;
    }

    public void setTestApiNum(Integer testApiNum) {
        this.testApiNum = testApiNum;
    }

    public Double getApiTestRate() {
        return apiTestRate;
    }

    public void setApiTestRate(Double apiTestRate) {
        this.apiTestRate = apiTestRate;
    }

    public String getWorkSpaceId() {
        return workSpaceId;
    }

    public void setWorkSpaceId(String workSpaceId) {
        this.workSpaceId = workSpaceId == null ? null : workSpaceId.trim();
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

    public Long getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Long updateTime) {
        this.updateTime = updateTime;
    }

    public Integer getExecCaseNum() {
        return execCaseNum;
    }

    public void setExecCaseNum(Integer execCaseNum) {
        this.execCaseNum = execCaseNum;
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
        ApiDynamicAgile other = (ApiDynamicAgile) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getTestPlanId() == null ? other.getTestPlanId() == null : this.getTestPlanId().equals(other.getTestPlanId()))
            && (this.getExecScenarioTestNum() == null ? other.getExecScenarioTestNum() == null : this.getExecScenarioTestNum().equals(other.getExecScenarioTestNum()))
            && (this.getExecApiNum() == null ? other.getExecApiNum() == null : this.getExecApiNum().equals(other.getExecApiNum()))
            && (this.getTestApiNum() == null ? other.getTestApiNum() == null : this.getTestApiNum().equals(other.getTestApiNum()))
            && (this.getApiTestRate() == null ? other.getApiTestRate() == null : this.getApiTestRate().equals(other.getApiTestRate()))
            && (this.getWorkSpaceId() == null ? other.getWorkSpaceId() == null : this.getWorkSpaceId().equals(other.getWorkSpaceId()))
            && (this.getProjectId() == null ? other.getProjectId() == null : this.getProjectId().equals(other.getProjectId()))
            && (this.getCreateTime() == null ? other.getCreateTime() == null : this.getCreateTime().equals(other.getCreateTime()))
            && (this.getUpdateTime() == null ? other.getUpdateTime() == null : this.getUpdateTime().equals(other.getUpdateTime()))
            && (this.getExecCaseNum() == null ? other.getExecCaseNum() == null : this.getExecCaseNum().equals(other.getExecCaseNum()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getTestPlanId() == null) ? 0 : getTestPlanId().hashCode());
        result = prime * result + ((getExecScenarioTestNum() == null) ? 0 : getExecScenarioTestNum().hashCode());
        result = prime * result + ((getExecApiNum() == null) ? 0 : getExecApiNum().hashCode());
        result = prime * result + ((getTestApiNum() == null) ? 0 : getTestApiNum().hashCode());
        result = prime * result + ((getApiTestRate() == null) ? 0 : getApiTestRate().hashCode());
        result = prime * result + ((getWorkSpaceId() == null) ? 0 : getWorkSpaceId().hashCode());
        result = prime * result + ((getProjectId() == null) ? 0 : getProjectId().hashCode());
        result = prime * result + ((getCreateTime() == null) ? 0 : getCreateTime().hashCode());
        result = prime * result + ((getUpdateTime() == null) ? 0 : getUpdateTime().hashCode());
        result = prime * result + ((getExecCaseNum() == null) ? 0 : getExecCaseNum().hashCode());
        return result;
    }
}