package com.citc.reporting.dao.mapper.secondary;

import com.citc.reporting.dao.entity.NetpdCollectionStatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.NetpdCollectionStatisticsTestPlanApiCaseExecuteExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface NetpdCollectionStatisticsTestPlanApiCaseExecuteMapper {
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
}