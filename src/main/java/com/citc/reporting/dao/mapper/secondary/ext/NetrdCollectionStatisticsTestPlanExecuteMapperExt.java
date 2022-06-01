package com.citc.reporting.dao.mapper.secondary.ext;

import com.citc.reporting.dao.entity.NetrdCollectionStatisticsTestPlanExecute;
import com.citc.reporting.dao.entity.NetrdCollectionStatisticsTestPlanExecuteExample;
import com.citc.reporting.dao.entity.StatisticsTestPlanExecute;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface NetrdCollectionStatisticsTestPlanExecuteMapperExt {
    long countByExample(NetrdCollectionStatisticsTestPlanExecuteExample example);

    int deleteByExample(NetrdCollectionStatisticsTestPlanExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(NetrdCollectionStatisticsTestPlanExecute record);

    int insertSelective(NetrdCollectionStatisticsTestPlanExecute record);

    List<NetrdCollectionStatisticsTestPlanExecute> selectByExample(NetrdCollectionStatisticsTestPlanExecuteExample example);

    NetrdCollectionStatisticsTestPlanExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") NetrdCollectionStatisticsTestPlanExecute record, @Param("example") NetrdCollectionStatisticsTestPlanExecuteExample example);

    int updateByExample(@Param("record") NetrdCollectionStatisticsTestPlanExecute record, @Param("example") NetrdCollectionStatisticsTestPlanExecuteExample example);

    int updateByPrimaryKeySelective(NetrdCollectionStatisticsTestPlanExecute record);

    int updateByPrimaryKey(NetrdCollectionStatisticsTestPlanExecute record);

    void bathInsertStatisticsTestPlanExecute(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList);

    int batchDeleteStatistics(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> StatisticsTestPlanExecuteList);

    List<StatisticsTestPlanExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);

    List<StatisticsTestPlanExecute> listApids(@Param("apiIds") List<String> apiIds);
}