package com.citc.reporting.dao.mapper.secondary.ext;

import com.citc.reporting.dao.entity.ShrdcCollectionStatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.ShrdcCollectionStatisticsTestPlanApiCaseExecuteExample;
import com.citc.reporting.dao.entity.StatisticsTestPlanApiCaseExecute;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ShrdcCollectionStatisticsTestPlanApiCaseExecuteMapperExt {
    long countByExample(ShrdcCollectionStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByExample(ShrdcCollectionStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(ShrdcCollectionStatisticsTestPlanApiCaseExecute record);

    int insertSelective(ShrdcCollectionStatisticsTestPlanApiCaseExecute record);

    List<ShrdcCollectionStatisticsTestPlanApiCaseExecute> selectByExample(ShrdcCollectionStatisticsTestPlanApiCaseExecuteExample example);

    ShrdcCollectionStatisticsTestPlanApiCaseExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") ShrdcCollectionStatisticsTestPlanApiCaseExecute record, @Param("example") ShrdcCollectionStatisticsTestPlanApiCaseExecuteExample example);

    int updateByExample(@Param("record") ShrdcCollectionStatisticsTestPlanApiCaseExecute record, @Param("example") ShrdcCollectionStatisticsTestPlanApiCaseExecuteExample example);

    int updateByPrimaryKeySelective(ShrdcCollectionStatisticsTestPlanApiCaseExecute record);

    int updateByPrimaryKey(ShrdcCollectionStatisticsTestPlanApiCaseExecute record);

    void batchInsertApiCaseExecute(@Param("testPlanApiCaseExecuteList") List<StatisticsTestPlanApiCaseExecute> testPlanApiCaseExecuteList);

    int batchDeleteStatistics(@Param("delList") List<StatisticsTestPlanApiCaseExecute> delList);

    void bathInsertStatisticsTestPlanApiCaseExecute(@Param("saveList") List<StatisticsTestPlanApiCaseExecute> saveList);
    List<StatisticsTestPlanApiCaseExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);

    List<StatisticsTestPlanApiCaseExecute> listApids(@Param("apiIds") List<String> apiIds);

}