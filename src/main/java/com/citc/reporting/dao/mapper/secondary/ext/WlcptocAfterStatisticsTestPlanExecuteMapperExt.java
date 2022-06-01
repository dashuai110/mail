package com.citc.reporting.dao.mapper.secondary.ext;

import com.citc.reporting.dao.entity.StatisticsTestPlanExecute;
import com.citc.reporting.dao.entity.WlcptocAfterStatisticsTestPlanExecute;
import com.citc.reporting.dao.entity.WlcptocAfterStatisticsTestPlanExecuteExample;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface WlcptocAfterStatisticsTestPlanExecuteMapperExt {
    long countByExample(WlcptocAfterStatisticsTestPlanExecuteExample example);

    int deleteByExample(WlcptocAfterStatisticsTestPlanExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(WlcptocAfterStatisticsTestPlanExecute record);

    int insertSelective(WlcptocAfterStatisticsTestPlanExecute record);

    List<WlcptocAfterStatisticsTestPlanExecute> selectByExample(WlcptocAfterStatisticsTestPlanExecuteExample example);

    WlcptocAfterStatisticsTestPlanExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") WlcptocAfterStatisticsTestPlanExecute record, @Param("example") WlcptocAfterStatisticsTestPlanExecuteExample example);

    int updateByExample(@Param("record") WlcptocAfterStatisticsTestPlanExecute record, @Param("example") WlcptocAfterStatisticsTestPlanExecuteExample example);

    int updateByPrimaryKeySelective(WlcptocAfterStatisticsTestPlanExecute record);

    int updateByPrimaryKey(WlcptocAfterStatisticsTestPlanExecute record);

    void bathInsertStatisticsTestPlanExecute(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList);

    int batchDeleteStatistics(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> StatisticsTestPlanExecuteList);

    List<StatisticsTestPlanExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);

    List<StatisticsTestPlanExecute> listApids(@Param("apiIds") List<String> apiIds);
}