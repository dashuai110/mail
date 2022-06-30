package com.citc.reporting.dao.mapper.secondary.ext;

import com.citc.reporting.dao.entity.NetpdCollectionStatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.NetpdCollectionStatisticsTestPlanApiCaseExecuteExample;
import com.citc.reporting.dao.entity.StatisticsTestPlanApiCaseExecute;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface NetpdCollectionStatisticsTestPlanApiCaseExecuteMapperExt {
    long countByExample(NetpdCollectionStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByExample(NetpdCollectionStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(NetpdCollectionStatisticsTestPlanApiCaseExecute record);

    int insertSelective(NetpdCollectionStatisticsTestPlanApiCaseExecute record);

    List<NetpdCollectionStatisticsTestPlanApiCaseExecute> selectByExample(NetpdCollectionStatisticsTestPlanApiCaseExecuteExample example);

    NetpdCollectionStatisticsTestPlanApiCaseExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") NetpdCollectionStatisticsTestPlanApiCaseExecute record, @Param("example") NetpdCollectionStatisticsTestPlanApiCaseExecuteExample example);

    int updateByExample(@Param("record") NetpdCollectionStatisticsTestPlanApiCaseExecute record, @Param("example") NetpdCollectionStatisticsTestPlanApiCaseExecuteExample example);

    int updateByPrimaryKeySelective(NetpdCollectionStatisticsTestPlanApiCaseExecute record);

    int updateByPrimaryKey(NetpdCollectionStatisticsTestPlanApiCaseExecute record);

    void batchInsertApiCaseExecute(@Param("testPlanApiCaseExecuteList") List<StatisticsTestPlanApiCaseExecute> testPlanApiCaseExecuteList);

    int batchDeleteStatistics(@Param("delList") List<StatisticsTestPlanApiCaseExecute> delList);

    void bathInsertStatisticsTestPlanApiCaseExecute(@Param("saveList") List<StatisticsTestPlanApiCaseExecute> saveList);
    List<StatisticsTestPlanApiCaseExecute> selectByTime(@Param("projectIds") List<String> projectIds, @Param("startTime") Long startTime, @Param("endTime") Long endTime);

    List<StatisticsTestPlanApiCaseExecute> listApids(@Param("apiIds") List<String> apiIds);


}