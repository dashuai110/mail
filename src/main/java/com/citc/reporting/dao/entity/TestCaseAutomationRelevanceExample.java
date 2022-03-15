package com.citc.reporting.dao.entity;

import java.util.ArrayList;
import java.util.List;

public class TestCaseAutomationRelevanceExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    public TestCaseAutomationRelevanceExample() {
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

        public Criteria andPlanAutomationIdIsNull() {
            addCriterion("plan_automation_id is null");
            return (Criteria) this;
        }

        public Criteria andPlanAutomationIdIsNotNull() {
            addCriterion("plan_automation_id is not null");
            return (Criteria) this;
        }

        public Criteria andPlanAutomationIdEqualTo(String value) {
            addCriterion("plan_automation_id =", value, "planAutomationId");
            return (Criteria) this;
        }

        public Criteria andPlanAutomationIdNotEqualTo(String value) {
            addCriterion("plan_automation_id <>", value, "planAutomationId");
            return (Criteria) this;
        }

        public Criteria andPlanAutomationIdGreaterThan(String value) {
            addCriterion("plan_automation_id >", value, "planAutomationId");
            return (Criteria) this;
        }

        public Criteria andPlanAutomationIdGreaterThanOrEqualTo(String value) {
            addCriterion("plan_automation_id >=", value, "planAutomationId");
            return (Criteria) this;
        }

        public Criteria andPlanAutomationIdLessThan(String value) {
            addCriterion("plan_automation_id <", value, "planAutomationId");
            return (Criteria) this;
        }

        public Criteria andPlanAutomationIdLessThanOrEqualTo(String value) {
            addCriterion("plan_automation_id <=", value, "planAutomationId");
            return (Criteria) this;
        }

        public Criteria andPlanAutomationIdLike(String value) {
            addCriterion("plan_automation_id like", value, "planAutomationId");
            return (Criteria) this;
        }

        public Criteria andPlanAutomationIdNotLike(String value) {
            addCriterion("plan_automation_id not like", value, "planAutomationId");
            return (Criteria) this;
        }

        public Criteria andPlanAutomationIdIn(List<String> values) {
            addCriterion("plan_automation_id in", values, "planAutomationId");
            return (Criteria) this;
        }

        public Criteria andPlanAutomationIdNotIn(List<String> values) {
            addCriterion("plan_automation_id not in", values, "planAutomationId");
            return (Criteria) this;
        }

        public Criteria andPlanAutomationIdBetween(String value1, String value2) {
            addCriterion("plan_automation_id between", value1, value2, "planAutomationId");
            return (Criteria) this;
        }

        public Criteria andPlanAutomationIdNotBetween(String value1, String value2) {
            addCriterion("plan_automation_id not between", value1, value2, "planAutomationId");
            return (Criteria) this;
        }

        public Criteria andApiDefinitionIdIsNull() {
            addCriterion("api_definition_id is null");
            return (Criteria) this;
        }

        public Criteria andApiDefinitionIdIsNotNull() {
            addCriterion("api_definition_id is not null");
            return (Criteria) this;
        }

        public Criteria andApiDefinitionIdEqualTo(String value) {
            addCriterion("api_definition_id =", value, "apiDefinitionId");
            return (Criteria) this;
        }

        public Criteria andApiDefinitionIdNotEqualTo(String value) {
            addCriterion("api_definition_id <>", value, "apiDefinitionId");
            return (Criteria) this;
        }

        public Criteria andApiDefinitionIdGreaterThan(String value) {
            addCriterion("api_definition_id >", value, "apiDefinitionId");
            return (Criteria) this;
        }

        public Criteria andApiDefinitionIdGreaterThanOrEqualTo(String value) {
            addCriterion("api_definition_id >=", value, "apiDefinitionId");
            return (Criteria) this;
        }

        public Criteria andApiDefinitionIdLessThan(String value) {
            addCriterion("api_definition_id <", value, "apiDefinitionId");
            return (Criteria) this;
        }

        public Criteria andApiDefinitionIdLessThanOrEqualTo(String value) {
            addCriterion("api_definition_id <=", value, "apiDefinitionId");
            return (Criteria) this;
        }

        public Criteria andApiDefinitionIdLike(String value) {
            addCriterion("api_definition_id like", value, "apiDefinitionId");
            return (Criteria) this;
        }

        public Criteria andApiDefinitionIdNotLike(String value) {
            addCriterion("api_definition_id not like", value, "apiDefinitionId");
            return (Criteria) this;
        }

        public Criteria andApiDefinitionIdIn(List<String> values) {
            addCriterion("api_definition_id in", values, "apiDefinitionId");
            return (Criteria) this;
        }

        public Criteria andApiDefinitionIdNotIn(List<String> values) {
            addCriterion("api_definition_id not in", values, "apiDefinitionId");
            return (Criteria) this;
        }

        public Criteria andApiDefinitionIdBetween(String value1, String value2) {
            addCriterion("api_definition_id between", value1, value2, "apiDefinitionId");
            return (Criteria) this;
        }

        public Criteria andApiDefinitionIdNotBetween(String value1, String value2) {
            addCriterion("api_definition_id not between", value1, value2, "apiDefinitionId");
            return (Criteria) this;
        }

        public Criteria andApiTestplanIdIsNull() {
            addCriterion("api_testplan_id is null");
            return (Criteria) this;
        }

        public Criteria andApiTestplanIdIsNotNull() {
            addCriterion("api_testplan_id is not null");
            return (Criteria) this;
        }

        public Criteria andApiTestplanIdEqualTo(String value) {
            addCriterion("api_testplan_id =", value, "apiTestplanId");
            return (Criteria) this;
        }

        public Criteria andApiTestplanIdNotEqualTo(String value) {
            addCriterion("api_testplan_id <>", value, "apiTestplanId");
            return (Criteria) this;
        }

        public Criteria andApiTestplanIdGreaterThan(String value) {
            addCriterion("api_testplan_id >", value, "apiTestplanId");
            return (Criteria) this;
        }

        public Criteria andApiTestplanIdGreaterThanOrEqualTo(String value) {
            addCriterion("api_testplan_id >=", value, "apiTestplanId");
            return (Criteria) this;
        }

        public Criteria andApiTestplanIdLessThan(String value) {
            addCriterion("api_testplan_id <", value, "apiTestplanId");
            return (Criteria) this;
        }

        public Criteria andApiTestplanIdLessThanOrEqualTo(String value) {
            addCriterion("api_testplan_id <=", value, "apiTestplanId");
            return (Criteria) this;
        }

        public Criteria andApiTestplanIdLike(String value) {
            addCriterion("api_testplan_id like", value, "apiTestplanId");
            return (Criteria) this;
        }

        public Criteria andApiTestplanIdNotLike(String value) {
            addCriterion("api_testplan_id not like", value, "apiTestplanId");
            return (Criteria) this;
        }

        public Criteria andApiTestplanIdIn(List<String> values) {
            addCriterion("api_testplan_id in", values, "apiTestplanId");
            return (Criteria) this;
        }

        public Criteria andApiTestplanIdNotIn(List<String> values) {
            addCriterion("api_testplan_id not in", values, "apiTestplanId");
            return (Criteria) this;
        }

        public Criteria andApiTestplanIdBetween(String value1, String value2) {
            addCriterion("api_testplan_id between", value1, value2, "apiTestplanId");
            return (Criteria) this;
        }

        public Criteria andApiTestplanIdNotBetween(String value1, String value2) {
            addCriterion("api_testplan_id not between", value1, value2, "apiTestplanId");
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