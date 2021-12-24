package com.citc.reporting.dao.entity;

import java.util.ArrayList;
import java.util.List;

public class StatisticsProjectInfoExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    public StatisticsProjectInfoExample() {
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

        public Criteria andTestCaseNumIsNull() {
            addCriterion("test_case_num is null");
            return (Criteria) this;
        }

        public Criteria andTestCaseNumIsNotNull() {
            addCriterion("test_case_num is not null");
            return (Criteria) this;
        }

        public Criteria andTestCaseNumEqualTo(Integer value) {
            addCriterion("test_case_num =", value, "testCaseNum");
            return (Criteria) this;
        }

        public Criteria andTestCaseNumNotEqualTo(Integer value) {
            addCriterion("test_case_num <>", value, "testCaseNum");
            return (Criteria) this;
        }

        public Criteria andTestCaseNumGreaterThan(Integer value) {
            addCriterion("test_case_num >", value, "testCaseNum");
            return (Criteria) this;
        }

        public Criteria andTestCaseNumGreaterThanOrEqualTo(Integer value) {
            addCriterion("test_case_num >=", value, "testCaseNum");
            return (Criteria) this;
        }

        public Criteria andTestCaseNumLessThan(Integer value) {
            addCriterion("test_case_num <", value, "testCaseNum");
            return (Criteria) this;
        }

        public Criteria andTestCaseNumLessThanOrEqualTo(Integer value) {
            addCriterion("test_case_num <=", value, "testCaseNum");
            return (Criteria) this;
        }

        public Criteria andTestCaseNumIn(List<Integer> values) {
            addCriterion("test_case_num in", values, "testCaseNum");
            return (Criteria) this;
        }

        public Criteria andTestCaseNumNotIn(List<Integer> values) {
            addCriterion("test_case_num not in", values, "testCaseNum");
            return (Criteria) this;
        }

        public Criteria andTestCaseNumBetween(Integer value1, Integer value2) {
            addCriterion("test_case_num between", value1, value2, "testCaseNum");
            return (Criteria) this;
        }

        public Criteria andTestCaseNumNotBetween(Integer value1, Integer value2) {
            addCriterion("test_case_num not between", value1, value2, "testCaseNum");
            return (Criteria) this;
        }

        public Criteria andApiCaseNumIsNull() {
            addCriterion("api_case_num is null");
            return (Criteria) this;
        }

        public Criteria andApiCaseNumIsNotNull() {
            addCriterion("api_case_num is not null");
            return (Criteria) this;
        }

        public Criteria andApiCaseNumEqualTo(Integer value) {
            addCriterion("api_case_num =", value, "apiCaseNum");
            return (Criteria) this;
        }

        public Criteria andApiCaseNumNotEqualTo(Integer value) {
            addCriterion("api_case_num <>", value, "apiCaseNum");
            return (Criteria) this;
        }

        public Criteria andApiCaseNumGreaterThan(Integer value) {
            addCriterion("api_case_num >", value, "apiCaseNum");
            return (Criteria) this;
        }

        public Criteria andApiCaseNumGreaterThanOrEqualTo(Integer value) {
            addCriterion("api_case_num >=", value, "apiCaseNum");
            return (Criteria) this;
        }

        public Criteria andApiCaseNumLessThan(Integer value) {
            addCriterion("api_case_num <", value, "apiCaseNum");
            return (Criteria) this;
        }

        public Criteria andApiCaseNumLessThanOrEqualTo(Integer value) {
            addCriterion("api_case_num <=", value, "apiCaseNum");
            return (Criteria) this;
        }

        public Criteria andApiCaseNumIn(List<Integer> values) {
            addCriterion("api_case_num in", values, "apiCaseNum");
            return (Criteria) this;
        }

        public Criteria andApiCaseNumNotIn(List<Integer> values) {
            addCriterion("api_case_num not in", values, "apiCaseNum");
            return (Criteria) this;
        }

        public Criteria andApiCaseNumBetween(Integer value1, Integer value2) {
            addCriterion("api_case_num between", value1, value2, "apiCaseNum");
            return (Criteria) this;
        }

