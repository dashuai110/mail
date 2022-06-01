package com.citc.reporting.dao.mapper.secondary.ext;

import com.citc.reporting.dao.entity.NetCollectionStatisticsTestPlanExecute;
import com.citc.reporting.dao.entity.NetCollectionStatisticsTestPlanExecuteExample;
import com.citc.reporting.dao.entity.StatisticsTestPlanExecute;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface NetCollectionStatisticsTestPlanExecuteMapperExt {
    long countByExample(NetCollectionStatisticsTestPlanExecuteExample example);

    int deleteByExample(NetCollectionStatisticsTestPlanExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(NetCollectionStatisticsTestPlanExecute record);

    int insertSelective(NetCollectionStatisticsTestPlanExecute record);

    List<NetCollectionStatisticsTestPlanExecute> selectByExample(NetCollectionStatisticsTestPlanExecuteExample example);

    NetCollectionStatisticsTestPlanExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") NetCollectionStatisticsTestPlanExecute record, @Param("example") NetCollectionStatisticsTestPlanExecuteExample example);

    int updateByExample(@Param("record") NetCollectionStatisticsTestPlanExecute record, @Param("example") NetCollectionStatisticsTestPlanExecuteExample example);

    int updateByPrimaryKeySelective(NetCollectionStatisticsTestPlanExecute record);

    int updateByPrimaryKey(NetCollectionStatisticsTestPlanExecute record);

    void bathInsertStatisticsTestPlanExecute(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList);

    int batchDeleteStatistics(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> StatisticsTestPlanExecuteList);
    List<StatisticsTestPlanExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);
    List<StatisticsTestPlanExecute> listApids(@Param("apiIds") List<String> apiIds);
}