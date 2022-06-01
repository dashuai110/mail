package com.citc.reporting.dao.mapper.secondary.ext;

import com.citc.reporting.dao.entity.StatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.WlcptobStatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.WlcptobStatisticsTestPlanApiCaseExecuteExample;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface WlcptobStatisticsTestPlanApiCaseExecuteMapperExt {
    long countByExample(WlcptobStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByExample(WlcptobStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(WlcptobStatisticsTestPlanApiCaseExecute record);

    int insertSelective(WlcptobStatisticsTestPlanApiCaseExecute record);

    List<WlcptobStatisticsTestPlanApiCaseExecute> selectByExample(WlcptobStatisticsTestPlanApiCaseExecuteExample example);

    WlcptobStatisticsTestPlanApiCaseExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") WlcptobStatisticsTestPlanApiCaseExecute record, @Param("example") WlcptobStatisticsTestPlanApiCaseExecuteExample example);

    int updateByExample(@Param("record") WlcptobStatisticsTestPlanApiCaseExecute record, @Param("example") WlcptobStatisticsTestPlanApiCaseExecuteExample example);

    int updateByPrimaryKeySelective(WlcptobStatisticsTestPlanApiCaseExecute record);

    int updateByPrimaryKey(WlcptobStatisticsTestPlanApiCaseExecute record);


    void batchInsertApiCaseExecute(@Param("testPlanApiCaseExecuteList") List<StatisticsTestPlanApiCaseExecute> testPlanApiCaseExecuteList);

    int batchDeleteStatistics(@Param("delList") List<StatisticsTestPlanApiCaseExecute> delList);

    void bathInsertStatisticsTestPlanApiCaseExecute(@Param("saveList") List<StatisticsTestPlanApiCaseExecute> saveList);
    List<StatisticsTestPlanApiCaseExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);

    List<StatisticsTestPlanApiCaseExecute> listApids(@Param("apiIds") List<String> apiIds);

}