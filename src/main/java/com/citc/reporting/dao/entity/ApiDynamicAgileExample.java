package com.citc.reporting.dao.entity;

import java.util.ArrayList;
import java.util.List;

public class ApiDynamicAgileExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    public ApiDynamicAgileExample() {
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

        public Criteria andTestPlanIdIsNull() {
            addCriterion("test_plan_id is null");
            return (Criteria) this;
        }

        public Criteria andTestPlanIdIsNotNull() {
            addCriterion("test_plan_id is not null");
            return (Criteria) this;
        }

        public Criteria andTestPlanIdEqualTo(String value) {
            addCriterion("test_plan_id =", value, "testPlanId");
            return (Criteria) this;
        }

        public Criteria andTestPlanIdNotEqualTo(String value) {
            addCriterion("test_plan_id <>", value, "testPlanId");
            return (Criteria) this;
        }

        public Criteria andTestPlanIdGreaterThan(String value) {
            addCriterion("test_plan_id >", value, "testPlanId");
            return (Criteria) this;
        }

        public Criteria andTestPlanIdGreaterThanOrEqualTo(String value) {
            addCriterion("test_plan_id >=", value, "testPlanId");
            return (Criteria) this;
        }

        public Criteria andTestPlanIdLessThan(String value) {
            addCriterion("test_plan_id <", value, "testPlanId");
            return (Criteria) this;
        }

        public Criteria andTestPlanIdLessThanOrEqualTo(String value) {
            addCriterion("test_plan_id <=", value, "testPlanId");
            return (Criteria) this;
        }

        public Criteria andTestPlanIdLike(String value) {
            addCriterion("test_plan_id like", value, "testPlanId");
            return (Criteria) this;
        }

        public Criteria andTestPlanIdNotLike(String value) {
            addCriterion("test_plan_id not like", value, "testPlanId");
            return (Criteria) this;
        }

        public Criteria andTestPlanIdIn(List<String> values) {
            addCriterion("test_plan_id in", values, "testPlanId");
            return (Criteria) this;
        }

        public Criteria andTestPlanIdNotIn(List<String> values) {
            addCriterion("test_plan_id not in", values, "testPlanId");
            return (Criteria) this;
        }

        public Criteria andTestPlanIdBetween(String value1, String value2) {
            addCriterion("test_plan_id between", value1, value2, "testPlanId");
            return (Criteria) this;
        }

        public Criteria andTestPlanIdNotBetween(String value1, String value2) {
            addCriterion("test_plan_id not between", value1, value2, "testPlanId");
            return (Criteria) this;
        }

        public Criteria andExecScenarioTestNumIsNull() {
            addCriterion("exec_scenario_test_num is null");
            return (Criteria) this;
        }

        public Criteria andExecScenarioTestNumIsNotNull() {
            addCriterion("exec_scenario_test_num is not null");
            return (Criteria) this;
        }

        public Criteria andExecScenarioTestNumEqualTo(Integer value) {
            addCriterion("exec_scenario_test_num =", value, "execScenarioTestNum");
            return (Criteria) this;
        }

        public Criteria andExecScenarioTestNumNotEqualTo(Integer value) {
            addCriterion("exec_scenario_test_num <>", value, "execScenarioTestNum");
            return (Criteria) this;
        }

        public Criteria andExecScenarioTestNumGreaterThan(Integer value) {
            addCriterion("exec_scenario_test_num >", value, "execScenarioTestNum");
            return (Criteria) this;
        }

        public Criteria andExecScenarioTestNumGreaterThanOrEqualTo(Integer value) {
            addCriterion("exec_scenario_test_num >=", value, "execScenarioTestNum");
            return (Criteria) this;
        }

        public Criteria andExecScenarioTestNumLessThan(Integer value) {
            addCriterion("exec_scenario_test_num <", value, "execScenarioTestNum");
            return (Criteria) this;
        }

        public Criteria andExecScenarioTestNumLessThanOrEqualTo(Integer value) {
            addCriterion("exec_scenario_test_num <=", value, "execScenarioTestNum");
            return (Criteria) this;
        }

        public Criteria andExecScenarioTestNumIn(List<Integer> values) {
            addCriterion("exec_scenario_test_num in", values, "execScenarioTestNum");
            return (Criteria) this;
        }

        public Criteria andExecScenarioTestNumNotIn(List<Integer> values) {
            addCriterion("exec_scenario_test_num not in", values, "execScenarioTestNum");
            return (Criteria) this;
        }

