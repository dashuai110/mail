package com.citc.reporting.dao.mapper.secondary;

import com.citc.reporting.dao.entity.FiveAfterStatisticsTestPlanExecute;
import com.citc.reporting.dao.entity.FiveAfterStatisticsTestPlanExecuteExample;
import java.util.List;

import com.citc.reporting.dao.entity.StatisticsTestPlanExecute;
import org.apache.ibatis.annotations.Param;

public interface FiveAfterStatisticsTestPlanExecuteMapper {
    long countByExample(FiveAfterStatisticsTestPlanExecuteExample example);

    int deleteByExample(FiveAfterStatisticsTestPlanExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(FiveAfterStatisticsTestPlanExecute record);

    int insertSelective(FiveAfterStatisticsTestPlanExecute record);

    List<FiveAfterStatisticsTestPlanExecute> selectByExample(FiveAfterStatisticsTestPlanExecuteExample example);

    FiveAfterStatisticsTestPlanExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") FiveAfterStatisticsTestPlanExecute record, @Param("example") FiveAfterStatisticsTestPlanExecuteExample example);

    int updateByExample(@Param("record") FiveAfterStatisticsTestPlanExecute record, @Param("example") FiveAfterStatisticsTestPlanExecuteExample example);

    int updateByPrimaryKeySelective(FiveAfterStatisticsTestPlanExecute record);

    int updateByPrimaryKey(FiveAfterStatisticsTestPlanExecute record);
    void bathInsertStatisticsTestPlanExecute(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList);

    int batchDeleteStatistics(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> StatisticsTestPlanExecuteList);
    List<StatisticsTestPlanExecute> selectByTime(@Param("projectIds")List<String> projectIds, @Param("startTime")Long startTime, @Param("endTime")Long endTime);
    List<StatisticsTestPlanExecute> listApids(@Param("apiIds")List<String> apiIds);
}