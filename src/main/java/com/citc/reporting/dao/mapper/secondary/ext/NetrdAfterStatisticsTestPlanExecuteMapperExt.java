package com.citc.reporting.dao.mapper.secondary.ext;

import com.citc.reporting.dao.entity.NetrdAfterStatisticsTestPlanExecute;
import com.citc.reporting.dao.entity.NetrdAfterStatisticsTestPlanExecuteExample;
import com.citc.reporting.dao.entity.StatisticsTestPlanExecute;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface NetrdAfterStatisticsTestPlanExecuteMapperExt {
    long countByExample(NetrdAfterStatisticsTestPlanExecuteExample example);

    int deleteByExample(NetrdAfterStatisticsTestPlanExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(NetrdAfterStatisticsTestPlanExecute record);

    int insertSelective(NetrdAfterStatisticsTestPlanExecute record);

    List<NetrdAfterStatisticsTestPlanExecute> selectByExample(NetrdAfterStatisticsTestPlanExecuteExample example);

    NetrdAfterStatisticsTestPlanExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") NetrdAfterStatisticsTestPlanExecute record, @Param("example") NetrdAfterStatisticsTestPlanExecuteExample example);

    int updateByExample(@Param("record") NetrdAfterStatisticsTestPlanExecute record, @Param("example") NetrdAfterStatisticsTestPlanExecuteExample example);

    int updateByPrimaryKeySelective(NetrdAfterStatisticsTestPlanExecute record);

    int updateByPrimaryKey(NetrdAfterStatisticsTestPlanExecute record);

    void bathInsertStatisticsTestPlanExecute(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList);

    int batchDeleteStatistics(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> StatisticsTestPlanExecuteList);

    List<StatisticsTestPlanExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);

    List<StatisticsTestPlanExecute> listApids(@Param("apiIds") List<String> apiIds);
}