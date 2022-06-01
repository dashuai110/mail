package com.citc.reporting.dao.mapper.secondary.ext;

import com.citc.reporting.dao.entity.FiveCollectionStatisticsTestPlanExecute;
import com.citc.reporting.dao.entity.FiveCollectionStatisticsTestPlanExecuteExample;
import com.citc.reporting.dao.entity.StatisticsTestPlanExecute;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface FiveCollectionStatisticsTestPlanExecuteMapperExt {
    long countByExample(FiveCollectionStatisticsTestPlanExecuteExample example);

    int deleteByExample(FiveCollectionStatisticsTestPlanExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(FiveCollectionStatisticsTestPlanExecute record);

    int insertSelective(FiveCollectionStatisticsTestPlanExecute record);

    List<FiveCollectionStatisticsTestPlanExecute> selectByExample(FiveCollectionStatisticsTestPlanExecuteExample example);

    FiveCollectionStatisticsTestPlanExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") FiveCollectionStatisticsTestPlanExecute record, @Param("example") FiveCollectionStatisticsTestPlanExecuteExample example);

    int updateByExample(@Param("record") FiveCollectionStatisticsTestPlanExecute record, @Param("example") FiveCollectionStatisticsTestPlanExecuteExample example);

    int updateByPrimaryKeySelective(FiveCollectionStatisticsTestPlanExecute record);

    int updateByPrimaryKey(FiveCollectionStatisticsTestPlanExecute record);

    void bathInsertStatisticsTestPlanExecute(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList);

    int batchDeleteStatistics(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> StatisticsTestPlanExecuteList);
    List<StatisticsTestPlanExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);
    List<StatisticsTestPlanExecute> listApids(@Param("apiIds") List<String> apiIds);
}