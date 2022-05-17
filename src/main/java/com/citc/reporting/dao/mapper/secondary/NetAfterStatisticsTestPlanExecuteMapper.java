package com.citc.reporting.dao.mapper.secondary;

import com.citc.reporting.dao.entity.NetAfterStatisticsTestPlanExecute;
import com.citc.reporting.dao.entity.NetAfterStatisticsTestPlanExecuteExample;
import java.util.List;

import com.citc.reporting.dao.entity.StatisticsTestPlanExecute;
import org.apache.ibatis.annotations.Param;

public interface NetAfterStatisticsTestPlanExecuteMapper {
    long countByExample(NetAfterStatisticsTestPlanExecuteExample example);

    int deleteByExample(NetAfterStatisticsTestPlanExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(NetAfterStatisticsTestPlanExecute record);

    int insertSelective(NetAfterStatisticsTestPlanExecute record);

    List<NetAfterStatisticsTestPlanExecute> selectByExample(NetAfterStatisticsTestPlanExecuteExample example);

    NetAfterStatisticsTestPlanExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") NetAfterStatisticsTestPlanExecute record, @Param("example") NetAfterStatisticsTestPlanExecuteExample example);

    int updateByExample(@Param("record") NetAfterStatisticsTestPlanExecute record, @Param("example") NetAfterStatisticsTestPlanExecuteExample example);

    int updateByPrimaryKeySelective(NetAfterStatisticsTestPlanExecute record);

    int updateByPrimaryKey(NetAfterStatisticsTestPlanExecute record);

    void bathInsertStatisticsTestPlanExecute(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList);

    int batchDeleteStatistics(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> StatisticsTestPlanExecuteList);
    List<StatisticsTestPlanExecute> selectByTime(@Param("projectIds")List<String> projectIds, @Param("startTime")Long startTime, @Param("endTime")Long endTime);
    List<StatisticsTestPlanExecute> listApids(@Param("apiIds")List<String> apiIds);
}