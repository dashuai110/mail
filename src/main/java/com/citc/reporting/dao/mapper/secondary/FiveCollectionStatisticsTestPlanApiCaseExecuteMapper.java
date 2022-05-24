package com.citc.reporting.dao.mapper.secondary;

import com.citc.reporting.dao.entity.FiveCollectionStatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.FiveCollectionStatisticsTestPlanApiCaseExecuteExample;
import java.util.List;

import com.citc.reporting.dao.entity.StatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.StatisticsTestPlanExecute;
import org.apache.ibatis.annotations.Param;

public interface FiveCollectionStatisticsTestPlanApiCaseExecuteMapper {
    long countByExample(FiveCollectionStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByExample(FiveCollectionStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(FiveCollectionStatisticsTestPlanApiCaseExecute record);

    int insertSelective(FiveCollectionStatisticsTestPlanApiCaseExecute record);

    List<FiveCollectionStatisticsTestPlanApiCaseExecute> selectByExample(FiveCollectionStatisticsTestPlanApiCaseExecuteExample example);

    FiveCollectionStatisticsTestPlanApiCaseExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") FiveCollectionStatisticsTestPlanApiCaseExecute record, @Param("example") FiveCollectionStatisticsTestPlanApiCaseExecuteExample example);

    int updateByExample(@Param("record") FiveCollectionStatisticsTestPlanApiCaseExecute record, @Param("example") FiveCollectionStatisticsTestPlanApiCaseExecuteExample example);

    int updateByPrimaryKeySelective(FiveCollectionStatisticsTestPlanApiCaseExecute record);

    int updateByPrimaryKey(FiveCollectionStatisticsTestPlanApiCaseExecute record);

    void batchInsertApiCaseExecute(@Param("testPlanApiCaseExecuteList")List<StatisticsTestPlanApiCaseExecute> testPlanApiCaseExecuteList);

    int batchDeleteStatistics(@Param("delList") List<StatisticsTestPlanApiCaseExecute> delList);

    void bathInsertStatisticsTestPlanApiCaseExecute(@Param("saveList") List<StatisticsTestPlanApiCaseExecute> saveList);
    List<StatisticsTestPlanApiCaseExecute> selectByTime(@Param("projectIds")List<String> projectIds, @Param("startTime")Long startTime, @Param("endTime")Long endTime);

    List<StatisticsTestPlanApiCaseExecute> listApids(@Param("apiIds")List<String> apiIds);


}