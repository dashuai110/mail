package com.citc.reporting.dao.mapper.secondary;

import com.citc.reporting.dao.entity.StatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.TestkeshiAfterStatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.TestkeshiAfterStatisticsTestPlanApiCaseExecuteExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface TestkeshiAfterStatisticsTestPlanApiCaseExecuteMapper {
    long countByExample(TestkeshiAfterStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByExample(TestkeshiAfterStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(TestkeshiAfterStatisticsTestPlanApiCaseExecute record);

    int insertSelective(TestkeshiAfterStatisticsTestPlanApiCaseExecute record);

    List<TestkeshiAfterStatisticsTestPlanApiCaseExecute> selectByExample(TestkeshiAfterStatisticsTestPlanApiCaseExecuteExample example);

    TestkeshiAfterStatisticsTestPlanApiCaseExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") TestkeshiAfterStatisticsTestPlanApiCaseExecute record, @Param("example") TestkeshiAfterStatisticsTestPlanApiCaseExecuteExample example);

    int updateByExample(@Param("record") TestkeshiAfterStatisticsTestPlanApiCaseExecute record, @Param("example") TestkeshiAfterStatisticsTestPlanApiCaseExecuteExample example);

    int updateByPrimaryKeySelective(TestkeshiAfterStatisticsTestPlanApiCaseExecute record);

    int updateByPrimaryKey(TestkeshiAfterStatisticsTestPlanApiCaseExecute record);

    void batchInsertApiCaseExecute(@Param("testPlanApiCaseExecuteList") List<StatisticsTestPlanApiCaseExecute> testPlanApiCaseExecuteList);

    int batchDeleteStatistics(@Param("delList") List<StatisticsTestPlanApiCaseExecute> delList);

    void bathInsertStatisticsTestPlanApiCaseExecute(@Param("saveList") List<StatisticsTestPlanApiCaseExecute> saveList);

    List<StatisticsTestPlanApiCaseExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);

    List<StatisticsTestPlanApiCaseExecute> listApids(@Param("apiIds") List<String> apiIds);

}