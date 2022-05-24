package com.citc.reporting.dao.mapper.secondary;

import com.citc.reporting.dao.entity.NetAfterStatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.NetAfterStatisticsTestPlanApiCaseExecuteExample;
import java.util.List;

import com.citc.reporting.dao.entity.StatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.StatisticsTestPlanExecute;
import org.apache.ibatis.annotations.Param;

public interface NetAfterStatisticsTestPlanApiCaseExecuteMapper {
    long countByExample(NetAfterStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByExample(NetAfterStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(NetAfterStatisticsTestPlanApiCaseExecute record);

    int insertSelective(NetAfterStatisticsTestPlanApiCaseExecute record);

    List<NetAfterStatisticsTestPlanApiCaseExecute> selectByExample(NetAfterStatisticsTestPlanApiCaseExecuteExample example);

    NetAfterStatisticsTestPlanApiCaseExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") NetAfterStatisticsTestPlanApiCaseExecute record, @Param("example") NetAfterStatisticsTestPlanApiCaseExecuteExample example);

    int updateByExample(@Param("record") NetAfterStatisticsTestPlanApiCaseExecute record, @Param("example") NetAfterStatisticsTestPlanApiCaseExecuteExample example);

    int updateByPrimaryKeySelective(NetAfterStatisticsTestPlanApiCaseExecute record);

    int updateByPrimaryKey(NetAfterStatisticsTestPlanApiCaseExecute record);

    void batchInsertApiCaseExecute(@Param("testPlanApiCaseExecuteList")List<StatisticsTestPlanApiCaseExecute> testPlanApiCaseExecuteList);

    int batchDeleteStatistics(@Param("delList") List<StatisticsTestPlanApiCaseExecute> delList);

    void bathInsertStatisticsTestPlanApiCaseExecute(@Param("saveList") List<StatisticsTestPlanApiCaseExecute> saveList);
    List<StatisticsTestPlanApiCaseExecute> selectByTime(@Param("projectIds")List<String> projectIds, @Param("startTime")Long startTime, @Param("endTime")Long endTime);

    List<StatisticsTestPlanApiCaseExecute> listApids(@Param("apiIds")List<String> apiIds);

}