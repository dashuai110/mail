package com.citc.reporting.dao.mapper.secondary.ext;

import com.citc.reporting.dao.entity.ShrdcCollectionStatisticsTestPlanExecute;
import com.citc.reporting.dao.entity.ShrdcCollectionStatisticsTestPlanExecuteExample;
import com.citc.reporting.dao.entity.StatisticsTestPlanExecute;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ShrdcCollectionStatisticsTestPlanExecuteMapperExt {
    long countByExample(ShrdcCollectionStatisticsTestPlanExecuteExample example);

    int deleteByExample(ShrdcCollectionStatisticsTestPlanExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(ShrdcCollectionStatisticsTestPlanExecute record);

    int insertSelective(ShrdcCollectionStatisticsTestPlanExecute record);

    List<ShrdcCollectionStatisticsTestPlanExecute> selectByExample(ShrdcCollectionStatisticsTestPlanExecuteExample example);

    ShrdcCollectionStatisticsTestPlanExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") ShrdcCollectionStatisticsTestPlanExecute record, @Param("example") ShrdcCollectionStatisticsTestPlanExecuteExample example);

    int updateByExample(@Param("record") ShrdcCollectionStatisticsTestPlanExecute record, @Param("example") ShrdcCollectionStatisticsTestPlanExecuteExample example);

    int updateByPrimaryKeySelective(ShrdcCollectionStatisticsTestPlanExecute record);

    int updateByPrimaryKey(ShrdcCollectionStatisticsTestPlanExecute record);

    void bathInsertStatisticsTestPlanExecute(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList);

    int batchDeleteStatistics(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> StatisticsTestPlanExecuteList);

    List<StatisticsTestPlanExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);

    List<StatisticsTestPlanExecute> listApids(@Param("apiIds") List<String> apiIds);
}