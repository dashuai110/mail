package com.citc.reporting.dao.mapper.secondary.ext;

import com.citc.reporting.dao.entity.StatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.WlcptobAfterStatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.WlcptobAfterStatisticsTestPlanApiCaseExecuteExample;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface WlcptobAfterStatisticsTestPlanApiCaseExecuteMapperExt {
    long countByExample(WlcptobAfterStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByExample(WlcptobAfterStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(WlcptobAfterStatisticsTestPlanApiCaseExecute record);

    int insertSelective(WlcptobAfterStatisticsTestPlanApiCaseExecute record);

    List<WlcptobAfterStatisticsTestPlanApiCaseExecute> selectByExample(WlcptobAfterStatisticsTestPlanApiCaseExecuteExample example);

    WlcptobAfterStatisticsTestPlanApiCaseExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") WlcptobAfterStatisticsTestPlanApiCaseExecute record, @Param("example") WlcptobAfterStatisticsTestPlanApiCaseExecuteExample example);

    int updateByExample(@Param("record") WlcptobAfterStatisticsTestPlanApiCaseExecute record, @Param("example") WlcptobAfterStatisticsTestPlanApiCaseExecuteExample example);

    int updateByPrimaryKeySelective(WlcptobAfterStatisticsTestPlanApiCaseExecute record);

    int updateByPrimaryKey(WlcptobAfterStatisticsTestPlanApiCaseExecute record);

    void batchInsertApiCaseExecute(@Param("testPlanApiCaseExecuteList") List<StatisticsTestPlanApiCaseExecute> testPlanApiCaseExecuteList);

    int batchDeleteStatistics(@Param("delList") List<StatisticsTestPlanApiCaseExecute> delList);

    void bathInsertStatisticsTestPlanApiCaseExecute(@Param("saveList") List<StatisticsTestPlanApiCaseExecute> saveList);
    List<StatisticsTestPlanApiCaseExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);

    List<StatisticsTestPlanApiCaseExecute> listApids(@Param("apiIds") List<String> apiIds);


}