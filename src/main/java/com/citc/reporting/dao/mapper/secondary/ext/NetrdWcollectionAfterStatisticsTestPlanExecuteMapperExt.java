package com.citc.reporting.dao.mapper.secondary.ext;

import com.citc.reporting.dao.entity.NetrdWcollectionAfterStatisticsTestPlanExecute;
import com.citc.reporting.dao.entity.NetrdWcollectionAfterStatisticsTestPlanExecuteExample;
import com.citc.reporting.dao.entity.StatisticsTestPlanExecute;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface NetrdWcollectionAfterStatisticsTestPlanExecuteMapperExt {
    long countByExample(NetrdWcollectionAfterStatisticsTestPlanExecuteExample example);

    int deleteByExample(NetrdWcollectionAfterStatisticsTestPlanExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(NetrdWcollectionAfterStatisticsTestPlanExecute record);

    int insertSelective(NetrdWcollectionAfterStatisticsTestPlanExecute record);

    List<NetrdWcollectionAfterStatisticsTestPlanExecute> selectByExample(NetrdWcollectionAfterStatisticsTestPlanExecuteExample example);

    NetrdWcollectionAfterStatisticsTestPlanExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") NetrdWcollectionAfterStatisticsTestPlanExecute record, @Param("example") NetrdWcollectionAfterStatisticsTestPlanExecuteExample example);

    int updateByExample(@Param("record") NetrdWcollectionAfterStatisticsTestPlanExecute record, @Param("example") NetrdWcollectionAfterStatisticsTestPlanExecuteExample example);

    int updateByPrimaryKeySelective(NetrdWcollectionAfterStatisticsTestPlanExecute record);

    int updateByPrimaryKey(NetrdWcollectionAfterStatisticsTestPlanExecute record);

    void bathInsertStatisticsTestPlanExecute(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList);

    int batchDeleteStatistics(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> StatisticsTestPlanExecuteList);

    List<StatisticsTestPlanExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);

    List<StatisticsTestPlanExecute> listApids(@Param("apiIds") List<String> apiIds);

}