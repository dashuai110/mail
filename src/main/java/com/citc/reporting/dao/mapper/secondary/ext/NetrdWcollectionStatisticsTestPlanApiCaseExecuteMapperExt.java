package com.citc.reporting.dao.mapper.secondary.ext;

import com.citc.reporting.dao.entity.NetrdWcollectionStatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.NetrdWcollectionStatisticsTestPlanApiCaseExecuteExample;
import com.citc.reporting.dao.entity.StatisticsTestPlanApiCaseExecute;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface NetrdWcollectionStatisticsTestPlanApiCaseExecuteMapperExt {
    long countByExample(NetrdWcollectionStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByExample(NetrdWcollectionStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(NetrdWcollectionStatisticsTestPlanApiCaseExecute record);

    int insertSelective(NetrdWcollectionStatisticsTestPlanApiCaseExecute record);

    List<NetrdWcollectionStatisticsTestPlanApiCaseExecute> selectByExample(NetrdWcollectionStatisticsTestPlanApiCaseExecuteExample example);

    NetrdWcollectionStatisticsTestPlanApiCaseExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") NetrdWcollectionStatisticsTestPlanApiCaseExecute record, @Param("example") NetrdWcollectionStatisticsTestPlanApiCaseExecuteExample example);

    int updateByExample(@Param("record") NetrdWcollectionStatisticsTestPlanApiCaseExecute record, @Param("example") NetrdWcollectionStatisticsTestPlanApiCaseExecuteExample example);

    int updateByPrimaryKeySelective(NetrdWcollectionStatisticsTestPlanApiCaseExecute record);

    int updateByPrimaryKey(NetrdWcollectionStatisticsTestPlanApiCaseExecute record);

    void batchInsertApiCaseExecute(@Param("testPlanApiCaseExecuteList") List<StatisticsTestPlanApiCaseExecute> testPlanApiCaseExecuteList);

    int batchDeleteStatistics(@Param("delList") List<StatisticsTestPlanApiCaseExecute> delList);

    void bathInsertStatisticsTestPlanApiCaseExecute(@Param("saveList") List<StatisticsTestPlanApiCaseExecute> saveList);
    List<StatisticsTestPlanApiCaseExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);
    List<StatisticsTestPlanApiCaseExecute> listApids(@Param("apiIds") List<String> apiIds);

}