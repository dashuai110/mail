package com.citc.reporting.dao.mapper.secondary;

import com.citc.reporting.dao.entity.NetpdWcollectionStatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.NetpdWcollectionStatisticsTestPlanApiCaseExecuteExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface NetpdWcollectionStatisticsTestPlanApiCaseExecuteMapper {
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
}