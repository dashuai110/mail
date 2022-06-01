package com.citc.reporting.dao.mapper.secondary.ext;

import com.citc.reporting.dao.entity.NetrdAfterStatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.NetrdAfterStatisticsTestPlanApiCaseExecuteExample;
import com.citc.reporting.dao.entity.StatisticsTestPlanApiCaseExecute;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface NetrdAfterStatisticsTestPlanApiCaseExecuteMapperExt {
    long countByExample(NetrdAfterStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByExample(NetrdAfterStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(NetrdAfterStatisticsTestPlanApiCaseExecute record);

    int insertSelective(NetrdAfterStatisticsTestPlanApiCaseExecute record);

    List<NetrdAfterStatisticsTestPlanApiCaseExecute> selectByExample(NetrdAfterStatisticsTestPlanApiCaseExecuteExample example);

    NetrdAfterStatisticsTestPlanApiCaseExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") NetrdAfterStatisticsTestPlanApiCaseExecute record, @Param("example") NetrdAfterStatisticsTestPlanApiCaseExecuteExample example);

    int updateByExample(@Param("record") NetrdAfterStatisticsTestPlanApiCaseExecute record, @Param("example") NetrdAfterStatisticsTestPlanApiCaseExecuteExample example);

    int updateByPrimaryKeySelective(NetrdAfterStatisticsTestPlanApiCaseExecute record);

    int updateByPrimaryKey(NetrdAfterStatisticsTestPlanApiCaseExecute record);

    void batchInsertApiCaseExecute(@Param("testPlanApiCaseExecuteList") List<StatisticsTestPlanApiCaseExecute> testPlanApiCaseExecuteList);

    int batchDeleteStatistics(@Param("delList") List<StatisticsTestPlanApiCaseExecute> delList);

    void bathInsertStatisticsTestPlanApiCaseExecute(@Param("saveList") List<StatisticsTestPlanApiCaseExecute> saveList);
    List<StatisticsTestPlanApiCaseExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);

    List<StatisticsTestPlanApiCaseExecute> listApids(@Param("apiIds") List<String> apiIds);
}