        public Criteria andApiCaseNumNotBetween(Integer value1, Integer value2) {
            addCriterion("api_case_num not between", value1, value2, "apiCaseNum");
            return (Criteria) this;
        }

        public Criteria andScenarioNumIsNull() {
            addCriterion("scenario_num is null");
            return (Criteria) this;
        }

        public Criteria andScenarioNumIsNotNull() {
            addCriterion("scenario_num is not null");
            return (Criteria) this;
        }

        public Criteria andScenarioNumEqualTo(Integer value) {
            addCriterion("scenario_num =", value, "scenarioNum");
            return (Criteria) this;
        }

        public Criteria andScenarioNumNotEqualTo(Integer value) {
            addCriterion("scenario_num <>", value, "scenarioNum");
            return (Criteria) this;
        }

        public Criteria andScenarioNumGreaterThan(Integer value) {
            addCriterion("scenario_num >", value, "scenarioNum");
            return (Criteria) this;
        }

        public Criteria andScenarioNumGreaterThanOrEqualTo(Integer value) {
            addCriterion("scenario_num >=", value, "scenarioNum");
            return (Criteria) this;
        }

        public Criteria andScenarioNumLessThan(Integer value) {
            addCriterion("scenario_num <", value, "scenarioNum");
            return (Criteria) this;
        }

        public Criteria andScenarioNumLessThanOrEqualTo(Integer value) {
            addCriterion("scenario_num <=", value, "scenarioNum");
            return (Criteria) this;
        }

        public Criteria andScenarioNumIn(List<Integer> values) {
            addCriterion("scenario_num in", values, "scenarioNum");
            return (Criteria) this;
        }

        public Criteria andScenarioNumNotIn(List<Integer> values) {
            addCriterion("scenario_num not in", values, "scenarioNum");
            return (Criteria) this;
        }

        public Criteria andScenarioNumBetween(Integer value1, Integer value2) {
            addCriterion("scenario_num between", value1, value2, "scenarioNum");
            return (Criteria) this;
        }

        public Criteria andScenarioNumNotBetween(Integer value1, Integer value2) {
            addCriterion("scenario_num not between", value1, value2, "scenarioNum");
            return (Criteria) this;
        }

        public Criteria andTestPlanNumIsNull() {
            addCriterion("test_plan_num is null");
            return (Criteria) this;
        }

        public Criteria andTestPlanNumIsNotNull() {
            addCriterion("test_plan_num is not null");
            return (Criteria) this;
        }

        public Criteria andTestPlanNumEqualTo(Integer value) {
            addCriterion("test_plan_num =", value, "testPlanNum");
            return (Criteria) this;
        }

        public Criteria andTestPlanNumNotEqualTo(Integer value) {
            addCriterion("test_plan_num <>", value, "testPlanNum");
            return (Criteria) this;
        }

        public Criteria andTestPlanNumGreaterThan(Integer value) {
            addCriterion("test_plan_num >", value, "testPlanNum");
            return (Criteria) this;
        }

        public Criteria andTestPlanNumGreaterThanOrEqualTo(Integer value) {
            addCriterion("test_plan_num >=", value, "testPlanNum");
            return (Criteria) this;
        }

        public Criteria andTestPlanNumLessThan(Integer value) {
            addCriterion("test_plan_num <", value, "testPlanNum");
            return (Criteria) this;
        }

        public Criteria andTestPlanNumLessThanOrEqualTo(Integer value) {
            addCriterion("test_plan_num <=", value, "testPlanNum");
            return (Criteria) this;
        }

        public Criteria andTestPlanNumIn(List<Integer> values) {
            addCriterion("test_plan_num in", values, "testPlanNum");
            return (Criteria) this;
        }

        public Criteria andTestPlanNumNotIn(List<Integer> values) {
            addCriterion("test_plan_num not in", values, "testPlanNum");
            return (Criteria) this;
        }

        public Criteria andTestPlanNumBetween(Integer value1, Integer value2) {
            addCriterion("test_plan_num between", value1, value2, "testPlanNum");
            return (Criteria) this;
        }

