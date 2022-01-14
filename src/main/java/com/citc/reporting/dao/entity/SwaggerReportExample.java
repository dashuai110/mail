package com.citc.reporting.dao.entity;

import java.util.ArrayList;
import java.util.List;

public class SwaggerReportExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    public SwaggerReportExample() {
        oredCriteria = new ArrayList<Criteria>();
    }

    public void setOrderByClause(String orderByClause) {
        this.orderByClause = orderByClause;
    }

    public String getOrderByClause() {
        return orderByClause;
    }

    public void setDistinct(boolean distinct) {
        this.distinct = distinct;
    }

    public boolean isDistinct() {
        return distinct;
    }

    public List<Criteria> getOredCriteria() {
        return oredCriteria;
    }

    public void or(Criteria criteria) {
        oredCriteria.add(criteria);
    }

    public Criteria or() {
        Criteria criteria = createCriteriaInternal();
        oredCriteria.add(criteria);
        return criteria;
    }

    public Criteria createCriteria() {
        Criteria criteria = createCriteriaInternal();
        if (oredCriteria.size() == 0) {
            oredCriteria.add(criteria);
        }
        return criteria;
    }

    protected Criteria createCriteriaInternal() {
        Criteria criteria = new Criteria();
        return criteria;
    }

    public void clear() {
        oredCriteria.clear();
        orderByClause = null;
        distinct = false;
    }

    protected abstract static class GeneratedCriteria {
        protected List<Criterion> criteria;

        protected GeneratedCriteria() {
            super();
            criteria = new ArrayList<Criterion>();
        }

        public boolean isValid() {
            return criteria.size() > 0;
        }

        public List<Criterion> getAllCriteria() {
            return criteria;
        }

        public List<Criterion> getCriteria() {
            return criteria;
        }

        protected void addCriterion(String condition) {
            if (condition == null) {
                throw new RuntimeException("Value for condition cannot be null");
            }
            criteria.add(new Criterion(condition));
        }

        protected void addCriterion(String condition, Object value, String property) {
            if (value == null) {
                throw new RuntimeException("Value for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value));
        }

        protected void addCriterion(String condition, Object value1, Object value2, String property) {
            if (value1 == null || value2 == null) {
                throw new RuntimeException("Between values for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value1, value2));
        }

        public Criteria andIdIsNull() {
            addCriterion("id is null");
            return (Criteria) this;
        }

        public Criteria andIdIsNotNull() {
            addCriterion("id is not null");
            return (Criteria) this;
        }

        public Criteria andIdEqualTo(Long value) {
            addCriterion("id =", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotEqualTo(Long value) {
            addCriterion("id <>", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdGreaterThan(Long value) {
            addCriterion("id >", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdGreaterThanOrEqualTo(Long value) {
            addCriterion("id >=", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdLessThan(Long value) {
            addCriterion("id <", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdLessThanOrEqualTo(Long value) {
            addCriterion("id <=", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdIn(List<Long> values) {
            addCriterion("id in", values, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotIn(List<Long> values) {
            addCriterion("id not in", values, "id");
            return (Criteria) this;
        }

        public Criteria andIdBetween(Long value1, Long value2) {
            addCriterion("id between", value1, value2, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotBetween(Long value1, Long value2) {
            addCriterion("id not between", value1, value2, "id");
            return (Criteria) this;
        }

        public Criteria andCountApiIsNull() {
            addCriterion("count_api is null");
            return (Criteria) this;
        }

        public Criteria andCountApiIsNotNull() {
            addCriterion("count_api is not null");
            return (Criteria) this;
        }

        public Criteria andCountApiEqualTo(String value) {
            addCriterion("count_api =", value, "countApi");
            return (Criteria) this;
        }

        public Criteria andCountApiNotEqualTo(String value) {
            addCriterion("count_api <>", value, "countApi");
            return (Criteria) this;
        }

        public Criteria andCountApiGreaterThan(String value) {
            addCriterion("count_api >", value, "countApi");
            return (Criteria) this;
        }

        public Criteria andCountApiGreaterThanOrEqualTo(String value) {
            addCriterion("count_api >=", value, "countApi");
            return (Criteria) this;
        }

        public Criteria andCountApiLessThan(String value) {
            addCriterion("count_api <", value, "countApi");
            return (Criteria) this;
        }

        public Criteria andCountApiLessThanOrEqualTo(String value) {
            addCriterion("count_api <=", value, "countApi");
            return (Criteria) this;
        }

        public Criteria andCountApiLike(String value) {
            addCriterion("count_api like", value, "countApi");
            return (Criteria) this;
        }

        public Criteria andCountApiNotLike(String value) {
            addCriterion("count_api not like", value, "countApi");
            return (Criteria) this;
        }

        public Criteria andCountApiIn(List<String> values) {
            addCriterion("count_api in", values, "countApi");
            return (Criteria) this;
        }

        public Criteria andCountApiNotIn(List<String> values) {
            addCriterion("count_api not in", values, "countApi");
            return (Criteria) this;
        }

        public Criteria andCountApiBetween(String value1, String value2) {
            addCriterion("count_api between", value1, value2, "countApi");
            return (Criteria) this;
        }

        public Criteria andCountApiNotBetween(String value1, String value2) {
            addCriterion("count_api not between", value1, value2, "countApi");
            return (Criteria) this;
        }

        public Criteria andTypeIsNull() {
            addCriterion("`type` is null");
            return (Criteria) this;
        }

        public Criteria andTypeIsNotNull() {
            addCriterion("`type` is not null");
            return (Criteria) this;
        }

        public Criteria andTypeEqualTo(String value) {
            addCriterion("`type` =", value, "type");
            return (Criteria) this;
        }

        public Criteria andTypeNotEqualTo(String value) {
            addCriterion("`type` <>", value, "type");
            return (Criteria) this;
        }

        public Criteria andTypeGreaterThan(String value) {
            addCriterion("`type` >", value, "type");
            return (Criteria) this;
        }

        public Criteria andTypeGreaterThanOrEqualTo(String value) {
            addCriterion("`type` >=", value, "type");
            return (Criteria) this;
        }

        public Criteria andTypeLessThan(String value) {
            addCriterion("`type` <", value, "type");
            return (Criteria) this;
        }

        public Criteria andTypeLessThanOrEqualTo(String value) {
            addCriterion("`type` <=", value, "type");
            return (Criteria) this;
        }

        public Criteria andTypeLike(String value) {
            addCriterion("`type` like", value, "type");
            return (Criteria) this;
        }

        public Criteria andTypeNotLike(String value) {
            addCriterion("`type` not like", value, "type");
            return (Criteria) this;
        }

        public Criteria andTypeIn(List<String> values) {
            addCriterion("`type` in", values, "type");
            return (Criteria) this;
        }

        public Criteria andTypeNotIn(List<String> values) {
            addCriterion("`type` not in", values, "type");
            return (Criteria) this;
        }

        public Criteria andTypeBetween(String value1, String value2) {
            addCriterion("`type` between", value1, value2, "type");
            return (Criteria) this;
        }

        public Criteria andTypeNotBetween(String value1, String value2) {
            addCriterion("`type` not between", value1, value2, "type");
            return (Criteria) this;
        }

        public Criteria andProjectIdIsNull() {
            addCriterion("project_id is null");
            return (Criteria) this;
        }

        public Criteria andProjectIdIsNotNull() {
            addCriterion("project_id is not null");
            return (Criteria) this;
        }

        public Criteria andProjectIdEqualTo(String value) {
            addCriterion("project_id =", value, "projectId");
            return (Criteria) this;
        }

        public Criteria andProjectIdNotEqualTo(String value) {
            addCriterion("project_id <>", value, "projectId");
            return (Criteria) this;
        }

        public Criteria andProjectIdGreaterThan(String value) {
            addCriterion("project_id >", value, "projectId");
            return (Criteria) this;
        }

        public Criteria andProjectIdGreaterThanOrEqualTo(String value) {
            addCriterion("project_id >=", value, "projectId");
            return (Criteria) this;
        }

        public Criteria andProjectIdLessThan(String value) {
            addCriterion("project_id <", value, "projectId");
            return (Criteria) this;
        }

        public Criteria andProjectIdLessThanOrEqualTo(String value) {
            addCriterion("project_id <=", value, "projectId");
            return (Criteria) this;
        }

        public Criteria andProjectIdLike(String value) {
            addCriterion("project_id like", value, "projectId");
            return (Criteria) this;
        }

        public Criteria andProjectIdNotLike(String value) {
            addCriterion("project_id not like", value, "projectId");
            return (Criteria) this;
        }

        public Criteria andProjectIdIn(List<String> values) {
            addCriterion("project_id in", values, "projectId");
            return (Criteria) this;
        }

        public Criteria andProjectIdNotIn(List<String> values) {
            addCriterion("project_id not in", values, "projectId");
            return (Criteria) this;
        }

        public Criteria andProjectIdBetween(String value1, String value2) {
            addCriterion("project_id between", value1, value2, "projectId");
            return (Criteria) this;
        }

        public Criteria andProjectIdNotBetween(String value1, String value2) {
            addCriterion("project_id not between", value1, value2, "projectId");
            return (Criteria) this;
        }

        public Criteria andProjectNameIsNull() {
            addCriterion("project_name is null");
            return (Criteria) this;
        }

        public Criteria andProjectNameIsNotNull() {
            addCriterion("project_name is not null");
            return (Criteria) this;
        }

        public Criteria andProjectNameEqualTo(String value) {
            addCriterion("project_name =", value, "projectName");
            return (Criteria) this;
        }

        public Criteria andProjectNameNotEqualTo(String value) {
            addCriterion("project_name <>", value, "projectName");
            return (Criteria) this;
        }

        public Criteria andProjectNameGreaterThan(String value) {
            addCriterion("project_name >", value, "projectName");
            return (Criteria) this;
        }

        public Criteria andProjectNameGreaterThanOrEqualTo(String value) {
            addCriterion("project_name >=", value, "projectName");
            return (Criteria) this;
        }

        public Criteria andProjectNameLessThan(String value) {
            addCriterion("project_name <", value, "projectName");
            return (Criteria) this;
        }

        public Criteria andProjectNameLessThanOrEqualTo(String value) {
            addCriterion("project_name <=", value, "projectName");
            return (Criteria) this;
        }

        public Criteria andProjectNameLike(String value) {
            addCriterion("project_name like", value, "projectName");
            return (Criteria) this;
        }

        public Criteria andProjectNameNotLike(String value) {
            addCriterion("project_name not like", value, "projectName");
            return (Criteria) this;
        }

        public Criteria andProjectNameIn(List<String> values) {
            addCriterion("project_name in", values, "projectName");
            return (Criteria) this;
        }

        public Criteria andProjectNameNotIn(List<String> values) {
            addCriterion("project_name not in", values, "projectName");
            return (Criteria) this;
        }

        public Criteria andProjectNameBetween(String value1, String value2) {
            addCriterion("project_name between", value1, value2, "projectName");
            return (Criteria) this;
        }

        public Criteria andProjectNameNotBetween(String value1, String value2) {
            addCriterion("project_name not between", value1, value2, "projectName");
            return (Criteria) this;
        }

        public Criteria andTfsWorkspaceIdIsNull() {
            addCriterion("tfs_workspace_id is null");
            return (Criteria) this;
        }

        public Criteria andTfsWorkspaceIdIsNotNull() {
            addCriterion("tfs_workspace_id is not null");
            return (Criteria) this;
        }

        public Criteria andTfsWorkspaceIdEqualTo(Integer value) {
            addCriterion("tfs_workspace_id =", value, "tfsWorkspaceId");
            return (Criteria) this;
        }

        public Criteria andTfsWorkspaceIdNotEqualTo(Integer value) {
            addCriterion("tfs_workspace_id <>", value, "tfsWorkspaceId");
            return (Criteria) this;
        }

        public Criteria andTfsWorkspaceIdGreaterThan(Integer value) {
            addCriterion("tfs_workspace_id >", value, "tfsWorkspaceId");
            return (Criteria) this;
        }

        public Criteria andTfsWorkspaceIdGreaterThanOrEqualTo(Integer value) {
            addCriterion("tfs_workspace_id >=", value, "tfsWorkspaceId");
            return (Criteria) this;
        }

        public Criteria andTfsWorkspaceIdLessThan(Integer value) {
            addCriterion("tfs_workspace_id <", value, "tfsWorkspaceId");
            return (Criteria) this;
        }

        public Criteria andTfsWorkspaceIdLessThanOrEqualTo(Integer value) {
            addCriterion("tfs_workspace_id <=", value, "tfsWorkspaceId");
            return (Criteria) this;
        }

        public Criteria andTfsWorkspaceIdIn(List<Integer> values) {
            addCriterion("tfs_workspace_id in", values, "tfsWorkspaceId");
            return (Criteria) this;
        }

        public Criteria andTfsWorkspaceIdNotIn(List<Integer> values) {
            addCriterion("tfs_workspace_id not in", values, "tfsWorkspaceId");
            return (Criteria) this;
        }

        public Criteria andTfsWorkspaceIdBetween(Integer value1, Integer value2) {
            addCriterion("tfs_workspace_id between", value1, value2, "tfsWorkspaceId");
            return (Criteria) this;
        }

        public Criteria andTfsWorkspaceIdNotBetween(Integer value1, Integer value2) {
            addCriterion("tfs_workspace_id not between", value1, value2, "tfsWorkspaceId");
            return (Criteria) this;
        }

        public Criteria andWorkspaceNameIsNull() {
            addCriterion("workspace_name is null");
            return (Criteria) this;
        }

        public Criteria andWorkspaceNameIsNotNull() {
            addCriterion("workspace_name is not null");
            return (Criteria) this;
        }

        public Criteria andWorkspaceNameEqualTo(String value) {
            addCriterion("workspace_name =", value, "workspaceName");
            return (Criteria) this;
        }

        public Criteria andWorkspaceNameNotEqualTo(String value) {
            addCriterion("workspace_name <>", value, "workspaceName");
            return (Criteria) this;
        }

        public Criteria andWorkspaceNameGreaterThan(String value) {
            addCriterion("workspace_name >", value, "workspaceName");
            return (Criteria) this;
        }

        public Criteria andWorkspaceNameGreaterThanOrEqualTo(String value) {
            addCriterion("workspace_name >=", value, "workspaceName");
            return (Criteria) this;
        }

        public Criteria andWorkspaceNameLessThan(String value) {
            addCriterion("workspace_name <", value, "workspaceName");
            return (Criteria) this;
        }

        public Criteria andWorkspaceNameLessThanOrEqualTo(String value) {
            addCriterion("workspace_name <=", value, "workspaceName");
            return (Criteria) this;
        }

        public Criteria andWorkspaceNameLike(String value) {
            addCriterion("workspace_name like", value, "workspaceName");
            return (Criteria) this;
        }

        public Criteria andWorkspaceNameNotLike(String value) {
            addCriterion("workspace_name not like", value, "workspaceName");
            return (Criteria) this;
        }

        public Criteria andWorkspaceNameIn(List<String> values) {
            addCriterion("workspace_name in", values, "workspaceName");
            return (Criteria) this;
        }

        public Criteria andWorkspaceNameNotIn(List<String> values) {
            addCriterion("workspace_name not in", values, "workspaceName");
            return (Criteria) this;
        }

        public Criteria andWorkspaceNameBetween(String value1, String value2) {
            addCriterion("workspace_name between", value1, value2, "workspaceName");
            return (Criteria) this;
        }

        public Criteria andWorkspaceNameNotBetween(String value1, String value2) {
            addCriterion("workspace_name not between", value1, value2, "workspaceName");
            return (Criteria) this;
        }

        public Criteria andOrizationNameIsNull() {
            addCriterion("orization_name is null");
            return (Criteria) this;
        }

        public Criteria andOrizationNameIsNotNull() {
            addCriterion("orization_name is not null");
            return (Criteria) this;
        }

        public Criteria andOrizationNameEqualTo(String value) {
            addCriterion("orization_name =", value, "orizationName");
            return (Criteria) this;
        }

        public Criteria andOrizationNameNotEqualTo(String value) {
            addCriterion("orization_name <>", value, "orizationName");
            return (Criteria) this;
        }

        public Criteria andOrizationNameGreaterThan(String value) {
            addCriterion("orization_name >", value, "orizationName");
            return (Criteria) this;
        }

        public Criteria andOrizationNameGreaterThanOrEqualTo(String value) {
            addCriterion("orization_name >=", value, "orizationName");
            return (Criteria) this;
        }

        public Criteria andOrizationNameLessThan(String value) {
            addCriterion("orization_name <", value, "orizationName");
            return (Criteria) this;
        }

        public Criteria andOrizationNameLessThanOrEqualTo(String value) {
            addCriterion("orization_name <=", value, "orizationName");
            return (Criteria) this;
        }

        public Criteria andOrizationNameLike(String value) {
            addCriterion("orization_name like", value, "orizationName");
            return (Criteria) this;
        }

        public Criteria andOrizationNameNotLike(String value) {
            addCriterion("orization_name not like", value, "orizationName");
            return (Criteria) this;
        }

        public Criteria andOrizationNameIn(List<String> values) {
            addCriterion("orization_name in", values, "orizationName");
            return (Criteria) this;
        }

        public Criteria andOrizationNameNotIn(List<String> values) {
            addCriterion("orization_name not in", values, "orizationName");
            return (Criteria) this;
        }

        public Criteria andOrizationNameBetween(String value1, String value2) {
            addCriterion("orization_name between", value1, value2, "orizationName");
            return (Criteria) this;
        }

        public Criteria andOrizationNameNotBetween(String value1, String value2) {
            addCriterion("orization_name not between", value1, value2, "orizationName");
            return (Criteria) this;
        }

        public Criteria andTfsOrizationIdIsNull() {
            addCriterion("tfs_orization_id is null");
            return (Criteria) this;
        }

        public Criteria andTfsOrizationIdIsNotNull() {
            addCriterion("tfs_orization_id is not null");
            return (Criteria) this;
        }

        public Criteria andTfsOrizationIdEqualTo(Integer value) {
            addCriterion("tfs_orization_id =", value, "tfsOrizationId");
            return (Criteria) this;
        }

        public Criteria andTfsOrizationIdNotEqualTo(Integer value) {
            addCriterion("tfs_orization_id <>", value, "tfsOrizationId");
            return (Criteria) this;
        }

        public Criteria andTfsOrizationIdGreaterThan(Integer value) {
            addCriterion("tfs_orization_id >", value, "tfsOrizationId");
            return (Criteria) this;
        }

        public Criteria andTfsOrizationIdGreaterThanOrEqualTo(Integer value) {
            addCriterion("tfs_orization_id >=", value, "tfsOrizationId");
            return (Criteria) this;
        }

        public Criteria andTfsOrizationIdLessThan(Integer value) {
            addCriterion("tfs_orization_id <", value, "tfsOrizationId");
            return (Criteria) this;
        }

        public Criteria andTfsOrizationIdLessThanOrEqualTo(Integer value) {
            addCriterion("tfs_orization_id <=", value, "tfsOrizationId");
            return (Criteria) this;
        }

        public Criteria andTfsOrizationIdIn(List<Integer> values) {
            addCriterion("tfs_orization_id in", values, "tfsOrizationId");
            return (Criteria) this;
        }

        public Criteria andTfsOrizationIdNotIn(List<Integer> values) {
            addCriterion("tfs_orization_id not in", values, "tfsOrizationId");
            return (Criteria) this;
        }

        public Criteria andTfsOrizationIdBetween(Integer value1, Integer value2) {
            addCriterion("tfs_orization_id between", value1, value2, "tfsOrizationId");
            return (Criteria) this;
        }

        public Criteria andTfsOrizationIdNotBetween(Integer value1, Integer value2) {
            addCriterion("tfs_orization_id not between", value1, value2, "tfsOrizationId");
            return (Criteria) this;
        }

        public Criteria andCreateTimeIsNull() {
            addCriterion("create_time is null");
            return (Criteria) this;
        }

        public Criteria andCreateTimeIsNotNull() {
            addCriterion("create_time is not null");
            return (Criteria) this;
        }

        public Criteria andCreateTimeEqualTo(Long value) {
            addCriterion("create_time =", value, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeNotEqualTo(Long value) {
            addCriterion("create_time <>", value, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeGreaterThan(Long value) {
            addCriterion("create_time >", value, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeGreaterThanOrEqualTo(Long value) {
            addCriterion("create_time >=", value, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeLessThan(Long value) {
            addCriterion("create_time <", value, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeLessThanOrEqualTo(Long value) {
            addCriterion("create_time <=", value, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeIn(List<Long> values) {
            addCriterion("create_time in", values, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeNotIn(List<Long> values) {
            addCriterion("create_time not in", values, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeBetween(Long value1, Long value2) {
            addCriterion("create_time between", value1, value2, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeNotBetween(Long value1, Long value2) {
            addCriterion("create_time not between", value1, value2, "createTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeIsNull() {
            addCriterion("update_time is null");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeIsNotNull() {
            addCriterion("update_time is not null");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeEqualTo(Long value) {
            addCriterion("update_time =", value, "updateTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeNotEqualTo(Long value) {
            addCriterion("update_time <>", value, "updateTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeGreaterThan(Long value) {
            addCriterion("update_time >", value, "updateTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeGreaterThanOrEqualTo(Long value) {
            addCriterion("update_time >=", value, "updateTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeLessThan(Long value) {
            addCriterion("update_time <", value, "updateTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeLessThanOrEqualTo(Long value) {
            addCriterion("update_time <=", value, "updateTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeIn(List<Long> values) {
            addCriterion("update_time in", values, "updateTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeNotIn(List<Long> values) {
            addCriterion("update_time not in", values, "updateTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeBetween(Long value1, Long value2) {
            addCriterion("update_time between", value1, value2, "updateTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeNotBetween(Long value1, Long value2) {
            addCriterion("update_time not between", value1, value2, "updateTime");
            return (Criteria) this;
        }

        public Criteria andTriggeredIsNull() {
            addCriterion("triggered is null");
            return (Criteria) this;
        }

        public Criteria andTriggeredIsNotNull() {
            addCriterion("triggered is not null");
            return (Criteria) this;
        }

        public Criteria andTriggeredEqualTo(String value) {
            addCriterion("triggered =", value, "triggered");
            return (Criteria) this;
        }

        public Criteria andTriggeredNotEqualTo(String value) {
            addCriterion("triggered <>", value, "triggered");
            return (Criteria) this;
        }

        public Criteria andTriggeredGreaterThan(String value) {
            addCriterion("triggered >", value, "triggered");
            return (Criteria) this;
        }

        public Criteria andTriggeredGreaterThanOrEqualTo(String value) {
            addCriterion("triggered >=", value, "triggered");
            return (Criteria) this;
        }

        public Criteria andTriggeredLessThan(String value) {
            addCriterion("triggered <", value, "triggered");
            return (Criteria) this;
        }

        public Criteria andTriggeredLessThanOrEqualTo(String value) {
            addCriterion("triggered <=", value, "triggered");
            return (Criteria) this;
        }

        public Criteria andTriggeredLike(String value) {
            addCriterion("triggered like", value, "triggered");
            return (Criteria) this;
        }

        public Criteria andTriggeredNotLike(String value) {
            addCriterion("triggered not like", value, "triggered");
            return (Criteria) this;
        }

        public Criteria andTriggeredIn(List<String> values) {
            addCriterion("triggered in", values, "triggered");
            return (Criteria) this;
        }

        public Criteria andTriggeredNotIn(List<String> values) {
            addCriterion("triggered not in", values, "triggered");
            return (Criteria) this;
        }

        public Criteria andTriggeredBetween(String value1, String value2) {
            addCriterion("triggered between", value1, value2, "triggered");
            return (Criteria) this;
        }

        public Criteria andTriggeredNotBetween(String value1, String value2) {
            addCriterion("triggered not between", value1, value2, "triggered");
            return (Criteria) this;
        }

        public Criteria andImportSwaggerIdIsNull() {
            addCriterion("import_swagger_id is null");
            return (Criteria) this;
        }

        public Criteria andImportSwaggerIdIsNotNull() {
            addCriterion("import_swagger_id is not null");
            return (Criteria) this;
        }

        public Criteria andImportSwaggerIdEqualTo(String value) {
            addCriterion("import_swagger_id =", value, "importSwaggerId");
            return (Criteria) this;
        }

        public Criteria andImportSwaggerIdNotEqualTo(String value) {
            addCriterion("import_swagger_id <>", value, "importSwaggerId");
            return (Criteria) this;
        }

        public Criteria andImportSwaggerIdGreaterThan(String value) {
            addCriterion("import_swagger_id >", value, "importSwaggerId");
            return (Criteria) this;
        }

        public Criteria andImportSwaggerIdGreaterThanOrEqualTo(String value) {
            addCriterion("import_swagger_id >=", value, "importSwaggerId");
            return (Criteria) this;
        }

        public Criteria andImportSwaggerIdLessThan(String value) {
            addCriterion("import_swagger_id <", value, "importSwaggerId");
            return (Criteria) this;
        }

        public Criteria andImportSwaggerIdLessThanOrEqualTo(String value) {
            addCriterion("import_swagger_id <=", value, "importSwaggerId");
            return (Criteria) this;
        }

        public Criteria andImportSwaggerIdLike(String value) {
            addCriterion("import_swagger_id like", value, "importSwaggerId");
            return (Criteria) this;
        }

        public Criteria andImportSwaggerIdNotLike(String value) {
            addCriterion("import_swagger_id not like", value, "importSwaggerId");
            return (Criteria) this;
        }

        public Criteria andImportSwaggerIdIn(List<String> values) {
            addCriterion("import_swagger_id in", values, "importSwaggerId");
            return (Criteria) this;
        }

        public Criteria andImportSwaggerIdNotIn(List<String> values) {
            addCriterion("import_swagger_id not in", values, "importSwaggerId");
            return (Criteria) this;
        }

        public Criteria andImportSwaggerIdBetween(String value1, String value2) {
            addCriterion("import_swagger_id between", value1, value2, "importSwaggerId");
            return (Criteria) this;
        }

        public Criteria andImportSwaggerIdNotBetween(String value1, String value2) {
            addCriterion("import_swagger_id not between", value1, value2, "importSwaggerId");
            return (Criteria) this;
        }
    }

    public static class Criteria extends GeneratedCriteria {

        protected Criteria() {
            super();
        }
    }

    public static class Criterion {
        private String condition;

        private Object value;

        private Object secondValue;

        private boolean noValue;

        private boolean singleValue;

        private boolean betweenValue;

        private boolean listValue;

        private String typeHandler;

        public String getCondition() {
            return condition;
        }

        public Object getValue() {
            return value;
        }

        public Object getSecondValue() {
            return secondValue;
        }

        public boolean isNoValue() {
            return noValue;
        }

        public boolean isSingleValue() {
            return singleValue;
        }

        public boolean isBetweenValue() {
            return betweenValue;
        }

        public boolean isListValue() {
            return listValue;
        }

        public String getTypeHandler() {
            return typeHandler;
        }

        protected Criterion(String condition) {
            super();
            this.condition = condition;
            this.typeHandler = null;
            this.noValue = true;
        }

        protected Criterion(String condition, Object value, String typeHandler) {
            super();
            this.condition = condition;
            this.value = value;
            this.typeHandler = typeHandler;
            if (value instanceof List<?>) {
                this.listValue = true;
            } else {
                this.singleValue = true;
            }
        }

        protected Criterion(String condition, Object value) {
            this(condition, value, null);
        }

        protected Criterion(String condition, Object value, Object secondValue, String typeHandler) {
            super();
            this.condition = condition;
            this.value = value;
            this.secondValue = secondValue;
            this.typeHandler = typeHandler;
            this.betweenValue = true;
        }

        protected Criterion(String condition, Object value, Object secondValue) {
            this(condition, value, secondValue, null);
        }
    }
}