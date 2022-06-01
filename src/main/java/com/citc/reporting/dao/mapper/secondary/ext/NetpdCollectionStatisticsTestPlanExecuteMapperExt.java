package com.citc.reporting.dao.mapper.secondary.ext;

import com.citc.reporting.dao.entity.NetpdCollectionStatisticsTestPlanExecute;
import com.citc.reporting.dao.entity.NetpdCollectionStatisticsTestPlanExecuteExample;
import com.citc.reporting.dao.entity.StatisticsTestPlanExecute;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface NetpdCollectionStatisticsTestPlanExecuteMapperExt {
    long countByExample(NetpdCollectionStatisticsTestPlanExecuteExample example);

    int deleteByExample(NetpdCollectionStatisticsTestPlanExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(NetpdCollectionStatisticsTestPlanExecute record);

    int insertSelective(NetpdCollectionStatisticsTestPlanExecute record);

    List<NetpdCollectionStatisticsTestPlanExecute> selectByExample(NetpdCollectionStatisticsTestPlanExecuteExample example);

    NetpdCollectionStatisticsTestPlanExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") NetpdCollectionStatisticsTestPlanExecute record, @Param("example") NetpdCollectionStatisticsTestPlanExecuteExample example);

    int updateByExample(@Param("record") NetpdCollectionStatisticsTestPlanExecute record, @Param("example") NetpdCollectionStatisticsTestPlanExecuteExample example);

    int updateByPrimaryKeySelective(NetpdCollectionStatisticsTestPlanExecute record);

    int updateByPrimaryKey(NetpdCollectionStatisticsTestPlanExecute record);

    void bathInsertStatisticsTestPlanExecute(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList);

    int batchDeleteStatistics(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> StatisticsTestPlanExecuteList);

    List<StatisticsTestPlanExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);

    List<StatisticsTestPlanExecute> listApids(@Param("apiIds") List<String> apiIds);
}