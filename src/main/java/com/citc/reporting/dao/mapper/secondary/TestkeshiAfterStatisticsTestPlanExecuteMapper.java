package com.citc.reporting.dao.mapper.secondary;

import com.citc.reporting.dao.entity.StatisticsTestPlanExecute;
import com.citc.reporting.dao.entity.TestkeshiAfterStatisticsTestPlanExecute;
import com.citc.reporting.dao.entity.TestkeshiAfterStatisticsTestPlanExecuteExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface TestkeshiAfterStatisticsTestPlanExecuteMapper {
    long countByExample(TestkeshiAfterStatisticsTestPlanExecuteExample example);

    int deleteByExample(TestkeshiAfterStatisticsTestPlanExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(TestkeshiAfterStatisticsTestPlanExecute record);

    int insertSelective(TestkeshiAfterStatisticsTestPlanExecute record);

    List<TestkeshiAfterStatisticsTestPlanExecute> selectByExample(TestkeshiAfterStatisticsTestPlanExecuteExample example);

    TestkeshiAfterStatisticsTestPlanExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") TestkeshiAfterStatisticsTestPlanExecute record, @Param("example") TestkeshiAfterStatisticsTestPlanExecuteExample example);

    int updateByExample(@Param("record") TestkeshiAfterStatisticsTestPlanExecute record, @Param("example") TestkeshiAfterStatisticsTestPlanExecuteExample example);

    int updateByPrimaryKeySelective(TestkeshiAfterStatisticsTestPlanExecute record);

    int updateByPrimaryKey(TestkeshiAfterStatisticsTestPlanExecute record);


    void bathInsertStatisticsTestPlanExecute(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList);

    int batchDeleteStatistics(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> StatisticsTestPlanExecuteList);

    List<StatisticsTestPlanExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);

    List<StatisticsTestPlanExecute> listApids(@Param("apiIds") List<String> apiIds);
}