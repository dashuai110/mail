package com.citc.reporting.dao.mapper.secondary.ext;

import com.citc.reporting.dao.entity.NetpdAfterStatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.StatisticsTestPlanApiCaseExecute;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface NetpdAfterStatisticsTestPlanApiCaseExecuteMapperExt {
    int deleteByPrimaryKey(String id);

    int insert(NetpdAfterStatisticsTestPlanApiCaseExecute record);

    int insertSelective(NetpdAfterStatisticsTestPlanApiCaseExecute record);

    NetpdAfterStatisticsTestPlanApiCaseExecute selectByPrimaryKey(String id);


    int updateByPrimaryKeySelective(NetpdAfterStatisticsTestPlanApiCaseExecute record);

    int updateByPrimaryKey(NetpdAfterStatisticsTestPlanApiCaseExecute record);

    void batchInsertApiCaseExecute(@Param("testPlanApiCaseExecuteList") List<StatisticsTestPlanApiCaseExecute> testPlanApiCaseExecuteList);

    int batchDeleteStatistics(@Param("delList") List<StatisticsTestPlanApiCaseExecute> delList);

    void bathInsertStatisticsTestPlanApiCaseExecute(@Param("saveList") List<StatisticsTestPlanApiCaseExecute> saveList);
    List<StatisticsTestPlanApiCaseExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);

    List<StatisticsTestPlanApiCaseExecute> listApids(@Param("apiIds") List<String> apiIds);

}