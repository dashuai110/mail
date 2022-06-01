package com.citc.reporting.dao.mapper.secondary.ext;

import com.citc.reporting.dao.entity.NetpdAfterStatisticsTestPlanExecute;
import com.citc.reporting.dao.entity.NetpdAfterStatisticsTestPlanExecuteExample;
import com.citc.reporting.dao.entity.StatisticsTestPlanExecute;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface NetpdAfterStatisticsTestPlanExecuteMapperExt {
    long countByExample(NetpdAfterStatisticsTestPlanExecuteExample example);

    int deleteByExample(NetpdAfterStatisticsTestPlanExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(NetpdAfterStatisticsTestPlanExecute record);

    int insertSelective(NetpdAfterStatisticsTestPlanExecute record);

    List<NetpdAfterStatisticsTestPlanExecute> selectByExample(NetpdAfterStatisticsTestPlanExecuteExample example);

    NetpdAfterStatisticsTestPlanExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") NetpdAfterStatisticsTestPlanExecute record, @Param("example") NetpdAfterStatisticsTestPlanExecuteExample example);

    int updateByExample(@Param("record") NetpdAfterStatisticsTestPlanExecute record, @Param("example") NetpdAfterStatisticsTestPlanExecuteExample example);

    int updateByPrimaryKeySelective(NetpdAfterStatisticsTestPlanExecute record);

    int updateByPrimaryKey(NetpdAfterStatisticsTestPlanExecute record);

    void bathInsertStatisticsTestPlanExecute(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList);

    int batchDeleteStatistics(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> StatisticsTestPlanExecuteList);

    List<StatisticsTestPlanExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);

    List<StatisticsTestPlanExecute> listApids(@Param("apiIds") List<String> apiIds);
}