        public Criteria andTestPlanNumNotBetween(Integer value1, Integer value2) {
            addCriterion("test_plan_num not between", value1, value2, "testPlanNum");
            return (Criteria) this;
        }

        public Criteria andLoadTestNumIsNull() {
            addCriterion("load_test_num is null");
            return (Criteria) this;
        }

        public Criteria andLoadTestNumIsNotNull() {
            addCriterion("load_test_num is not null");
            return (Criteria) this;
        }

        public Criteria andLoadTestNumEqualTo(Integer value) {
            addCriterion("load_test_num =", value, "loadTestNum");
            return (Criteria) this;
        }

        public Criteria andLoadTestNumNotEqualTo(Integer value) {
            addCriterion("load_test_num <>", value, "loadTestNum");
            return (Criteria) this;
        }

        public Criteria andLoadTestNumGreaterThan(Integer value) {
            addCriterion("load_test_num >", value, "loadTestNum");
            return (Criteria) this;
        }

        public Criteria andLoadTestNumGreaterThanOrEqualTo(Integer value) {
            addCriterion("load_test_num >=", value, "loadTestNum");
            return (Criteria) this;
        }

        public Criteria andLoadTestNumLessThan(Integer value) {
            addCriterion("load_test_num <", value, "loadTestNum");
            return (Criteria) this;
        }

        public Criteria andLoadTestNumLessThanOrEqualTo(Integer value) {
            addCriterion("load_test_num <=", value, "loadTestNum");
            return (Criteria) this;
        }

        public Criteria andLoadTestNumIn(List<Integer> values) {
            addCriterion("load_test_num in", values, "loadTestNum");
            return (Criteria) this;
        }

        public Criteria andLoadTestNumNotIn(List<Integer> values) {
            addCriterion("load_test_num not in", values, "loadTestNum");
            return (Criteria) this;
        }

        public Criteria andLoadTestNumBetween(Integer value1, Integer value2) {
            addCriterion("load_test_num between", value1, value2, "loadTestNum");
            return (Criteria) this;
        }

        public Criteria andLoadTestNumNotBetween(Integer value1, Integer value2) {
            addCriterion("load_test_num not between", value1, value2, "loadTestNum");
            return (Criteria) this;
        }

        public Criteria andApiDefinitionNumIsNull() {
            addCriterion("api_definition_num is null");
            return (Criteria) this;
        }

        public Criteria andApiDefinitionNumIsNotNull() {
            addCriterion("api_definition_num is not null");
            return (Criteria) this;
        }

        public Criteria andApiDefinitionNumEqualTo(Integer value) {
            addCriterion("api_definition_num =", value, "apiDefinitionNum");
            return (Criteria) this;
        }

        public Criteria andApiDefinitionNumNotEqualTo(Integer value) {
            addCriterion("api_definition_num <>", value, "apiDefinitionNum");
            return (Criteria) this;
        }

        public Criteria andApiDefinitionNumGreaterThan(Integer value) {
            addCriterion("api_definition_num >", value, "apiDefinitionNum");
            return (Criteria) this;
        }

        public Criteria andApiDefinitionNumGreaterThanOrEqualTo(Integer value) {
            addCriterion("api_definition_num >=", value, "apiDefinitionNum");
            return (Criteria) this;
        }

        public Criteria andApiDefinitionNumLessThan(Integer value) {
            addCriterion("api_definition_num <", value, "apiDefinitionNum");
            return (Criteria) this;
        }

        public Criteria andApiDefinitionNumLessThanOrEqualTo(Integer value) {
            addCriterion("api_definition_num <=", value, "apiDefinitionNum");
            return (Criteria) this;
        }

        public Criteria andApiDefinitionNumIn(List<Integer> values) {
            addCriterion("api_definition_num in", values, "apiDefinitionNum");
            return (Criteria) this;
        }

        public Criteria andApiDefinitionNumNotIn(List<Integer> values) {
            addCriterion("api_definition_num not in", values, "apiDefinitionNum");
            return (Criteria) this;
        }

