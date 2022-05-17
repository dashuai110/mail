package com.citc.reporting.dao.mapper.secondary;

import com.citc.reporting.dao.entity.NetCollectionStatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.NetCollectionStatisticsTestPlanApiCaseExecuteExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface NetCollectionStatisticsTestPlanApiCaseExecuteMapper {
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
}