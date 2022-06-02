package com.citc.reporting.dao.mapper.secondary;

import com.citc.reporting.dao.entity.StatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.StatisticsTestPlanApiCaseExecuteExample;
import java.util.List;

import com.citc.reporting.dao.entity.StatisticsTestPlanExecute;
import org.apache.ibatis.annotations.Param;

public interface StatisticsTestPlanApiCaseExecuteMapper {
    long countByExample(StatisticsTestPlanApiCaseExecuteExample example);

    int deleteByExample(StatisticsTestPlanApiCaseExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(StatisticsTestPlanApiCaseExecute record);

    int insertSelective(StatisticsTestPlanApiCaseExecute record);

    List<StatisticsTestPlanApiCaseExecute> selectByExample(StatisticsTestPlanApiCaseExecuteExample example);

    StatisticsTestPlanApiCaseExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") StatisticsTestPlanApiCaseExecute record, @Param("example") StatisticsTestPlanApiCaseExecuteExample example);

    int updateByExample(@Param("record") StatisticsTestPlanApiCaseExecute record, @Param("example") StatisticsTestPlanApiCaseExecuteExample example);

    int updateByPrimaryKeySelective(StatisticsTestPlanApiCaseExecute record);

    int updateByPrimaryKey(StatisticsTestPlanApiCaseExecute record);

    void batchInsertApiCaseExecute(@Param("testPlanApiCaseExecuteList")List<StatisticsTestPlanApiCaseExecute> testPlanApiCaseExecuteList);

    int batchDeleteStatistics(@Param("delList") List<StatisticsTestPlanApiCaseExecute> delList);

    void bathInsertStatisticsTestPlanApiCaseExecute(@Param("saveList") List<StatisticsTestPlanApiCaseExecute> saveList);
    List<StatisticsTestPlanApiCaseExecute> selectByTime(@Param("projectIds")List<String> projectIds, @Param("startTime")Long startTime, @Param("endTime")Long endTime);

    List<StatisticsTestPlanApiCaseExecute> listApids(@Param("apiIds") List<String> apiIds);

}