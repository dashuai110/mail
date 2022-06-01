package com.citc.reporting.dao.mapper.secondary.ext;

import com.citc.reporting.dao.entity.StatisticsTestPlanExecute;
import com.citc.reporting.dao.entity.WlcptobAfterStatisticsTestPlanExecute;
import com.citc.reporting.dao.entity.WlcptobAfterStatisticsTestPlanExecuteExample;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface WlcptobAfterStatisticsTestPlanExecuteMapperExt {
    long countByExample(WlcptobAfterStatisticsTestPlanExecuteExample example);

    int deleteByExample(WlcptobAfterStatisticsTestPlanExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(WlcptobAfterStatisticsTestPlanExecute record);

    int insertSelective(WlcptobAfterStatisticsTestPlanExecute record);

    List<WlcptobAfterStatisticsTestPlanExecute> selectByExample(WlcptobAfterStatisticsTestPlanExecuteExample example);

    WlcptobAfterStatisticsTestPlanExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") WlcptobAfterStatisticsTestPlanExecute record, @Param("example") WlcptobAfterStatisticsTestPlanExecuteExample example);

    int updateByExample(@Param("record") WlcptobAfterStatisticsTestPlanExecute record, @Param("example") WlcptobAfterStatisticsTestPlanExecuteExample example);

    int updateByPrimaryKeySelective(WlcptobAfterStatisticsTestPlanExecute record);

    int updateByPrimaryKey(WlcptobAfterStatisticsTestPlanExecute record);

    void bathInsertStatisticsTestPlanExecute(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList);

    int batchDeleteStatistics(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> StatisticsTestPlanExecuteList);

    List<StatisticsTestPlanExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);

    List<StatisticsTestPlanExecute> listApids(@Param("apiIds") List<String> apiIds);
}