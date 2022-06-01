package com.citc.reporting.dao.mapper.secondary.ext;

import com.citc.reporting.dao.entity.ShrdcAfterStatisticsTestPlanExecute;
import com.citc.reporting.dao.entity.ShrdcAfterStatisticsTestPlanExecuteExample;
import com.citc.reporting.dao.entity.StatisticsTestPlanExecute;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ShrdcAfterStatisticsTestPlanExecuteMapperExt {
    long countByExample(ShrdcAfterStatisticsTestPlanExecuteExample example);

    int deleteByExample(ShrdcAfterStatisticsTestPlanExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(ShrdcAfterStatisticsTestPlanExecute record);

    int insertSelective(ShrdcAfterStatisticsTestPlanExecute record);

    List<ShrdcAfterStatisticsTestPlanExecute> selectByExample(ShrdcAfterStatisticsTestPlanExecuteExample example);

    ShrdcAfterStatisticsTestPlanExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") ShrdcAfterStatisticsTestPlanExecute record, @Param("example") ShrdcAfterStatisticsTestPlanExecuteExample example);

    int updateByExample(@Param("record") ShrdcAfterStatisticsTestPlanExecute record, @Param("example") ShrdcAfterStatisticsTestPlanExecuteExample example);

    int updateByPrimaryKeySelective(ShrdcAfterStatisticsTestPlanExecute record);

    int updateByPrimaryKey(ShrdcAfterStatisticsTestPlanExecute record);

    void bathInsertStatisticsTestPlanExecute(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList);

    int batchDeleteStatistics(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> StatisticsTestPlanExecuteList);

    List<StatisticsTestPlanExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);

    List<StatisticsTestPlanExecute> listApids(@Param("apiIds") List<String> apiIds);
}