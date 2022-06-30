package com.citc.reporting.dao.mapper.secondary.ext;

import com.citc.reporting.dao.entity.StatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.WlcptocStatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.WlcptocStatisticsTestPlanApiCaseExecuteExample;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface WlcptocStatisticsTestPlanApiCaseExecuteMapperExt {
    long countByExample(WlcptocStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByExample(WlcptocStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(WlcptocStatisticsTestPlanApiCaseExecute record);

    int insertSelective(WlcptocStatisticsTestPlanApiCaseExecute record);

    List<WlcptocStatisticsTestPlanApiCaseExecute> selectByExample(WlcptocStatisticsTestPlanApiCaseExecuteExample example);

    WlcptocStatisticsTestPlanApiCaseExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") WlcptocStatisticsTestPlanApiCaseExecute record, @Param("example") WlcptocStatisticsTestPlanApiCaseExecuteExample example);

    int updateByExample(@Param("record") WlcptocStatisticsTestPlanApiCaseExecute record, @Param("example") WlcptocStatisticsTestPlanApiCaseExecuteExample example);

    int updateByPrimaryKeySelective(WlcptocStatisticsTestPlanApiCaseExecute record);

    int updateByPrimaryKey(WlcptocStatisticsTestPlanApiCaseExecute record);

    void batchInsertApiCaseExecute(@Param("testPlanApiCaseExecuteList") List<StatisticsTestPlanApiCaseExecute> testPlanApiCaseExecuteList);

    int batchDeleteStatistics(@Param("delList") List<StatisticsTestPlanApiCaseExecute> delList);

    void bathInsertStatisticsTestPlanApiCaseExecute(@Param("saveList") List<StatisticsTestPlanApiCaseExecute> saveList);

    List<StatisticsTestPlanApiCaseExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);

    List<StatisticsTestPlanApiCaseExecute> listApids(@Param("apiIds") List<String> apiIds);

}