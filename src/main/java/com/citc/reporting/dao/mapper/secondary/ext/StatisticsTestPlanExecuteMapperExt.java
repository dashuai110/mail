package com.citc.reporting.dao.mapper.secondary.ext;

import com.citc.reporting.dao.entity.StatisticsTestPlanExecute;
import com.citc.reporting.dao.entity.StatisticsTestPlanExecuteExample;

import java.util.List;

public interface StatisticsTestPlanExecuteMapperExt {
    List<StatisticsTestPlanExecute> selectByExample(StatisticsTestPlanExecuteExample example);
}
