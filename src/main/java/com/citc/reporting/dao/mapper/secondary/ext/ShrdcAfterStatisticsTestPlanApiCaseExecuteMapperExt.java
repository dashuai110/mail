package com.citc.reporting.dao.mapper.secondary.ext;

import com.citc.reporting.dao.entity.ShrdcAfterStatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.ShrdcAfterStatisticsTestPlanApiCaseExecuteExample;
import com.citc.reporting.dao.entity.StatisticsTestPlanApiCaseExecute;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ShrdcAfterStatisticsTestPlanApiCaseExecuteMapperExt {
    long countByExample(ShrdcAfterStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByExample(ShrdcAfterStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(ShrdcAfterStatisticsTestPlanApiCaseExecute record);

    int insertSelective(ShrdcAfterStatisticsTestPlanApiCaseExecute record);

    List<ShrdcAfterStatisticsTestPlanApiCaseExecute> selectByExample(ShrdcAfterStatisticsTestPlanApiCaseExecuteExample example);

    ShrdcAfterStatisticsTestPlanApiCaseExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") ShrdcAfterStatisticsTestPlanApiCaseExecute record, @Param("example") ShrdcAfterStatisticsTestPlanApiCaseExecuteExample example);

    int updateByExample(@Param("record") ShrdcAfterStatisticsTestPlanApiCaseExecute record, @Param("example") ShrdcAfterStatisticsTestPlanApiCaseExecuteExample example);

    int updateByPrimaryKeySelective(ShrdcAfterStatisticsTestPlanApiCaseExecute record);

    int updateByPrimaryKey(ShrdcAfterStatisticsTestPlanApiCaseExecute record);
    void batchInsertApiCaseExecute(@Param("testPlanApiCaseExecuteList") List<StatisticsTestPlanApiCaseExecute> testPlanApiCaseExecuteList);

    int batchDeleteStatistics(@Param("delList") List<StatisticsTestPlanApiCaseExecute> delList);

    void bathInsertStatisticsTestPlanApiCaseExecute(@Param("saveList") List<StatisticsTestPlanApiCaseExecute> saveList);
    List<StatisticsTestPlanApiCaseExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);

    List<StatisticsTestPlanApiCaseExecute> listApids(@Param("apiIds") List<String> apiIds);

}