package com.citc.reporting.dao.mapper.secondary.ext;

import com.citc.reporting.dao.entity.StatisticsTestPlanExecute;
import com.citc.reporting.dao.entity.WlcptocStatisticsTestPlanExecute;
import com.citc.reporting.dao.entity.WlcptocStatisticsTestPlanExecuteExample;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface WlcptocStatisticsTestPlanExecuteMapperExt {
    long countByExample(WlcptocStatisticsTestPlanExecuteExample example);

    int deleteByExample(WlcptocStatisticsTestPlanExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(WlcptocStatisticsTestPlanExecute record);

    int insertSelective(WlcptocStatisticsTestPlanExecute record);

    List<WlcptocStatisticsTestPlanExecute> selectByExample(WlcptocStatisticsTestPlanExecuteExample example);

    WlcptocStatisticsTestPlanExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") WlcptocStatisticsTestPlanExecute record, @Param("example") WlcptocStatisticsTestPlanExecuteExample example);

    int updateByExample(@Param("record") WlcptocStatisticsTestPlanExecute record, @Param("example") WlcptocStatisticsTestPlanExecuteExample example);

    int updateByPrimaryKeySelective(WlcptocStatisticsTestPlanExecute record);

    int updateByPrimaryKey(WlcptocStatisticsTestPlanExecute record);

    void bathInsertStatisticsTestPlanExecute(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList);

    int batchDeleteStatistics(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> StatisticsTestPlanExecuteList);

    List<StatisticsTestPlanExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);

    List<StatisticsTestPlanExecute> listApids(@Param("apiIds") List<String> apiIds);
}