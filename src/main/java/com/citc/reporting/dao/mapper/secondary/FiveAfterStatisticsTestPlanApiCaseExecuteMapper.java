package com.citc.reporting.dao.mapper.secondary;

import com.citc.reporting.dao.entity.FiveAfterStatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.FiveAfterStatisticsTestPlanApiCaseExecuteExample;
import java.util.List;

import com.citc.reporting.dao.entity.StatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.StatisticsTestPlanExecute;
import org.apache.ibatis.annotations.Param;

public interface FiveAfterStatisticsTestPlanApiCaseExecuteMapper {
    long countByExample(FiveAfterStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByExample(FiveAfterStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(FiveAfterStatisticsTestPlanApiCaseExecute record);

    int insertSelective(FiveAfterStatisticsTestPlanApiCaseExecute record);

    List<FiveAfterStatisticsTestPlanApiCaseExecute> selectByExample(FiveAfterStatisticsTestPlanApiCaseExecuteExample example);

    FiveAfterStatisticsTestPlanApiCaseExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") FiveAfterStatisticsTestPlanApiCaseExecute record, @Param("example") FiveAfterStatisticsTestPlanApiCaseExecuteExample example);

    int updateByExample(@Param("record") FiveAfterStatisticsTestPlanApiCaseExecute record, @Param("example") FiveAfterStatisticsTestPlanApiCaseExecuteExample example);

    int updateByPrimaryKeySelective(FiveAfterStatisticsTestPlanApiCaseExecute record);

    int updateByPrimaryKey(FiveAfterStatisticsTestPlanApiCaseExecute record);

    void batchInsertApiCaseExecute(@Param("testPlanApiCaseExecuteList")List<StatisticsTestPlanApiCaseExecute> testPlanApiCaseExecuteList);

    int batchDeleteStatistics(@Param("delList") List<StatisticsTestPlanApiCaseExecute> delList);

    void bathInsertStatisticsTestPlanApiCaseExecute(@Param("saveList") List<StatisticsTestPlanApiCaseExecute> saveList);
    List<StatisticsTestPlanApiCaseExecute> selectByTime(@Param("projectIds")List<String> projectIds, @Param("startTime")Long startTime, @Param("endTime")Long endTime);
    List<StatisticsTestPlanApiCaseExecute> listApids(@Param("apiIds")List<String> apiIds);

}