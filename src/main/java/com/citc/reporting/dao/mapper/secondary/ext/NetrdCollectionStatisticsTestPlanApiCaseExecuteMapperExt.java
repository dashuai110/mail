package com.citc.reporting.dao.mapper.secondary.ext;

import com.citc.reporting.dao.entity.NetrdCollectionStatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.NetrdCollectionStatisticsTestPlanApiCaseExecuteExample;
import com.citc.reporting.dao.entity.StatisticsTestPlanApiCaseExecute;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface NetrdCollectionStatisticsTestPlanApiCaseExecuteMapperExt {
    long countByExample(NetrdCollectionStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByExample(NetrdCollectionStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(NetrdCollectionStatisticsTestPlanApiCaseExecute record);

    int insertSelective(NetrdCollectionStatisticsTestPlanApiCaseExecute record);

    List<NetrdCollectionStatisticsTestPlanApiCaseExecute> selectByExample(NetrdCollectionStatisticsTestPlanApiCaseExecuteExample example);

    NetrdCollectionStatisticsTestPlanApiCaseExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") NetrdCollectionStatisticsTestPlanApiCaseExecute record, @Param("example") NetrdCollectionStatisticsTestPlanApiCaseExecuteExample example);

    int updateByExample(@Param("record") NetrdCollectionStatisticsTestPlanApiCaseExecute record, @Param("example") NetrdCollectionStatisticsTestPlanApiCaseExecuteExample example);

    int updateByPrimaryKeySelective(NetrdCollectionStatisticsTestPlanApiCaseExecute record);

    int updateByPrimaryKey(NetrdCollectionStatisticsTestPlanApiCaseExecute record);


    void batchInsertApiCaseExecute(@Param("testPlanApiCaseExecuteList") List<StatisticsTestPlanApiCaseExecute> testPlanApiCaseExecuteList);

    int batchDeleteStatistics(@Param("delList") List<StatisticsTestPlanApiCaseExecute> delList);

    void bathInsertStatisticsTestPlanApiCaseExecute(@Param("saveList") List<StatisticsTestPlanApiCaseExecute> saveList);
    List<StatisticsTestPlanApiCaseExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);

    List<StatisticsTestPlanApiCaseExecute> listApids(@Param("apiIds") List<String> apiIds);
}