        public Criteria andApiDefinitionNumBetween(Integer value1, Integer value2) {
            addCriterion("api_definition_num between", value1, value2, "apiDefinitionNum");
            return (Criteria) this;
        }

        public Criteria andApiDefinitionNumNotBetween(Integer value1, Integer value2) {
            addCriterion("api_definition_num not between", value1, value2, "apiDefinitionNum");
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

        public Criteria andTfsCollectionNameIsNull() {
            addCriterion("tfs_collection_name is null");
            return (Criteria) this;
        }

        public Criteria andTfsCollectionNameIsNotNull() {
            addCriterion("tfs_collection_name is not null");
            return (Criteria) this;
        }

        public Criteria andTfsCollectionNameEqualTo(String value) {
            addCriterion("tfs_collection_name =", value, "tfsCollectionName");
            return (Criteria) this;
        }

        public Criteria andTfsCollectionNameNotEqualTo(String value) {
            addCriterion("tfs_collection_name <>", value, "tfsCollectionName");
            return (Criteria) this;
        }

        public Criteria andTfsCollectionNameGreaterThan(String value) {
            addCriterion("tfs_collection_name >", value, "tfsCollectionName");
            return (Criteria) this;
        }

        public Criteria andTfsCollectionNameGreaterThanOrEqualTo(String value) {
            addCriterion("tfs_collection_name >=", value, "tfsCollectionName");
            return (Criteria) this;
        }

        public Criteria andTfsCollectionNameLessThan(String value) {
            addCriterion("tfs_collection_name <", value, "tfsCollectionName");
            return (Criteria) this;
        }

        public Criteria andTfsCollectionNameLessThanOrEqualTo(String value) {
            addCriterion("tfs_collection_name <=", value, "tfsCollectionName");
            return (Criteria) this;
        }

        public Criteria andTfsCollectionNameLike(String value) {
            addCriterion("tfs_collection_name like", value, "tfsCollectionName");
            return (Criteria) this;
        }

        public Criteria andTfsCollectionNameNotLike(String value) {
            addCriterion("tfs_collection_name not like", value, "tfsCollectionName");
            return (Criteria) this;
        }

        public Criteria andTfsCollectionNameIn(List<String> values) {
            addCriterion("tfs_collection_name in", values, "tfsCollectionName");
            return (Criteria) this;
        }

        public Criteria andTfsCollectionNameNotIn(List<String> values) {
            addCriterion("tfs_collection_name not in", values, "tfsCollectionName");
            return (Criteria) this;
        }

        public Criteria andTfsCollectionNameBetween(String value1, String value2) {
            addCriterion("tfs_collection_name between", value1, value2, "tfsCollectionName");
            return (Criteria) this;
        }

        public Criteria andTfsCollectionNameNotBetween(String value1, String value2) {
            addCriterion("tfs_collection_name not between", value1, value2, "tfsCollectionName");
            return (Criteria) this;
        }

        public Criteria andTfsProjectNameIsNull() {
            addCriterion("tfs_project_name is null");
            return (Criteria) this;
        }

        public Criteria andTfsProjectNameIsNotNull() {
            addCriterion("tfs_project_name is not null");
            return (Criteria) this;
        }

        public Criteria andTfsProjectNameEqualTo(String value) {
            addCriterion("tfs_project_name =", value, "tfsProjectName");
            return (Criteria) this;
        }

        public Criteria andTfsProjectNameNotEqualTo(String value) {
            addCriterion("tfs_project_name <>", value, "tfsProjectName");
            return (Criteria) this;
        }

        public Criteria andTfsProjectNameGreaterThan(String value) {
            addCriterion("tfs_project_name >", value, "tfsProjectName");
            return (Criteria) this;
        }

        public Criteria andTfsProjectNameGreaterThanOrEqualTo(String value) {
            addCriterion("tfs_project_name >=", value, "tfsProjectName");
            return (Criteria) this;
        }

        public Criteria andTfsProjectNameLessThan(String value) {
            addCriterion("tfs_project_name <", value, "tfsProjectName");
            return (Criteria) this;
        }

        public Criteria andTfsProjectNameLessThanOrEqualTo(String value) {
            addCriterion("tfs_project_name <=", value, "tfsProjectName");
            return (Criteria) this;
        }

        public Criteria andTfsProjectNameLike(String value) {
            addCriterion("tfs_project_name like", value, "tfsProjectName");
            return (Criteria) this;
        }

        public Criteria andTfsProjectNameNotLike(String value) {
            addCriterion("tfs_project_name not like", value, "tfsProjectName");
            return (Criteria) this;
        }

        public Criteria andTfsProjectNameIn(List<String> values) {
            addCriterion("tfs_project_name in", values, "tfsProjectName");
            return (Criteria) this;
        }

        public Criteria andTfsProjectNameNotIn(List<String> values) {
            addCriterion("tfs_project_name not in", values, "tfsProjectName");
            return (Criteria) this;
        }

        public Criteria andTfsProjectNameBetween(String value1, String value2) {
            addCriterion("tfs_project_name between", value1, value2, "tfsProjectName");
            return (Criteria) this;
        }

        public Criteria andTfsProjectNameNotBetween(String value1, String value2) {
            addCriterion("tfs_project_name not between", value1, value2, "tfsProjectName");
            return (Criteria) this;
        }

        public Criteria andCoverageRageIsNull() {
            addCriterion("coverage_rage is null");
            return (Criteria) this;
        }

        public Criteria andCoverageRageIsNotNull() {
            addCriterion("coverage_rage is not null");
            return (Criteria) this;
        }

        public Criteria andCoverageRageEqualTo(String value) {
            addCriterion("coverage_rage =", value, "coverageRage");
            return (Criteria) this;
        }

        public Criteria andCoverageRageNotEqualTo(String value) {
            addCriterion("coverage_rage <>", value, "coverageRage");
            return (Criteria) this;
        }

        public Criteria andCoverageRageGreaterThan(String value) {
            addCriterion("coverage_rage >", value, "coverageRage");
            return (Criteria) this;
        }

        public Criteria andCoverageRageGreaterThanOrEqualTo(String value) {
            addCriterion("coverage_rage >=", value, "coverageRage");
            return (Criteria) this;
        }

        public Criteria andCoverageRageLessThan(String value) {
            addCriterion("coverage_rage <", value, "coverageRage");
            return (Criteria) this;
        }

        public Criteria andCoverageRageLessThanOrEqualTo(String value) {
            addCriterion("coverage_rage <=", value, "coverageRage");
            return (Criteria) this;
        }

        public Criteria andCoverageRageLike(String value) {
            addCriterion("coverage_rage like", value, "coverageRage");
            return (Criteria) this;
        }

        public Criteria andCoverageRageNotLike(String value) {
            addCriterion("coverage_rage not like", value, "coverageRage");
            return (Criteria) this;
        }

        public Criteria andCoverageRageIn(List<String> values) {
            addCriterion("coverage_rage in", values, "coverageRage");
            return (Criteria) this;
        }

        public Criteria andCoverageRageNotIn(List<String> values) {
            addCriterion("coverage_rage not in", values, "coverageRage");
            return (Criteria) this;
        }

        public Criteria andCoverageRageBetween(String value1, String value2) {
            addCriterion("coverage_rage between", value1, value2, "coverageRage");
            return (Criteria) this;
        }

        public Criteria andCoverageRageNotBetween(String value1, String value2) {
            addCriterion("coverage_rage not between", value1, value2, "coverageRage");
            return (Criteria) this;
        }

        public Criteria andCoverageCountIsNull() {
            addCriterion("coverage_count is null");
            return (Criteria) this;
        }

        public Criteria andCoverageCountIsNotNull() {
            addCriterion("coverage_count is not null");
            return (Criteria) this;
        }

        public Criteria andCoverageCountEqualTo(String value) {
            addCriterion("coverage_count =", value, "coverageCount");
            return (Criteria) this;
        }

        public Criteria andCoverageCountNotEqualTo(String value) {
            addCriterion("coverage_count <>", value, "coverageCount");
            return (Criteria) this;
        }

        public Criteria andCoverageCountGreaterThan(String value) {
            addCriterion("coverage_count >", value, "coverageCount");
            return (Criteria) this;
        }

        public Criteria andCoverageCountGreaterThanOrEqualTo(String value) {
            addCriterion("coverage_count >=", value, "coverageCount");
            return (Criteria) this;
        }

        public Criteria andCoverageCountLessThan(String value) {
            addCriterion("coverage_count <", value, "coverageCount");
            return (Criteria) this;
        }

        public Criteria andCoverageCountLessThanOrEqualTo(String value) {
            addCriterion("coverage_count <=", value, "coverageCount");
            return (Criteria) this;
        }

        public Criteria andCoverageCountLike(String value) {
            addCriterion("coverage_count like", value, "coverageCount");
            return (Criteria) this;
        }

        public Criteria andCoverageCountNotLike(String value) {
            addCriterion("coverage_count not like", value, "coverageCount");
            return (Criteria) this;
        }

        public Criteria andCoverageCountIn(List<String> values) {
            addCriterion("coverage_count in", values, "coverageCount");
            return (Criteria) this;
        }

        public Criteria andCoverageCountNotIn(List<String> values) {
            addCriterion("coverage_count not in", values, "coverageCount");
            return (Criteria) this;
        }

        public Criteria andCoverageCountBetween(String value1, String value2) {
            addCriterion("coverage_count between", value1, value2, "coverageCount");
            return (Criteria) this;
        }

        public Criteria andCoverageCountNotBetween(String value1, String value2) {
            addCriterion("coverage_count not between", value1, value2, "coverageCount");
            return (Criteria) this;
        }

        public Criteria andUncoverageCountIsNull() {
            addCriterion("uncoverage_count is null");
            return (Criteria) this;
        }

        public Criteria andUncoverageCountIsNotNull() {
            addCriterion("uncoverage_count is not null");
            return (Criteria) this;
        }

        public Criteria andUncoverageCountEqualTo(String value) {
            addCriterion("uncoverage_count =", value, "uncoverageCount");
            return (Criteria) this;
        }

        public Criteria andUncoverageCountNotEqualTo(String value) {
            addCriterion("uncoverage_count <>", value, "uncoverageCount");
            return (Criteria) this;
        }

        public Criteria andUncoverageCountGreaterThan(String value) {
            addCriterion("uncoverage_count >", value, "uncoverageCount");
            return (Criteria) this;
        }

        public Criteria andUncoverageCountGreaterThanOrEqualTo(String value) {
            addCriterion("uncoverage_count >=", value, "uncoverageCount");
            return (Criteria) this;
        }

        public Criteria andUncoverageCountLessThan(String value) {
            addCriterion("uncoverage_count <", value, "uncoverageCount");
            return (Criteria) this;
        }

        public Criteria andUncoverageCountLessThanOrEqualTo(String value) {
            addCriterion("uncoverage_count <=", value, "uncoverageCount");
            return (Criteria) this;
        }

        public Criteria andUncoverageCountLike(String value) {
            addCriterion("uncoverage_count like", value, "uncoverageCount");
            return (Criteria) this;
        }

        public Criteria andUncoverageCountNotLike(String value) {
            addCriterion("uncoverage_count not like", value, "uncoverageCount");
            return (Criteria) this;
        }

        public Criteria andUncoverageCountIn(List<String> values) {
            addCriterion("uncoverage_count in", values, "uncoverageCount");
            return (Criteria) this;
        }

        public Criteria andUncoverageCountNotIn(List<String> values) {
            addCriterion("uncoverage_count not in", values, "uncoverageCount");
            return (Criteria) this;
        }

        public Criteria andUncoverageCountBetween(String value1, String value2) {
            addCriterion("uncoverage_count between", value1, value2, "uncoverageCount");
            return (Criteria) this;
        }

        public Criteria andUncoverageCountNotBetween(String value1, String value2) {
            addCriterion("uncoverage_count not between", value1, value2, "uncoverageCount");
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