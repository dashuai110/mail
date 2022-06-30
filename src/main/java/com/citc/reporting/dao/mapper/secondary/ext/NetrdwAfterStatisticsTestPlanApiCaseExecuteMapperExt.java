package com.citc.reporting.dao.mapper.secondary.ext;

import com.citc.reporting.dao.entity.NetrdwAfterStatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.NetrdwAfterStatisticsTestPlanApiCaseExecuteExample;
import com.citc.reporting.dao.entity.StatisticsTestPlanApiCaseExecute;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface NetrdwAfterStatisticsTestPlanApiCaseExecuteMapperExt {
    long countByExample(NetrdwAfterStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByExample(NetrdwAfterStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(NetrdwAfterStatisticsTestPlanApiCaseExecute record);

    int insertSelective(NetrdwAfterStatisticsTestPlanApiCaseExecute record);

    List<NetrdwAfterStatisticsTestPlanApiCaseExecute> selectByExample(NetrdwAfterStatisticsTestPlanApiCaseExecuteExample example);

    NetrdwAfterStatisticsTestPlanApiCaseExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") NetrdwAfterStatisticsTestPlanApiCaseExecute record, @Param("example") NetrdwAfterStatisticsTestPlanApiCaseExecuteExample example);

    int updateByExample(@Param("record") NetrdwAfterStatisticsTestPlanApiCaseExecute record, @Param("example") NetrdwAfterStatisticsTestPlanApiCaseExecuteExample example);

    int updateByPrimaryKeySelective(NetrdwAfterStatisticsTestPlanApiCaseExecute record);

    int updateByPrimaryKey(NetrdwAfterStatisticsTestPlanApiCaseExecute record);

    void batchInsertApiCaseExecute(@Param("testPlanApiCaseExecuteList") List<StatisticsTestPlanApiCaseExecute> testPlanApiCaseExecuteList);

    int batchDeleteStatistics(@Param("delList") List<StatisticsTestPlanApiCaseExecute> delList);

    void bathInsertStatisticsTestPlanApiCaseExecute(@Param("saveList") List<StatisticsTestPlanApiCaseExecute> saveList);
    List<StatisticsTestPlanApiCaseExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);

    List<StatisticsTestPlanApiCaseExecute> listApids(@Param("apiIds") List<String> apiIds);

}