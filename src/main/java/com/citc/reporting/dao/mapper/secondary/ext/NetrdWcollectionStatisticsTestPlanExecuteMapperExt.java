package com.citc.reporting.dao.mapper.secondary.ext;

import com.citc.reporting.dao.entity.NetrdWcollectionStatisticsTestPlanExecute;
import com.citc.reporting.dao.entity.NetrdWcollectionStatisticsTestPlanExecuteExample;
import com.citc.reporting.dao.entity.StatisticsTestPlanExecute;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface NetrdWcollectionStatisticsTestPlanExecuteMapperExt {
    long countByExample(NetrdWcollectionStatisticsTestPlanExecuteExample example);

    int deleteByExample(NetrdWcollectionStatisticsTestPlanExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(NetrdWcollectionStatisticsTestPlanExecute record);

    int insertSelective(NetrdWcollectionStatisticsTestPlanExecute record);

    List<NetrdWcollectionStatisticsTestPlanExecute> selectByExample(NetrdWcollectionStatisticsTestPlanExecuteExample example);

    NetrdWcollectionStatisticsTestPlanExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") NetrdWcollectionStatisticsTestPlanExecute record, @Param("example") NetrdWcollectionStatisticsTestPlanExecuteExample example);

    int updateByExample(@Param("record") NetrdWcollectionStatisticsTestPlanExecute record, @Param("example") NetrdWcollectionStatisticsTestPlanExecuteExample example);

    int updateByPrimaryKeySelective(NetrdWcollectionStatisticsTestPlanExecute record);

    int updateByPrimaryKey(NetrdWcollectionStatisticsTestPlanExecute record);

    void bathInsertStatisticsTestPlanExecute(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList);

    int batchDeleteStatistics(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> StatisticsTestPlanExecuteList);

    List<StatisticsTestPlanExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);

    List<StatisticsTestPlanExecute> listApids(@Param("apiIds") List<String> apiIds);
}