        public Criteria andExecScenarioTestNumBetween(Integer value1, Integer value2) {
            addCriterion("exec_scenario_test_num between", value1, value2, "execScenarioTestNum");
            return (Criteria) this;
        }

        public Criteria andExecScenarioTestNumNotBetween(Integer value1, Integer value2) {
            addCriterion("exec_scenario_test_num not between", value1, value2, "execScenarioTestNum");
            return (Criteria) this;
        }

        public Criteria andExecApiNumIsNull() {
            addCriterion("exec_api_num is null");
            return (Criteria) this;
        }

        public Criteria andExecApiNumIsNotNull() {
            addCriterion("exec_api_num is not null");
            return (Criteria) this;
        }

        public Criteria andExecApiNumEqualTo(Integer value) {
            addCriterion("exec_api_num =", value, "execApiNum");
            return (Criteria) this;
        }

        public Criteria andExecApiNumNotEqualTo(Integer value) {
            addCriterion("exec_api_num <>", value, "execApiNum");
            return (Criteria) this;
        }

        public Criteria andExecApiNumGreaterThan(Integer value) {
            addCriterion("exec_api_num >", value, "execApiNum");
            return (Criteria) this;
        }

        public Criteria andExecApiNumGreaterThanOrEqualTo(Integer value) {
            addCriterion("exec_api_num >=", value, "execApiNum");
            return (Criteria) this;
        }

        public Criteria andExecApiNumLessThan(Integer value) {
            addCriterion("exec_api_num <", value, "execApiNum");
            return (Criteria) this;
        }

        public Criteria andExecApiNumLessThanOrEqualTo(Integer value) {
            addCriterion("exec_api_num <=", value, "execApiNum");
            return (Criteria) this;
        }

        public Criteria andExecApiNumIn(List<Integer> values) {
            addCriterion("exec_api_num in", values, "execApiNum");
            return (Criteria) this;
        }

        public Criteria andExecApiNumNotIn(List<Integer> values) {
            addCriterion("exec_api_num not in", values, "execApiNum");
            return (Criteria) this;
        }

        public Criteria andExecApiNumBetween(Integer value1, Integer value2) {
            addCriterion("exec_api_num between", value1, value2, "execApiNum");
            return (Criteria) this;
        }

        public Criteria andExecApiNumNotBetween(Integer value1, Integer value2) {
            addCriterion("exec_api_num not between", value1, value2, "execApiNum");
            return (Criteria) this;
        }

        public Criteria andTestApiNumIsNull() {
            addCriterion("test_api_num is null");
            return (Criteria) this;
        }

        public Criteria andTestApiNumIsNotNull() {
            addCriterion("test_api_num is not null");
            return (Criteria) this;
        }

        public Criteria andTestApiNumEqualTo(Integer value) {
            addCriterion("test_api_num =", value, "testApiNum");
            return (Criteria) this;
        }

        public Criteria andTestApiNumNotEqualTo(Integer value) {
            addCriterion("test_api_num <>", value, "testApiNum");
            return (Criteria) this;
        }

        public Criteria andTestApiNumGreaterThan(Integer value) {
            addCriterion("test_api_num >", value, "testApiNum");
            return (Criteria) this;
        }

        public Criteria andTestApiNumGreaterThanOrEqualTo(Integer value) {
            addCriterion("test_api_num >=", value, "testApiNum");
            return (Criteria) this;
        }

        public Criteria andTestApiNumLessThan(Integer value) {
            addCriterion("test_api_num <", value, "testApiNum");
            return (Criteria) this;
        }

        public Criteria andTestApiNumLessThanOrEqualTo(Integer value) {
            addCriterion("test_api_num <=", value, "testApiNum");
            return (Criteria) this;
        }

        public Criteria andTestApiNumIn(List<Integer> values) {
            addCriterion("test_api_num in", values, "testApiNum");
            return (Criteria) this;
        }

        public Criteria andTestApiNumNotIn(List<Integer> values) {
            addCriterion("test_api_num not in", values, "testApiNum");
            return (Criteria) this;
        }

        public Criteria andTestApiNumBetween(Integer value1, Integer value2) {
            addCriterion("test_api_num between", value1, value2, "testApiNum");
            return (Criteria) this;
        }

        public Criteria andTestApiNumNotBetween(Integer value1, Integer value2) {
            addCriterion("test_api_num not between", value1, value2, "testApiNum");
            return (Criteria) this;
        }

