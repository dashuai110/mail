package com.citc.reporting.dao.mapper.secondary.ext;

import com.citc.reporting.dao.entity.FiveAfterStatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.StatisticsTestPlanApiCaseExecute;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface FiveAfterStatisticsTestPlanApiCaseExecuteMapperExt {


    int deleteByPrimaryKey(String id);

    int insert(FiveAfterStatisticsTestPlanApiCaseExecute record);

    int insertSelective(FiveAfterStatisticsTestPlanApiCaseExecute record);


    FiveAfterStatisticsTestPlanApiCaseExecute selectByPrimaryKey(String id);

    int updateByPrimaryKeySelective(FiveAfterStatisticsTestPlanApiCaseExecute record);

    int updateByPrimaryKey(FiveAfterStatisticsTestPlanApiCaseExecute record);

    void batchInsertApiCaseExecute(@Param("testPlanApiCaseExecuteList") List<StatisticsTestPlanApiCaseExecute> testPlanApiCaseExecuteList);

    int batchDeleteStatistics(@Param("delList") List<StatisticsTestPlanApiCaseExecute> delList);

    void bathInsertStatisticsTestPlanApiCaseExecute(@Param("saveList") List<StatisticsTestPlanApiCaseExecute> saveList);
    List<StatisticsTestPlanApiCaseExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);
    List<StatisticsTestPlanApiCaseExecute> listApids(@Param("apiIds") List<String> apiIds);

}