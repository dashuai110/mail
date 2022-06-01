package com.citc.reporting.dao.mapper.secondary.ext;

import com.citc.reporting.dao.entity.StatisticsTestPlanExecute;
import com.citc.reporting.dao.entity.WlcptobStatisticsTestPlanExecute;
import com.citc.reporting.dao.entity.WlcptobStatisticsTestPlanExecuteExample;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface WlcptobStatisticsTestPlanExecuteMapperExt {
    long countByExample(WlcptobStatisticsTestPlanExecuteExample example);

    int deleteByExample(WlcptobStatisticsTestPlanExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(WlcptobStatisticsTestPlanExecute record);

    int insertSelective(WlcptobStatisticsTestPlanExecute record);

    List<WlcptobStatisticsTestPlanExecute> selectByExample(WlcptobStatisticsTestPlanExecuteExample example);

    WlcptobStatisticsTestPlanExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") WlcptobStatisticsTestPlanExecute record, @Param("example") WlcptobStatisticsTestPlanExecuteExample example);

    int updateByExample(@Param("record") WlcptobStatisticsTestPlanExecute record, @Param("example") WlcptobStatisticsTestPlanExecuteExample example);

    int updateByPrimaryKeySelective(WlcptobStatisticsTestPlanExecute record);

    int updateByPrimaryKey(WlcptobStatisticsTestPlanExecute record);

    void bathInsertStatisticsTestPlanExecute(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList);

    int batchDeleteStatistics(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> StatisticsTestPlanExecuteList);

    List<StatisticsTestPlanExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);

    List<StatisticsTestPlanExecute> listApids(@Param("apiIds") List<String> apiIds);
}