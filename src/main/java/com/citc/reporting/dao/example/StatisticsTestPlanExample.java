package com.citc.reporting.dao.example;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class StatisticsTestPlanExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    public StatisticsTestPlanExample() {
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

        public Criteria andTestPlanNameIsNull() {
            addCriterion("test_plan_name is null");
            return (Criteria) this;
        }

        public Criteria andTestPlanNameIsNotNull() {
            addCriterion("test_plan_name is not null");
            return (Criteria) this;
        }

        public Criteria andTestPlanNameEqualTo(String value) {
            addCriterion("test_plan_name =", value, "testPlanName");
            return (Criteria) this;
        }

        public Criteria andTestPlanNameNotEqualTo(String value) {
            addCriterion("test_plan_name <>", value, "testPlanName");
            return (Criteria) this;
        }

        public Criteria andTestPlanNameGreaterThan(String value) {
            addCriterion("test_plan_name >", value, "testPlanName");
            return (Criteria) this;
        }

        public Criteria andTestPlanNameGreaterThanOrEqualTo(String value) {
            addCriterion("test_plan_name >=", value, "testPlanName");
            return (Criteria) this;
        }

        public Criteria andTestPlanNameLessThan(String value) {
            addCriterion("test_plan_name <", value, "testPlanName");
            return (Criteria) this;
        }

        public Criteria andTestPlanNameLessThanOrEqualTo(String value) {
            addCriterion("test_plan_name <=", value, "testPlanName");
            return (Criteria) this;
        }

        public Criteria andTestPlanNameLike(String value) {
            addCriterion("test_plan_name like", value, "testPlanName");
            return (Criteria) this;
        }

        public Criteria andTestPlanNameNotLike(String value) {
            addCriterion("test_plan_name not like", value, "testPlanName");
            return (Criteria) this;
        }

        public Criteria andTestPlanNameIn(List<String> values) {
            addCriterion("test_plan_name in", values, "testPlanName");
            return (Criteria) this;
        }

        public Criteria andTestPlanNameNotIn(List<String> values) {
            addCriterion("test_plan_name not in", values, "testPlanName");
            return (Criteria) this;
        }

        public Criteria andTestPlanNameBetween(String value1, String value2) {
            addCriterion("test_plan_name between", value1, value2, "testPlanName");
            return (Criteria) this;
        }

        public Criteria andTestPlanNameNotBetween(String value1, String value2) {
            addCriterion("test_plan_name not between", value1, value2, "testPlanName");
            return (Criteria) this;
        }

        public Criteria andTestPlanReportNameIsNull() {
            addCriterion("test_plan_report_name is null");
            return (Criteria) this;
        }

        public Criteria andTestPlanReportNameIsNotNull() {
            addCriterion("test_plan_report_name is not null");
            return (Criteria) this;
        }

        public Criteria andTestPlanReportNameEqualTo(String value) {
            addCriterion("test_plan_report_name =", value, "testPlanReportName");
            return (Criteria) this;
        }

        public Criteria andTestPlanReportNameNotEqualTo(String value) {
            addCriterion("test_plan_report_name <>", value, "testPlanReportName");
            return (Criteria) this;
        }

        public Criteria andTestPlanReportNameGreaterThan(String value) {
            addCriterion("test_plan_report_name >", value, "testPlanReportName");
            return (Criteria) this;
        }

        public Criteria andTestPlanReportNameGreaterThanOrEqualTo(String value) {
            addCriterion("test_plan_report_name >=", value, "testPlanReportName");
            return (Criteria) this;
        }

        public Criteria andTestPlanReportNameLessThan(String value) {
            addCriterion("test_plan_report_name <", value, "testPlanReportName");
            return (Criteria) this;
        }

        public Criteria andTestPlanReportNameLessThanOrEqualTo(String value) {
            addCriterion("test_plan_report_name <=", value, "testPlanReportName");
            return (Criteria) this;
        }

        public Criteria andTestPlanReportNameLike(String value) {
            addCriterion("test_plan_report_name like", value, "testPlanReportName");
            return (Criteria) this;
        }

        public Criteria andTestPlanReportNameNotLike(String value) {
            addCriterion("test_plan_report_name not like", value, "testPlanReportName");
            return (Criteria) this;
        }

        public Criteria andTestPlanReportNameIn(List<String> values) {
            addCriterion("test_plan_report_name in", values, "testPlanReportName");
            return (Criteria) this;
        }

        public Criteria andTestPlanReportNameNotIn(List<String> values) {
            addCriterion("test_plan_report_name not in", values, "testPlanReportName");
            return (Criteria) this;
        }

        public Criteria andTestPlanReportNameBetween(String value1, String value2) {
            addCriterion("test_plan_report_name between", value1, value2, "testPlanReportName");
            return (Criteria) this;
        }

        public Criteria andTestPlanReportNameNotBetween(String value1, String value2) {
            addCriterion("test_plan_report_name not between", value1, value2, "testPlanReportName");
            return (Criteria) this;
        }

        public Criteria andTriggerModeIsNull() {
            addCriterion("trigger_mode is null");
            return (Criteria) this;
        }

        public Criteria andTriggerModeIsNotNull() {
            addCriterion("trigger_mode is not null");
            return (Criteria) this;
        }

        public Criteria andTriggerModeEqualTo(String value) {
            addCriterion("trigger_mode =", value, "triggerMode");
            return (Criteria) this;
        }

        public Criteria andTriggerModeNotEqualTo(String value) {
            addCriterion("trigger_mode <>", value, "triggerMode");
            return (Criteria) this;
        }

        public Criteria andTriggerModeGreaterThan(String value) {
            addCriterion("trigger_mode >", value, "triggerMode");
            return (Criteria) this;
        }

        public Criteria andTriggerModeGreaterThanOrEqualTo(String value) {
            addCriterion("trigger_mode >=", value, "triggerMode");
            return (Criteria) this;
        }

        public Criteria andTriggerModeLessThan(String value) {
            addCriterion("trigger_mode <", value, "triggerMode");
            return (Criteria) this;
        }

        public Criteria andTriggerModeLessThanOrEqualTo(String value) {
            addCriterion("trigger_mode <=", value, "triggerMode");
            return (Criteria) this;
        }

        public Criteria andTriggerModeLike(String value) {
            addCriterion("trigger_mode like", value, "triggerMode");
            return (Criteria) this;
        }

        public Criteria andTriggerModeNotLike(String value) {
            addCriterion("trigger_mode not like", value, "triggerMode");
            return (Criteria) this;
        }

        public Criteria andTriggerModeIn(List<String> values) {
            addCriterion("trigger_mode in", values, "triggerMode");
            return (Criteria) this;
        }

        public Criteria andTriggerModeNotIn(List<String> values) {
            addCriterion("trigger_mode not in", values, "triggerMode");
            return (Criteria) this;
        }

        public Criteria andTriggerModeBetween(String value1, String value2) {
            addCriterion("trigger_mode between", value1, value2, "triggerMode");
            return (Criteria) this;
        }

        public Criteria andTriggerModeNotBetween(String value1, String value2) {
            addCriterion("trigger_mode not between", value1, value2, "triggerMode");
            return (Criteria) this;
        }

        public Criteria andStartTimeIsNull() {
            addCriterion("start_time is null");
            return (Criteria) this;
        }

        public Criteria andStartTimeIsNotNull() {
            addCriterion("start_time is not null");
            return (Criteria) this;
        }

        public Criteria andStartTimeEqualTo(Date value) {
            addCriterion("start_time =", value, "startTime");
            return (Criteria) this;
        }

        public Criteria andStartTimeNotEqualTo(Date value) {
            addCriterion("start_time <>", value, "startTime");
            return (Criteria) this;
        }

        public Criteria andStartTimeGreaterThan(Date value) {
            addCriterion("start_time >", value, "startTime");
            return (Criteria) this;
        }

        public Criteria andStartTimeGreaterThanOrEqualTo(Date value) {
            addCriterion("start_time >=", value, "startTime");
            return (Criteria) this;
        }

        public Criteria andStartTimeLessThan(Date value) {
            addCriterion("start_time <", value, "startTime");
            return (Criteria) this;
        }

        public Criteria andStartTimeLessThanOrEqualTo(Date value) {
            addCriterion("start_time <=", value, "startTime");
            return (Criteria) this;
        }

        public Criteria andStartTimeIn(List<Date> values) {
            addCriterion("start_time in", values, "startTime");
            return (Criteria) this;
        }

        public Criteria andStartTimeNotIn(List<Date> values) {
            addCriterion("start_time not in", values, "startTime");
            return (Criteria) this;
        }

        public Criteria andStartTimeBetween(Date value1, Date value2) {
            addCriterion("start_time between", value1, value2, "startTime");
            return (Criteria) this;
        }

        public Criteria andStartTimeNotBetween(Date value1, Date value2) {
            addCriterion("start_time not between", value1, value2, "startTime");
            return (Criteria) this;
        }

        public Criteria andEndTimeIsNull() {
            addCriterion("end_time is null");
            return (Criteria) this;
        }

        public Criteria andEndTimeIsNotNull() {
            addCriterion("end_time is not null");
            return (Criteria) this;
        }

        public Criteria andEndTimeEqualTo(Date value) {
            addCriterion("end_time =", value, "endTime");
            return (Criteria) this;
        }

        public Criteria andEndTimeNotEqualTo(Date value) {
            addCriterion("end_time <>", value, "endTime");
            return (Criteria) this;
        }

        public Criteria andEndTimeGreaterThan(Date value) {
            addCriterion("end_time >", value, "endTime");
            return (Criteria) this;
        }

        public Criteria andEndTimeGreaterThanOrEqualTo(Date value) {
            addCriterion("end_time >=", value, "endTime");
            return (Criteria) this;
        }

        public Criteria andEndTimeLessThan(Date value) {
            addCriterion("end_time <", value, "endTime");
            return (Criteria) this;
        }

        public Criteria andEndTimeLessThanOrEqualTo(Date value) {
            addCriterion("end_time <=", value, "endTime");
            return (Criteria) this;
        }

        public Criteria andEndTimeIn(List<Date> values) {
            addCriterion("end_time in", values, "endTime");
            return (Criteria) this;
        }

        public Criteria andEndTimeNotIn(List<Date> values) {
            addCriterion("end_time not in", values, "endTime");
            return (Criteria) this;
        }

        public Criteria andEndTimeBetween(Date value1, Date value2) {
            addCriterion("end_time between", value1, value2, "endTime");
            return (Criteria) this;
        }

        public Criteria andEndTimeNotBetween(Date value1, Date value2) {
            addCriterion("end_time not between", value1, value2, "endTime");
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

        public Criteria andSuccessScenarioNumIsNull() {
            addCriterion("success_scenario_num is null");
            return (Criteria) this;
        }

        public Criteria andSuccessScenarioNumIsNotNull() {
            addCriterion("success_scenario_num is not null");
            return (Criteria) this;
        }

        public Criteria andSuccessScenarioNumEqualTo(Integer value) {
            addCriterion("success_scenario_num =", value, "successScenarioNum");
            return (Criteria) this;
        }

        public Criteria andSuccessScenarioNumNotEqualTo(Integer value) {
            addCriterion("success_scenario_num <>", value, "successScenarioNum");
            return (Criteria) this;
        }

        public Criteria andSuccessScenarioNumGreaterThan(Integer value) {
            addCriterion("success_scenario_num >", value, "successScenarioNum");
            return (Criteria) this;
        }

        public Criteria andSuccessScenarioNumGreaterThanOrEqualTo(Integer value) {
            addCriterion("success_scenario_num >=", value, "successScenarioNum");
            return (Criteria) this;
        }

        public Criteria andSuccessScenarioNumLessThan(Integer value) {
            addCriterion("success_scenario_num <", value, "successScenarioNum");
            return (Criteria) this;
        }

        public Criteria andSuccessScenarioNumLessThanOrEqualTo(Integer value) {
            addCriterion("success_scenario_num <=", value, "successScenarioNum");
            return (Criteria) this;
        }

        public Criteria andSuccessScenarioNumIn(List<Integer> values) {
            addCriterion("success_scenario_num in", values, "successScenarioNum");
            return (Criteria) this;
        }

        public Criteria andSuccessScenarioNumNotIn(List<Integer> values) {
            addCriterion("success_scenario_num not in", values, "successScenarioNum");
            return (Criteria) this;
        }

        public Criteria andSuccessScenarioNumBetween(Integer value1, Integer value2) {
            addCriterion("success_scenario_num between", value1, value2, "successScenarioNum");
            return (Criteria) this;
        }

        public Criteria andSuccessScenarioNumNotBetween(Integer value1, Integer value2) {
            addCriterion("success_scenario_num not between", value1, value2, "successScenarioNum");
            return (Criteria) this;
        }

        public Criteria andSuccessApiCaseNumIsNull() {
            addCriterion("success_api_case_num is null");
            return (Criteria) this;
        }

        public Criteria andSuccessApiCaseNumIsNotNull() {
            addCriterion("success_api_case_num is not null");
            return (Criteria) this;
        }

        public Criteria andSuccessApiCaseNumEqualTo(Integer value) {
            addCriterion("success_api_case_num =", value, "successApiCaseNum");
            return (Criteria) this;
        }

        public Criteria andSuccessApiCaseNumNotEqualTo(Integer value) {
            addCriterion("success_api_case_num <>", value, "successApiCaseNum");
            return (Criteria) this;
        }

        public Criteria andSuccessApiCaseNumGreaterThan(Integer value) {
            addCriterion("success_api_case_num >", value, "successApiCaseNum");
            return (Criteria) this;
        }

        public Criteria andSuccessApiCaseNumGreaterThanOrEqualTo(Integer value) {
            addCriterion("success_api_case_num >=", value, "successApiCaseNum");
            return (Criteria) this;
        }

        public Criteria andSuccessApiCaseNumLessThan(Integer value) {
            addCriterion("success_api_case_num <", value, "successApiCaseNum");
            return (Criteria) this;
        }

        public Criteria andSuccessApiCaseNumLessThanOrEqualTo(Integer value) {
            addCriterion("success_api_case_num <=", value, "successApiCaseNum");
            return (Criteria) this;
        }

        public Criteria andSuccessApiCaseNumIn(List<Integer> values) {
            addCriterion("success_api_case_num in", values, "successApiCaseNum");
            return (Criteria) this;
        }

        public Criteria andSuccessApiCaseNumNotIn(List<Integer> values) {
            addCriterion("success_api_case_num not in", values, "successApiCaseNum");
            return (Criteria) this;
        }

        public Criteria andSuccessApiCaseNumBetween(Integer value1, Integer value2) {
            addCriterion("success_api_case_num between", value1, value2, "successApiCaseNum");
            return (Criteria) this;
        }

        public Criteria andSuccessApiCaseNumNotBetween(Integer value1, Integer value2) {
            addCriterion("success_api_case_num not between", value1, value2, "successApiCaseNum");
            return (Criteria) this;
        }

        public Criteria andSuccessTestCaseNumIsNull() {
            addCriterion("success_test_case_num is null");
            return (Criteria) this;
        }

        public Criteria andSuccessTestCaseNumIsNotNull() {
            addCriterion("success_test_case_num is not null");
            return (Criteria) this;
        }

        public Criteria andSuccessTestCaseNumEqualTo(Integer value) {
            addCriterion("success_test_case_num =", value, "successTestCaseNum");
            return (Criteria) this;
        }

        public Criteria andSuccessTestCaseNumNotEqualTo(Integer value) {
            addCriterion("success_test_case_num <>", value, "successTestCaseNum");
            return (Criteria) this;
        }

        public Criteria andSuccessTestCaseNumGreaterThan(Integer value) {
            addCriterion("success_test_case_num >", value, "successTestCaseNum");
            return (Criteria) this;
        }

        public Criteria andSuccessTestCaseNumGreaterThanOrEqualTo(Integer value) {
            addCriterion("success_test_case_num >=", value, "successTestCaseNum");
            return (Criteria) this;
        }

        public Criteria andSuccessTestCaseNumLessThan(Integer value) {
            addCriterion("success_test_case_num <", value, "successTestCaseNum");
            return (Criteria) this;
        }

        public Criteria andSuccessTestCaseNumLessThanOrEqualTo(Integer value) {
            addCriterion("success_test_case_num <=", value, "successTestCaseNum");
            return (Criteria) this;
        }

        public Criteria andSuccessTestCaseNumIn(List<Integer> values) {
            addCriterion("success_test_case_num in", values, "successTestCaseNum");
            return (Criteria) this;
        }

        public Criteria andSuccessTestCaseNumNotIn(List<Integer> values) {
            addCriterion("success_test_case_num not in", values, "successTestCaseNum");
            return (Criteria) this;
        }

        public Criteria andSuccessTestCaseNumBetween(Integer value1, Integer value2) {
            addCriterion("success_test_case_num between", value1, value2, "successTestCaseNum");
            return (Criteria) this;
        }

        public Criteria andSuccessTestCaseNumNotBetween(Integer value1, Integer value2) {
            addCriterion("success_test_case_num not between", value1, value2, "successTestCaseNum");
            return (Criteria) this;
        }

        public Criteria andSuccessLoadTestNumIsNull() {
            addCriterion("success_load_test_num is null");
            return (Criteria) this;
        }

        public Criteria andSuccessLoadTestNumIsNotNull() {
            addCriterion("success_load_test_num is not null");
            return (Criteria) this;
        }

        public Criteria andSuccessLoadTestNumEqualTo(Integer value) {
            addCriterion("success_load_test_num =", value, "successLoadTestNum");
            return (Criteria) this;
        }

        public Criteria andSuccessLoadTestNumNotEqualTo(Integer value) {
            addCriterion("success_load_test_num <>", value, "successLoadTestNum");
            return (Criteria) this;
        }

        public Criteria andSuccessLoadTestNumGreaterThan(Integer value) {
            addCriterion("success_load_test_num >", value, "successLoadTestNum");
            return (Criteria) this;
        }

        public Criteria andSuccessLoadTestNumGreaterThanOrEqualTo(Integer value) {
            addCriterion("success_load_test_num >=", value, "successLoadTestNum");
            return (Criteria) this;
        }

        public Criteria andSuccessLoadTestNumLessThan(Integer value) {
            addCriterion("success_load_test_num <", value, "successLoadTestNum");
            return (Criteria) this;
        }

        public Criteria andSuccessLoadTestNumLessThanOrEqualTo(Integer value) {
            addCriterion("success_load_test_num <=", value, "successLoadTestNum");
            return (Criteria) this;
        }

        public Criteria andSuccessLoadTestNumIn(List<Integer> values) {
            addCriterion("success_load_test_num in", values, "successLoadTestNum");
            return (Criteria) this;
        }

        public Criteria andSuccessLoadTestNumNotIn(List<Integer> values) {
            addCriterion("success_load_test_num not in", values, "successLoadTestNum");
            return (Criteria) this;
        }

        public Criteria andSuccessLoadTestNumBetween(Integer value1, Integer value2) {
            addCriterion("success_load_test_num between", value1, value2, "successLoadTestNum");
            return (Criteria) this;
        }

        public Criteria andSuccessLoadTestNumNotBetween(Integer value1, Integer value2) {
            addCriterion("success_load_test_num not between", value1, value2, "successLoadTestNum");
            return (Criteria) this;
        }

        public Criteria andFailureScenarioNumIsNull() {
            addCriterion("failure_scenario_num is null");
            return (Criteria) this;
        }

        public Criteria andFailureScenarioNumIsNotNull() {
            addCriterion("failure_scenario_num is not null");
            return (Criteria) this;
        }

        public Criteria andFailureScenarioNumEqualTo(Integer value) {
            addCriterion("failure_scenario_num =", value, "failureScenarioNum");
            return (Criteria) this;
        }

        public Criteria andFailureScenarioNumNotEqualTo(Integer value) {
            addCriterion("failure_scenario_num <>", value, "failureScenarioNum");
            return (Criteria) this;
        }

        public Criteria andFailureScenarioNumGreaterThan(Integer value) {
            addCriterion("failure_scenario_num >", value, "failureScenarioNum");
            return (Criteria) this;
        }

        public Criteria andFailureScenarioNumGreaterThanOrEqualTo(Integer value) {
            addCriterion("failure_scenario_num >=", value, "failureScenarioNum");
            return (Criteria) this;
        }

        public Criteria andFailureScenarioNumLessThan(Integer value) {
            addCriterion("failure_scenario_num <", value, "failureScenarioNum");
            return (Criteria) this;
        }

        public Criteria andFailureScenarioNumLessThanOrEqualTo(Integer value) {
            addCriterion("failure_scenario_num <=", value, "failureScenarioNum");
            return (Criteria) this;
        }

        public Criteria andFailureScenarioNumIn(List<Integer> values) {
            addCriterion("failure_scenario_num in", values, "failureScenarioNum");
            return (Criteria) this;
        }

        public Criteria andFailureScenarioNumNotIn(List<Integer> values) {
            addCriterion("failure_scenario_num not in", values, "failureScenarioNum");
            return (Criteria) this;
        }

        public Criteria andFailureScenarioNumBetween(Integer value1, Integer value2) {
            addCriterion("failure_scenario_num between", value1, value2, "failureScenarioNum");
            return (Criteria) this;
        }

        public Criteria andFailureScenarioNumNotBetween(Integer value1, Integer value2) {
            addCriterion("failure_scenario_num not between", value1, value2, "failureScenarioNum");
            return (Criteria) this;
        }

        public Criteria andFailureApiCaseNumIsNull() {
            addCriterion("failure_api_case_num is null");
            return (Criteria) this;
        }

        public Criteria andFailureApiCaseNumIsNotNull() {
            addCriterion("failure_api_case_num is not null");
            return (Criteria) this;
        }

        public Criteria andFailureApiCaseNumEqualTo(Integer value) {
            addCriterion("failure_api_case_num =", value, "failureApiCaseNum");
            return (Criteria) this;
        }

        public Criteria andFailureApiCaseNumNotEqualTo(Integer value) {
            addCriterion("failure_api_case_num <>", value, "failureApiCaseNum");
            return (Criteria) this;
        }

        public Criteria andFailureApiCaseNumGreaterThan(Integer value) {
            addCriterion("failure_api_case_num >", value, "failureApiCaseNum");
            return (Criteria) this;
        }

        public Criteria andFailureApiCaseNumGreaterThanOrEqualTo(Integer value) {
            addCriterion("failure_api_case_num >=", value, "failureApiCaseNum");
            return (Criteria) this;
        }

        public Criteria andFailureApiCaseNumLessThan(Integer value) {
            addCriterion("failure_api_case_num <", value, "failureApiCaseNum");
            return (Criteria) this;
        }

        public Criteria andFailureApiCaseNumLessThanOrEqualTo(Integer value) {
            addCriterion("failure_api_case_num <=", value, "failureApiCaseNum");
            return (Criteria) this;
        }

        public Criteria andFailureApiCaseNumIn(List<Integer> values) {
            addCriterion("failure_api_case_num in", values, "failureApiCaseNum");
            return (Criteria) this;
        }

        public Criteria andFailureApiCaseNumNotIn(List<Integer> values) {
            addCriterion("failure_api_case_num not in", values, "failureApiCaseNum");
            return (Criteria) this;
        }

        public Criteria andFailureApiCaseNumBetween(Integer value1, Integer value2) {
            addCriterion("failure_api_case_num between", value1, value2, "failureApiCaseNum");
            return (Criteria) this;
        }

        public Criteria andFailureApiCaseNumNotBetween(Integer value1, Integer value2) {
            addCriterion("failure_api_case_num not between", value1, value2, "failureApiCaseNum");
            return (Criteria) this;
        }

        public Criteria andFailureTestCaseNumIsNull() {
            addCriterion("failure_test_case_num is null");
            return (Criteria) this;
        }

        public Criteria andFailureTestCaseNumIsNotNull() {
            addCriterion("failure_test_case_num is not null");
            return (Criteria) this;
        }

        public Criteria andFailureTestCaseNumEqualTo(Integer value) {
            addCriterion("failure_test_case_num =", value, "failureTestCaseNum");
            return (Criteria) this;
        }

        public Criteria andFailureTestCaseNumNotEqualTo(Integer value) {
            addCriterion("failure_test_case_num <>", value, "failureTestCaseNum");
            return (Criteria) this;
        }

        public Criteria andFailureTestCaseNumGreaterThan(Integer value) {
            addCriterion("failure_test_case_num >", value, "failureTestCaseNum");
            return (Criteria) this;
        }

        public Criteria andFailureTestCaseNumGreaterThanOrEqualTo(Integer value) {
            addCriterion("failure_test_case_num >=", value, "failureTestCaseNum");
            return (Criteria) this;
        }

        public Criteria andFailureTestCaseNumLessThan(Integer value) {
            addCriterion("failure_test_case_num <", value, "failureTestCaseNum");
            return (Criteria) this;
        }

        public Criteria andFailureTestCaseNumLessThanOrEqualTo(Integer value) {
            addCriterion("failure_test_case_num <=", value, "failureTestCaseNum");
            return (Criteria) this;
        }

        public Criteria andFailureTestCaseNumIn(List<Integer> values) {
            addCriterion("failure_test_case_num in", values, "failureTestCaseNum");
            return (Criteria) this;
        }

        public Criteria andFailureTestCaseNumNotIn(List<Integer> values) {
            addCriterion("failure_test_case_num not in", values, "failureTestCaseNum");
            return (Criteria) this;
        }

        public Criteria andFailureTestCaseNumBetween(Integer value1, Integer value2) {
            addCriterion("failure_test_case_num between", value1, value2, "failureTestCaseNum");
            return (Criteria) this;
        }

        public Criteria andFailureTestCaseNumNotBetween(Integer value1, Integer value2) {
            addCriterion("failure_test_case_num not between", value1, value2, "failureTestCaseNum");
            return (Criteria) this;
        }

        public Criteria andFailureLoadTestNumIsNull() {
            addCriterion("failure_load_test_num is null");
            return (Criteria) this;
        }

        public Criteria andFailureLoadTestNumIsNotNull() {
            addCriterion("failure_load_test_num is not null");
            return (Criteria) this;
        }

        public Criteria andFailureLoadTestNumEqualTo(Integer value) {
            addCriterion("failure_load_test_num =", value, "failureLoadTestNum");
            return (Criteria) this;
        }

        public Criteria andFailureLoadTestNumNotEqualTo(Integer value) {
            addCriterion("failure_load_test_num <>", value, "failureLoadTestNum");
            return (Criteria) this;
        }

        public Criteria andFailureLoadTestNumGreaterThan(Integer value) {
            addCriterion("failure_load_test_num >", value, "failureLoadTestNum");
            return (Criteria) this;
        }

        public Criteria andFailureLoadTestNumGreaterThanOrEqualTo(Integer value) {
            addCriterion("failure_load_test_num >=", value, "failureLoadTestNum");
            return (Criteria) this;
        }

        public Criteria andFailureLoadTestNumLessThan(Integer value) {
            addCriterion("failure_load_test_num <", value, "failureLoadTestNum");
            return (Criteria) this;
        }

        public Criteria andFailureLoadTestNumLessThanOrEqualTo(Integer value) {
            addCriterion("failure_load_test_num <=", value, "failureLoadTestNum");
            return (Criteria) this;
        }

        public Criteria andFailureLoadTestNumIn(List<Integer> values) {
            addCriterion("failure_load_test_num in", values, "failureLoadTestNum");
            return (Criteria) this;
        }

        public Criteria andFailureLoadTestNumNotIn(List<Integer> values) {
            addCriterion("failure_load_test_num not in", values, "failureLoadTestNum");
            return (Criteria) this;
        }

        public Criteria andFailureLoadTestNumBetween(Integer value1, Integer value2) {
            addCriterion("failure_load_test_num between", value1, value2, "failureLoadTestNum");
            return (Criteria) this;
        }

        public Criteria andFailureLoadTestNumNotBetween(Integer value1, Integer value2) {
            addCriterion("failure_load_test_num not between", value1, value2, "failureLoadTestNum");
            return (Criteria) this;
        }

        public Criteria andSuccessScenarioRateIsNull() {
            addCriterion("success_scenario_rate is null");
            return (Criteria) this;
        }

        public Criteria andSuccessScenarioRateIsNotNull() {
            addCriterion("success_scenario_rate is not null");
            return (Criteria) this;
        }

        public Criteria andSuccessScenarioRateEqualTo(Float value) {
            addCriterion("success_scenario_rate =", value, "successScenarioRate");
            return (Criteria) this;
        }

        public Criteria andSuccessScenarioRateNotEqualTo(Float value) {
            addCriterion("success_scenario_rate <>", value, "successScenarioRate");
            return (Criteria) this;
        }

        public Criteria andSuccessScenarioRateGreaterThan(Float value) {
            addCriterion("success_scenario_rate >", value, "successScenarioRate");
            return (Criteria) this;
        }

        public Criteria andSuccessScenarioRateGreaterThanOrEqualTo(Float value) {
            addCriterion("success_scenario_rate >=", value, "successScenarioRate");
            return (Criteria) this;
        }

        public Criteria andSuccessScenarioRateLessThan(Float value) {
            addCriterion("success_scenario_rate <", value, "successScenarioRate");
            return (Criteria) this;
        }

        public Criteria andSuccessScenarioRateLessThanOrEqualTo(Float value) {
            addCriterion("success_scenario_rate <=", value, "successScenarioRate");
            return (Criteria) this;
        }

        public Criteria andSuccessScenarioRateIn(List<Float> values) {
            addCriterion("success_scenario_rate in", values, "successScenarioRate");
            return (Criteria) this;
        }

        public Criteria andSuccessScenarioRateNotIn(List<Float> values) {
            addCriterion("success_scenario_rate not in", values, "successScenarioRate");
            return (Criteria) this;
        }

        public Criteria andSuccessScenarioRateBetween(Float value1, Float value2) {
            addCriterion("success_scenario_rate between", value1, value2, "successScenarioRate");
            return (Criteria) this;
        }

        public Criteria andSuccessScenarioRateNotBetween(Float value1, Float value2) {
            addCriterion("success_scenario_rate not between", value1, value2, "successScenarioRate");
            return (Criteria) this;
        }

        public Criteria andSuccessApiCaseRateIsNull() {
            addCriterion("success_api_case_rate is null");
            return (Criteria) this;
        }

        public Criteria andSuccessApiCaseRateIsNotNull() {
            addCriterion("success_api_case_rate is not null");
            return (Criteria) this;
        }

        public Criteria andSuccessApiCaseRateEqualTo(Float value) {
            addCriterion("success_api_case_rate =", value, "successApiCaseRate");
            return (Criteria) this;
        }

        public Criteria andSuccessApiCaseRateNotEqualTo(Float value) {
            addCriterion("success_api_case_rate <>", value, "successApiCaseRate");
            return (Criteria) this;
        }

        public Criteria andSuccessApiCaseRateGreaterThan(Float value) {
            addCriterion("success_api_case_rate >", value, "successApiCaseRate");
            return (Criteria) this;
        }

        public Criteria andSuccessApiCaseRateGreaterThanOrEqualTo(Float value) {
            addCriterion("success_api_case_rate >=", value, "successApiCaseRate");
            return (Criteria) this;
        }

        public Criteria andSuccessApiCaseRateLessThan(Float value) {
            addCriterion("success_api_case_rate <", value, "successApiCaseRate");
            return (Criteria) this;
        }

        public Criteria andSuccessApiCaseRateLessThanOrEqualTo(Float value) {
            addCriterion("success_api_case_rate <=", value, "successApiCaseRate");
            return (Criteria) this;
        }

        public Criteria andSuccessApiCaseRateIn(List<Float> values) {
            addCriterion("success_api_case_rate in", values, "successApiCaseRate");
            return (Criteria) this;
        }

        public Criteria andSuccessApiCaseRateNotIn(List<Float> values) {
            addCriterion("success_api_case_rate not in", values, "successApiCaseRate");
            return (Criteria) this;
        }

        public Criteria andSuccessApiCaseRateBetween(Float value1, Float value2) {
            addCriterion("success_api_case_rate between", value1, value2, "successApiCaseRate");
            return (Criteria) this;
        }

        public Criteria andSuccessApiCaseRateNotBetween(Float value1, Float value2) {
            addCriterion("success_api_case_rate not between", value1, value2, "successApiCaseRate");
            return (Criteria) this;
        }

        public Criteria andSuccessTestCaseRateIsNull() {
            addCriterion("success_test_case_rate is null");
            return (Criteria) this;
        }

        public Criteria andSuccessTestCaseRateIsNotNull() {
            addCriterion("success_test_case_rate is not null");
            return (Criteria) this;
        }

        public Criteria andSuccessTestCaseRateEqualTo(Float value) {
            addCriterion("success_test_case_rate =", value, "successTestCaseRate");
            return (Criteria) this;
        }

        public Criteria andSuccessTestCaseRateNotEqualTo(Float value) {
            addCriterion("success_test_case_rate <>", value, "successTestCaseRate");
            return (Criteria) this;
        }

        public Criteria andSuccessTestCaseRateGreaterThan(Float value) {
            addCriterion("success_test_case_rate >", value, "successTestCaseRate");
            return (Criteria) this;
        }

        public Criteria andSuccessTestCaseRateGreaterThanOrEqualTo(Float value) {
            addCriterion("success_test_case_rate >=", value, "successTestCaseRate");
            return (Criteria) this;
        }

        public Criteria andSuccessTestCaseRateLessThan(Float value) {
            addCriterion("success_test_case_rate <", value, "successTestCaseRate");
            return (Criteria) this;
        }

        public Criteria andSuccessTestCaseRateLessThanOrEqualTo(Float value) {
            addCriterion("success_test_case_rate <=", value, "successTestCaseRate");
            return (Criteria) this;
        }

        public Criteria andSuccessTestCaseRateIn(List<Float> values) {
            addCriterion("success_test_case_rate in", values, "successTestCaseRate");
            return (Criteria) this;
        }

        public Criteria andSuccessTestCaseRateNotIn(List<Float> values) {
            addCriterion("success_test_case_rate not in", values, "successTestCaseRate");
            return (Criteria) this;
        }

        public Criteria andSuccessTestCaseRateBetween(Float value1, Float value2) {
            addCriterion("success_test_case_rate between", value1, value2, "successTestCaseRate");
            return (Criteria) this;
        }

        public Criteria andSuccessTestCaseRateNotBetween(Float value1, Float value2) {
            addCriterion("success_test_case_rate not between", value1, value2, "successTestCaseRate");
            return (Criteria) this;
        }

        public Criteria andSuccessLoadTestRateIsNull() {
            addCriterion("success_load_test_rate is null");
            return (Criteria) this;
        }

        public Criteria andSuccessLoadTestRateIsNotNull() {
            addCriterion("success_load_test_rate is not null");
            return (Criteria) this;
        }

        public Criteria andSuccessLoadTestRateEqualTo(Float value) {
            addCriterion("success_load_test_rate =", value, "successLoadTestRate");
            return (Criteria) this;
        }

        public Criteria andSuccessLoadTestRateNotEqualTo(Float value) {
            addCriterion("success_load_test_rate <>", value, "successLoadTestRate");
            return (Criteria) this;
        }

        public Criteria andSuccessLoadTestRateGreaterThan(Float value) {
            addCriterion("success_load_test_rate >", value, "successLoadTestRate");
            return (Criteria) this;
        }

        public Criteria andSuccessLoadTestRateGreaterThanOrEqualTo(Float value) {
            addCriterion("success_load_test_rate >=", value, "successLoadTestRate");
            return (Criteria) this;
        }

        public Criteria andSuccessLoadTestRateLessThan(Float value) {
            addCriterion("success_load_test_rate <", value, "successLoadTestRate");
            return (Criteria) this;
        }

        public Criteria andSuccessLoadTestRateLessThanOrEqualTo(Float value) {
            addCriterion("success_load_test_rate <=", value, "successLoadTestRate");
            return (Criteria) this;
        }

        public Criteria andSuccessLoadTestRateIn(List<Float> values) {
            addCriterion("success_load_test_rate in", values, "successLoadTestRate");
            return (Criteria) this;
        }

        public Criteria andSuccessLoadTestRateNotIn(List<Float> values) {
            addCriterion("success_load_test_rate not in", values, "successLoadTestRate");
            return (Criteria) this;
        }

        public Criteria andSuccessLoadTestRateBetween(Float value1, Float value2) {
            addCriterion("success_load_test_rate between", value1, value2, "successLoadTestRate");
            return (Criteria) this;
        }

        public Criteria andSuccessLoadTestRateNotBetween(Float value1, Float value2) {
            addCriterion("success_load_test_rate not between", value1, value2, "successLoadTestRate");
            return (Criteria) this;
        }

        public Criteria andSkipTestCaseNumIsNull() {
            addCriterion("skip_test_case_num is null");
            return (Criteria) this;
        }

        public Criteria andSkipTestCaseNumIsNotNull() {
            addCriterion("skip_test_case_num is not null");
            return (Criteria) this;
        }

        public Criteria andSkipTestCaseNumEqualTo(Integer value) {
            addCriterion("skip_test_case_num =", value, "skipTestCaseNum");
            return (Criteria) this;
        }

        public Criteria andSkipTestCaseNumNotEqualTo(Integer value) {
            addCriterion("skip_test_case_num <>", value, "skipTestCaseNum");
            return (Criteria) this;
        }

        public Criteria andSkipTestCaseNumGreaterThan(Integer value) {
            addCriterion("skip_test_case_num >", value, "skipTestCaseNum");
            return (Criteria) this;
        }

        public Criteria andSkipTestCaseNumGreaterThanOrEqualTo(Integer value) {
            addCriterion("skip_test_case_num >=", value, "skipTestCaseNum");
            return (Criteria) this;
        }

        public Criteria andSkipTestCaseNumLessThan(Integer value) {
            addCriterion("skip_test_case_num <", value, "skipTestCaseNum");
            return (Criteria) this;
        }

        public Criteria andSkipTestCaseNumLessThanOrEqualTo(Integer value) {
            addCriterion("skip_test_case_num <=", value, "skipTestCaseNum");
            return (Criteria) this;
        }

        public Criteria andSkipTestCaseNumIn(List<Integer> values) {
            addCriterion("skip_test_case_num in", values, "skipTestCaseNum");
            return (Criteria) this;
        }

        public Criteria andSkipTestCaseNumNotIn(List<Integer> values) {
            addCriterion("skip_test_case_num not in", values, "skipTestCaseNum");
            return (Criteria) this;
        }

        public Criteria andSkipTestCaseNumBetween(Integer value1, Integer value2) {
            addCriterion("skip_test_case_num between", value1, value2, "skipTestCaseNum");
            return (Criteria) this;
        }

        public Criteria andSkipTestCaseNumNotBetween(Integer value1, Integer value2) {
            addCriterion("skip_test_case_num not between", value1, value2, "skipTestCaseNum");
            return (Criteria) this;
        }

        public Criteria andIssuesNumIsNull() {
            addCriterion("issues_num is null");
            return (Criteria) this;
        }

        public Criteria andIssuesNumIsNotNull() {
            addCriterion("issues_num is not null");
            return (Criteria) this;
        }

        public Criteria andIssuesNumEqualTo(Integer value) {
            addCriterion("issues_num =", value, "issuesNum");
            return (Criteria) this;
        }

        public Criteria andIssuesNumNotEqualTo(Integer value) {
            addCriterion("issues_num <>", value, "issuesNum");
            return (Criteria) this;
        }

        public Criteria andIssuesNumGreaterThan(Integer value) {
            addCriterion("issues_num >", value, "issuesNum");
            return (Criteria) this;
        }

        public Criteria andIssuesNumGreaterThanOrEqualTo(Integer value) {
            addCriterion("issues_num >=", value, "issuesNum");
            return (Criteria) this;
        }

        public Criteria andIssuesNumLessThan(Integer value) {
            addCriterion("issues_num <", value, "issuesNum");
            return (Criteria) this;
        }

        public Criteria andIssuesNumLessThanOrEqualTo(Integer value) {
            addCriterion("issues_num <=", value, "issuesNum");
            return (Criteria) this;
        }

        public Criteria andIssuesNumIn(List<Integer> values) {
            addCriterion("issues_num in", values, "issuesNum");
            return (Criteria) this;
        }

        public Criteria andIssuesNumNotIn(List<Integer> values) {
            addCriterion("issues_num not in", values, "issuesNum");
            return (Criteria) this;
        }

        public Criteria andIssuesNumBetween(Integer value1, Integer value2) {
            addCriterion("issues_num between", value1, value2, "issuesNum");
            return (Criteria) this;
        }

        public Criteria andIssuesNumNotBetween(Integer value1, Integer value2) {
            addCriterion("issues_num not between", value1, value2, "issuesNum");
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