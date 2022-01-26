package com.citc.reporting.dao.mapper.secondary;

import com.citc.reporting.dao.entity.StatisticsProjectInfo;
import com.citc.reporting.dao.entity.StatisticsTestPlanExecute;
import com.citc.reporting.dao.entity.StatisticsTestPlanExecuteExample;
import java.util.List;

import com.citc.reporting.dao.entity.TestPlanApiScenario;
import org.apache.ibatis.annotations.Param;

public interface StatisticsTestPlanExecuteMapper {
    long countByExample(StatisticsTestPlanExecuteExample example);

    int deleteByExample(StatisticsTestPlanExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(StatisticsTestPlanExecute record);

    int insertSelective(StatisticsTestPlanExecute record);

    List<StatisticsTestPlanExecute> selectByExample(StatisticsTestPlanExecuteExample example);

    StatisticsTestPlanExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") StatisticsTestPlanExecute record, @Param("example") StatisticsTestPlanExecuteExample example);

    int updateByExample(@Param("record") StatisticsTestPlanExecute record, @Param("example") StatisticsTestPlanExecuteExample example);

    int updateByPrimaryKeySelective(StatisticsTestPlanExecute record);

    int updateByPrimaryKey(StatisticsTestPlanExecute record);

    void bathInsertStatisticsTestPlanExecute(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> statisticsTestPlanExecuteList);

    int batchDeleteStatistics(@Param("StatisticsTestPlanExecuteList") List<StatisticsTestPlanExecute> StatisticsTestPlanExecuteList);
}