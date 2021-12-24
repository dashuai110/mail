package com.citc.reporting.dao.entity;

import java.util.ArrayList;
import java.util.List;

public class TfsTestAssociatedExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    public TfsTestAssociatedExample() {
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

        public Criteria andIdEqualTo(String value) {
            addCriterion("id =", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotEqualTo(String value) {
            addCriterion("id <>", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdGreaterThan(String value) {
            addCriterion("id >", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdGreaterThanOrEqualTo(String value) {
            addCriterion("id >=", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdLessThan(String value) {
            addCriterion("id <", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdLessThanOrEqualTo(String value) {
            addCriterion("id <=", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdLike(String value) {
            addCriterion("id like", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotLike(String value) {
            addCriterion("id not like", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdIn(List<String> values) {
            addCriterion("id in", values, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotIn(List<String> values) {
            addCriterion("id not in", values, "id");
            return (Criteria) this;
        }

        public Criteria andIdBetween(String value1, String value2) {
            addCriterion("id between", value1, value2, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotBetween(String value1, String value2) {
            addCriterion("id not between", value1, value2, "id");
            return (Criteria) this;
        }

        public Criteria andOrganizationNameIsNull() {
            addCriterion("organization_name is null");
            return (Criteria) this;
        }

        public Criteria andOrganizationNameIsNotNull() {
            addCriterion("organization_name is not null");
            return (Criteria) this;
        }

        public Criteria andOrganizationNameEqualTo(String value) {
            addCriterion("organization_name =", value, "organizationName");
            return (Criteria) this;
        }

        public Criteria andOrganizationNameNotEqualTo(String value) {
            addCriterion("organization_name <>", value, "organizationName");
            return (Criteria) this;
        }

        public Criteria andOrganizationNameGreaterThan(String value) {
            addCriterion("organization_name >", value, "organizationName");
            return (Criteria) this;
        }

        public Criteria andOrganizationNameGreaterThanOrEqualTo(String value) {
            addCriterion("organization_name >=", value, "organizationName");
            return (Criteria) this;
        }

        public Criteria andOrganizationNameLessThan(String value) {
            addCriterion("organization_name <", value, "organizationName");
            return (Criteria) this;
        }

        public Criteria andOrganizationNameLessThanOrEqualTo(String value) {
            addCriterion("organization_name <=", value, "organizationName");
            return (Criteria) this;
        }

        public Criteria andOrganizationNameLike(String value) {
            addCriterion("organization_name like", value, "organizationName");
            return (Criteria) this;
        }

        public Criteria andOrganizationNameNotLike(String value) {
            addCriterion("organization_name not like", value, "organizationName");
            return (Criteria) this;
        }

        public Criteria andOrganizationNameIn(List<String> values) {
            addCriterion("organization_name in", values, "organizationName");
            return (Criteria) this;
        }

        public Criteria andOrganizationNameNotIn(List<String> values) {
            addCriterion("organization_name not in", values, "organizationName");
            return (Criteria) this;
        }

        public Criteria andOrganizationNameBetween(String value1, String value2) {
            addCriterion("organization_name between", value1, value2, "organizationName");
            return (Criteria) this;
        }

        public Criteria andOrganizationNameNotBetween(String value1, String value2) {
            addCriterion("organization_name not between", value1, value2, "organizationName");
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

        public Criteria andOrganizationIdIsNull() {
            addCriterion("organization_id is null");
            return (Criteria) this;
        }

        public Criteria andOrganizationIdIsNotNull() {
            addCriterion("organization_id is not null");
            return (Criteria) this;
        }

        public Criteria andOrganizationIdEqualTo(String value) {
            addCriterion("organization_id =", value, "organizationId");
            return (Criteria) this;
        }

        public Criteria andOrganizationIdNotEqualTo(String value) {
            addCriterion("organization_id <>", value, "organizationId");
            return (Criteria) this;
        }

        public Criteria andOrganizationIdGreaterThan(String value) {
            addCriterion("organization_id >", value, "organizationId");
            return (Criteria) this;
        }

        public Criteria andOrganizationIdGreaterThanOrEqualTo(String value) {
            addCriterion("organization_id >=", value, "organizationId");
            return (Criteria) this;
        }

        public Criteria andOrganizationIdLessThan(String value) {
            addCriterion("organization_id <", value, "organizationId");
            return (Criteria) this;
        }

        public Criteria andOrganizationIdLessThanOrEqualTo(String value) {
            addCriterion("organization_id <=", value, "organizationId");
            return (Criteria) this;
        }

        public Criteria andOrganizationIdLike(String value) {
            addCriterion("organization_id like", value, "organizationId");
            return (Criteria) this;
        }

        public Criteria andOrganizationIdNotLike(String value) {
            addCriterion("organization_id not like", value, "organizationId");
            return (Criteria) this;
        }

        public Criteria andOrganizationIdIn(List<String> values) {
            addCriterion("organization_id in", values, "organizationId");
            return (Criteria) this;
        }

        public Criteria andOrganizationIdNotIn(List<String> values) {
            addCriterion("organization_id not in", values, "organizationId");
            return (Criteria) this;
        }

        public Criteria andOrganizationIdBetween(String value1, String value2) {
            addCriterion("organization_id between", value1, value2, "organizationId");
            return (Criteria) this;
        }

        public Criteria andOrganizationIdNotBetween(String value1, String value2) {
            addCriterion("organization_id not between", value1, value2, "organizationId");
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

        public Criteria andWorspaceIdIsNull() {
            addCriterion("worspace_id is null");
            return (Criteria) this;
        }

        public Criteria andWorspaceIdIsNotNull() {
            addCriterion("worspace_id is not null");
            return (Criteria) this;
        }

        public Criteria andWorspaceIdEqualTo(String value) {
            addCriterion("worspace_id =", value, "worspaceId");
            return (Criteria) this;
        }

        public Criteria andWorspaceIdNotEqualTo(String value) {
            addCriterion("worspace_id <>", value, "worspaceId");
            return (Criteria) this;
        }

        public Criteria andWorspaceIdGreaterThan(String value) {
            addCriterion("worspace_id >", value, "worspaceId");
            return (Criteria) this;
        }

        public Criteria andWorspaceIdGreaterThanOrEqualTo(String value) {
            addCriterion("worspace_id >=", value, "worspaceId");
            return (Criteria) this;
        }

        public Criteria andWorspaceIdLessThan(String value) {
            addCriterion("worspace_id <", value, "worspaceId");
            return (Criteria) this;
        }

        public Criteria andWorspaceIdLessThanOrEqualTo(String value) {
            addCriterion("worspace_id <=", value, "worspaceId");
            return (Criteria) this;
        }

        public Criteria andWorspaceIdLike(String value) {
            addCriterion("worspace_id like", value, "worspaceId");
            return (Criteria) this;
        }

        public Criteria andWorspaceIdNotLike(String value) {
            addCriterion("worspace_id not like", value, "worspaceId");
            return (Criteria) this;
        }

        public Criteria andWorspaceIdIn(List<String> values) {
            addCriterion("worspace_id in", values, "worspaceId");
            return (Criteria) this;
        }

        public Criteria andWorspaceIdNotIn(List<String> values) {
            addCriterion("worspace_id not in", values, "worspaceId");
            return (Criteria) this;
        }

        public Criteria andWorspaceIdBetween(String value1, String value2) {
            addCriterion("worspace_id between", value1, value2, "worspaceId");
            return (Criteria) this;
        }

        public Criteria andWorspaceIdNotBetween(String value1, String value2) {
            addCriterion("worspace_id not between", value1, value2, "worspaceId");
            return (Criteria) this;
        }

        public Criteria andTfsProjectIdIsNull() {
            addCriterion("tfs_project_id is null");
            return (Criteria) this;
        }

        public Criteria andTfsProjectIdIsNotNull() {
            addCriterion("tfs_project_id is not null");
            return (Criteria) this;
        }

        public Criteria andTfsProjectIdEqualTo(String value) {
            addCriterion("tfs_project_id =", value, "tfsProjectId");
            return (Criteria) this;
        }

        public Criteria andTfsProjectIdNotEqualTo(String value) {
            addCriterion("tfs_project_id <>", value, "tfsProjectId");
            return (Criteria) this;
        }

        public Criteria andTfsProjectIdGreaterThan(String value) {
            addCriterion("tfs_project_id >", value, "tfsProjectId");
            return (Criteria) this;
        }

        public Criteria andTfsProjectIdGreaterThanOrEqualTo(String value) {
            addCriterion("tfs_project_id >=", value, "tfsProjectId");
            return (Criteria) this;
        }

        public Criteria andTfsProjectIdLessThan(String value) {
            addCriterion("tfs_project_id <", value, "tfsProjectId");
            return (Criteria) this;
        }

        public Criteria andTfsProjectIdLessThanOrEqualTo(String value) {
            addCriterion("tfs_project_id <=", value, "tfsProjectId");
            return (Criteria) this;
        }

        public Criteria andTfsProjectIdLike(String value) {
            addCriterion("tfs_project_id like", value, "tfsProjectId");
            return (Criteria) this;
        }

        public Criteria andTfsProjectIdNotLike(String value) {
            addCriterion("tfs_project_id not like", value, "tfsProjectId");
            return (Criteria) this;
        }

        public Criteria andTfsProjectIdIn(List<String> values) {
            addCriterion("tfs_project_id in", values, "tfsProjectId");
            return (Criteria) this;
        }

        public Criteria andTfsProjectIdNotIn(List<String> values) {
            addCriterion("tfs_project_id not in", values, "tfsProjectId");
            return (Criteria) this;
        }

        public Criteria andTfsProjectIdBetween(String value1, String value2) {
            addCriterion("tfs_project_id between", value1, value2, "tfsProjectId");
            return (Criteria) this;
        }

        public Criteria andTfsProjectIdNotBetween(String value1, String value2) {
            addCriterion("tfs_project_id not between", value1, value2, "tfsProjectId");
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

        public Criteria andTfsOrizationIdEqualTo(String value) {
            addCriterion("tfs_orization_id =", value, "tfsOrizationId");
            return (Criteria) this;
        }

        public Criteria andTfsOrizationIdNotEqualTo(String value) {
            addCriterion("tfs_orization_id <>", value, "tfsOrizationId");
            return (Criteria) this;
        }

        public Criteria andTfsOrizationIdGreaterThan(String value) {
            addCriterion("tfs_orization_id >", value, "tfsOrizationId");
            return (Criteria) this;
        }

        public Criteria andTfsOrizationIdGreaterThanOrEqualTo(String value) {
            addCriterion("tfs_orization_id >=", value, "tfsOrizationId");
            return (Criteria) this;
        }

        public Criteria andTfsOrizationIdLessThan(String value) {
            addCriterion("tfs_orization_id <", value, "tfsOrizationId");
            return (Criteria) this;
        }

        public Criteria andTfsOrizationIdLessThanOrEqualTo(String value) {
            addCriterion("tfs_orization_id <=", value, "tfsOrizationId");
            return (Criteria) this;
        }

        public Criteria andTfsOrizationIdLike(String value) {
            addCriterion("tfs_orization_id like", value, "tfsOrizationId");
            return (Criteria) this;
        }

        public Criteria andTfsOrizationIdNotLike(String value) {
            addCriterion("tfs_orization_id not like", value, "tfsOrizationId");
            return (Criteria) this;
        }

        public Criteria andTfsOrizationIdIn(List<String> values) {
            addCriterion("tfs_orization_id in", values, "tfsOrizationId");
            return (Criteria) this;
        }

        public Criteria andTfsOrizationIdNotIn(List<String> values) {
            addCriterion("tfs_orization_id not in", values, "tfsOrizationId");
            return (Criteria) this;
        }

        public Criteria andTfsOrizationIdBetween(String value1, String value2) {
            addCriterion("tfs_orization_id between", value1, value2, "tfsOrizationId");
            return (Criteria) this;
        }

        public Criteria andTfsOrizationIdNotBetween(String value1, String value2) {
            addCriterion("tfs_orization_id not between", value1, value2, "tfsOrizationId");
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