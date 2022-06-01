package com.citc.reporting.dao.mapper.secondary.ext;

import com.citc.reporting.dao.entity.StatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.WlcptocAfterStatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.WlcptocAfterStatisticsTestPlanApiCaseExecuteExample;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface WlcptocAfterStatisticsTestPlanApiCaseExecuteMapperExt {
    long countByExample(WlcptocAfterStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByExample(WlcptocAfterStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(WlcptocAfterStatisticsTestPlanApiCaseExecute record);

    int insertSelective(WlcptocAfterStatisticsTestPlanApiCaseExecute record);

    List<WlcptocAfterStatisticsTestPlanApiCaseExecute> selectByExample(WlcptocAfterStatisticsTestPlanApiCaseExecuteExample example);

    WlcptocAfterStatisticsTestPlanApiCaseExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") WlcptocAfterStatisticsTestPlanApiCaseExecute record, @Param("example") WlcptocAfterStatisticsTestPlanApiCaseExecuteExample example);

    int updateByExample(@Param("record") WlcptocAfterStatisticsTestPlanApiCaseExecute record, @Param("example") WlcptocAfterStatisticsTestPlanApiCaseExecuteExample example);

    int updateByPrimaryKeySelective(WlcptocAfterStatisticsTestPlanApiCaseExecute record);

    int updateByPrimaryKey(WlcptocAfterStatisticsTestPlanApiCaseExecute record);

    void batchInsertApiCaseExecute(@Param("testPlanApiCaseExecuteList") List<StatisticsTestPlanApiCaseExecute> testPlanApiCaseExecuteList);

    int batchDeleteStatistics(@Param("delList") List<StatisticsTestPlanApiCaseExecute> delList);

    void bathInsertStatisticsTestPlanApiCaseExecute(@Param("saveList") List<StatisticsTestPlanApiCaseExecute> saveList);

    List<StatisticsTestPlanApiCaseExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);

    List<StatisticsTestPlanApiCaseExecute> listApids(@Param("apiIds") List<String> apiIds);


}