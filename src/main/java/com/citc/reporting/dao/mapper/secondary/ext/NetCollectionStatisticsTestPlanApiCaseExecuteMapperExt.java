package com.citc.reporting.dao.mapper.secondary.ext;

import com.citc.reporting.dao.entity.NetCollectionStatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.NetCollectionStatisticsTestPlanApiCaseExecuteExample;
import com.citc.reporting.dao.entity.StatisticsTestPlanApiCaseExecute;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface NetCollectionStatisticsTestPlanApiCaseExecuteMapperExt {
    long countByExample(NetCollectionStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByExample(NetCollectionStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(NetCollectionStatisticsTestPlanApiCaseExecute record);

    int insertSelective(NetCollectionStatisticsTestPlanApiCaseExecute record);

    List<NetCollectionStatisticsTestPlanApiCaseExecute> selectByExample(NetCollectionStatisticsTestPlanApiCaseExecuteExample example);

    NetCollectionStatisticsTestPlanApiCaseExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") NetCollectionStatisticsTestPlanApiCaseExecute record, @Param("example") NetCollectionStatisticsTestPlanApiCaseExecuteExample example);

    int updateByExample(@Param("record") NetCollectionStatisticsTestPlanApiCaseExecute record, @Param("example") NetCollectionStatisticsTestPlanApiCaseExecuteExample example);

    int updateByPrimaryKeySelective(NetCollectionStatisticsTestPlanApiCaseExecute record);

    int updateByPrimaryKey(NetCollectionStatisticsTestPlanApiCaseExecute record);

    void batchInsertApiCaseExecute(@Param("testPlanApiCaseExecuteList") List<StatisticsTestPlanApiCaseExecute> testPlanApiCaseExecuteList);

    int batchDeleteStatistics(@Param("delList") List<StatisticsTestPlanApiCaseExecute> delList);

    void bathInsertStatisticsTestPlanApiCaseExecute(@Param("saveList") List<StatisticsTestPlanApiCaseExecute> saveList);
    List<StatisticsTestPlanApiCaseExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);

    List<StatisticsTestPlanApiCaseExecute> listApids(@Param("apiIds") List<String> apiIds);



}