        public Criteria andApiTestRateIsNull() {
            addCriterion("api_test_rate is null");
            return (Criteria) this;
        }

        public Criteria andApiTestRateIsNotNull() {
            addCriterion("api_test_rate is not null");
            return (Criteria) this;
        }

        public Criteria andApiTestRateEqualTo(Double value) {
            addCriterion("api_test_rate =", value, "apiTestRate");
            return (Criteria) this;
        }

        public Criteria andApiTestRateNotEqualTo(Double value) {
            addCriterion("api_test_rate <>", value, "apiTestRate");
            return (Criteria) this;
        }

        public Criteria andApiTestRateGreaterThan(Double value) {
            addCriterion("api_test_rate >", value, "apiTestRate");
            return (Criteria) this;
        }

        public Criteria andApiTestRateGreaterThanOrEqualTo(Double value) {
            addCriterion("api_test_rate >=", value, "apiTestRate");
            return (Criteria) this;
        }

        public Criteria andApiTestRateLessThan(Double value) {
            addCriterion("api_test_rate <", value, "apiTestRate");
            return (Criteria) this;
        }

        public Criteria andApiTestRateLessThanOrEqualTo(Double value) {
            addCriterion("api_test_rate <=", value, "apiTestRate");
            return (Criteria) this;
        }

        public Criteria andApiTestRateIn(List<Double> values) {
            addCriterion("api_test_rate in", values, "apiTestRate");
            return (Criteria) this;
        }

        public Criteria andApiTestRateNotIn(List<Double> values) {
            addCriterion("api_test_rate not in", values, "apiTestRate");
            return (Criteria) this;
        }

        public Criteria andApiTestRateBetween(Double value1, Double value2) {
            addCriterion("api_test_rate between", value1, value2, "apiTestRate");
            return (Criteria) this;
        }

        public Criteria andApiTestRateNotBetween(Double value1, Double value2) {
            addCriterion("api_test_rate not between", value1, value2, "apiTestRate");
            return (Criteria) this;
        }

        public Criteria andWorkSpaceIdIsNull() {
            addCriterion("work_space_id is null");
            return (Criteria) this;
        }

        public Criteria andWorkSpaceIdIsNotNull() {
            addCriterion("work_space_id is not null");
            return (Criteria) this;
        }

        public Criteria andWorkSpaceIdEqualTo(String value) {
            addCriterion("work_space_id =", value, "workSpaceId");
            return (Criteria) this;
        }

        public Criteria andWorkSpaceIdNotEqualTo(String value) {
            addCriterion("work_space_id <>", value, "workSpaceId");
            return (Criteria) this;
        }

        public Criteria andWorkSpaceIdGreaterThan(String value) {
            addCriterion("work_space_id >", value, "workSpaceId");
            return (Criteria) this;
        }

        public Criteria andWorkSpaceIdGreaterThanOrEqualTo(String value) {
            addCriterion("work_space_id >=", value, "workSpaceId");
            return (Criteria) this;
        }

        public Criteria andWorkSpaceIdLessThan(String value) {
            addCriterion("work_space_id <", value, "workSpaceId");
            return (Criteria) this;
        }

        public Criteria andWorkSpaceIdLessThanOrEqualTo(String value) {
            addCriterion("work_space_id <=", value, "workSpaceId");
            return (Criteria) this;
        }

        public Criteria andWorkSpaceIdLike(String value) {
            addCriterion("work_space_id like", value, "workSpaceId");
            return (Criteria) this;
        }

        public Criteria andWorkSpaceIdNotLike(String value) {
            addCriterion("work_space_id not like", value, "workSpaceId");
            return (Criteria) this;
        }

        public Criteria andWorkSpaceIdIn(List<String> values) {
            addCriterion("work_space_id in", values, "workSpaceId");
            return (Criteria) this;
        }

        public Criteria andWorkSpaceIdNotIn(List<String> values) {
            addCriterion("work_space_id not in", values, "workSpaceId");
            return (Criteria) this;
        }

        public Criteria andWorkSpaceIdBetween(String value1, String value2) {
            addCriterion("work_space_id between", value1, value2, "workSpaceId");
            return (Criteria) this;
        }

        public Criteria andWorkSpaceIdNotBetween(String value1, String value2) {
            addCriterion("work_space_id not between", value1, value2, "workSpaceId");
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