package com.citc.reporting.dao.mapper.secondary;

import com.citc.reporting.dao.entity.*;

import java.util.List;

import org.apache.ibatis.annotations.Param;

public interface StatisticsTestPlanExecuteMapper {
    long countByExample(StatisticsTestPlanExecuteExample example);

    int deleteByExample(StatisticsTestPlanExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(StatisticsTestPlanExecute record);

    int insertSelective(StatisticsTestPlanExecute record);

    List<StatisticsTestPlanExecute> selectByExample(StatisticsTestPlanExecuteExample example);

    StatisticsTestPlanExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") StatisticsTestPlanExecute record, @Param("example") StatisticsTestPlanExecuteExample example);

    int updateByExample(@Param("record") StatisticsTestPlanExecute record, @Param("example") StatisticsTestPlanExecuteExample example);

    int updateByPrimaryKeySelective(StatisticsTestPlanExecute record);

    int updateByPrimaryKey(StatisticsTestPlanExecute record);

    void bathInsertStatisticsTestPlanExecute(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList);

    int batchDeleteStatistics(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> StatisticsTestPlanExecuteList);
    List<StatisticsTestPlanExecute> selectByTime(@Param("projectIds")List<String> projectIds, @Param("startTime")Long startTime, @Param("endTime")Long endTime);
    List<StatisticsTestPlanExecute> listApids(@Param("apiIds")List<String> apiIds);
}