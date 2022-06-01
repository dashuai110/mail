package com.citc.reporting.dao.mapper.secondary.ext;

import com.citc.reporting.dao.entity.NetpdwAfterStatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.NetpdwAfterStatisticsTestPlanApiCaseExecuteExample;
import com.citc.reporting.dao.entity.StatisticsTestPlanApiCaseExecute;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface NetpdwAfterStatisticsTestPlanApiCaseExecuteMapperExt {
    long countByExample(NetpdwAfterStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByExample(NetpdwAfterStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(NetpdwAfterStatisticsTestPlanApiCaseExecute record);

    int insertSelective(NetpdwAfterStatisticsTestPlanApiCaseExecute record);

    List<NetpdwAfterStatisticsTestPlanApiCaseExecute> selectByExample(NetpdwAfterStatisticsTestPlanApiCaseExecuteExample example);

    NetpdwAfterStatisticsTestPlanApiCaseExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") NetpdwAfterStatisticsTestPlanApiCaseExecute record, @Param("example") NetpdwAfterStatisticsTestPlanApiCaseExecuteExample example);

    int updateByExample(@Param("record") NetpdwAfterStatisticsTestPlanApiCaseExecute record, @Param("example") NetpdwAfterStatisticsTestPlanApiCaseExecuteExample example);

    int updateByPrimaryKeySelective(NetpdwAfterStatisticsTestPlanApiCaseExecute record);

    int updateByPrimaryKey(NetpdwAfterStatisticsTestPlanApiCaseExecute record);


    void batchInsertApiCaseExecute(@Param("testPlanApiCaseExecuteList") List<StatisticsTestPlanApiCaseExecute> testPlanApiCaseExecuteList);

    int batchDeleteStatistics(@Param("delList") List<StatisticsTestPlanApiCaseExecute> delList);

    void bathInsertStatisticsTestPlanApiCaseExecute(@Param("saveList") List<StatisticsTestPlanApiCaseExecute> saveList);
    List<StatisticsTestPlanApiCaseExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);

    List<StatisticsTestPlanApiCaseExecute> listApids(@Param("apiIds") List<String> apiIds);

}