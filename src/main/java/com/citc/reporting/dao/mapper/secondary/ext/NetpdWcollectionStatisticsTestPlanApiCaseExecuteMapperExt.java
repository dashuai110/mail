package com.citc.reporting.dao.mapper.secondary.ext;

import com.citc.reporting.dao.entity.NetpdWcollectionStatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.NetpdWcollectionStatisticsTestPlanApiCaseExecuteExample;
import com.citc.reporting.dao.entity.StatisticsTestPlanApiCaseExecute;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface NetpdWcollectionStatisticsTestPlanApiCaseExecuteMapperExt {
    long countByExample(NetpdWcollectionStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByExample(NetpdWcollectionStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(NetpdWcollectionStatisticsTestPlanApiCaseExecute record);

    int insertSelective(NetpdWcollectionStatisticsTestPlanApiCaseExecute record);

    List<NetpdWcollectionStatisticsTestPlanApiCaseExecute> selectByExample(NetpdWcollectionStatisticsTestPlanApiCaseExecuteExample example);

    NetpdWcollectionStatisticsTestPlanApiCaseExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") NetpdWcollectionStatisticsTestPlanApiCaseExecute record, @Param("example") NetpdWcollectionStatisticsTestPlanApiCaseExecuteExample example);

    int updateByExample(@Param("record") NetpdWcollectionStatisticsTestPlanApiCaseExecute record, @Param("example") NetpdWcollectionStatisticsTestPlanApiCaseExecuteExample example);

    int updateByPrimaryKeySelective(NetpdWcollectionStatisticsTestPlanApiCaseExecute record);

    int updateByPrimaryKey(NetpdWcollectionStatisticsTestPlanApiCaseExecute record);

    void batchInsertApiCaseExecute(@Param("testPlanApiCaseExecuteList") List<StatisticsTestPlanApiCaseExecute> testPlanApiCaseExecuteList);

    int batchDeleteStatistics(@Param("delList") List<StatisticsTestPlanApiCaseExecute> delList);

    void bathInsertStatisticsTestPlanApiCaseExecute(@Param("saveList") List<StatisticsTestPlanApiCaseExecute> saveList);
    List<StatisticsTestPlanApiCaseExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);

    List<StatisticsTestPlanApiCaseExecute> listApids(@Param("apiIds") List<String> apiIds);

}