package com.citc.reporting.dao.mapper.secondary;

import com.citc.reporting.dao.entity.StatisticsTestPlan;
import com.citc.reporting.dao.example.StatisticsTestPlanExample;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface StatisticsTestPlanMapper {

    long countByExample(StatisticsTestPlanExample example);

    int deleteByExample(StatisticsTestPlanExample example);

    int deleteByPrimaryKey(String id);

    int insert(StatisticsTestPlan record);

    int insertSelective(StatisticsTestPlan record);

    List<StatisticsTestPlan> selectByExample(StatisticsTestPlanExample example);

    StatisticsTestPlan selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") StatisticsTestPlan record, @Param("example") StatisticsTestPlanExample example);

    int updateByExample(@Param("record") StatisticsTestPlan record, @Param("example") StatisticsTestPlanExample example);

    int updateByPrimaryKeySelective(StatisticsTestPlan record);

    int updateByPrimaryKey(StatisticsTestPlan record);

    void bathInsertStatisticsTestPlan(@Param("statisticsTestPlanList") List<StatisticsTestPlan> statisticsTestPlanList);

}
