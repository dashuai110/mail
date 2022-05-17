package com.citc.reporting.dao.mapper.secondary;

import com.citc.reporting.dao.entity.ShrdcCollectionStatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dao.entity.ShrdcCollectionStatisticsTestPlanApiCaseExecuteExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface ShrdcCollectionStatisticsTestPlanApiCaseExecuteMapper {
    long countByExample(ShrdcCollectionStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByExample(ShrdcCollectionStatisticsTestPlanApiCaseExecuteExample example);

    int deleteByPrimaryKey(String id);

    int insert(ShrdcCollectionStatisticsTestPlanApiCaseExecute record);

    int insertSelective(ShrdcCollectionStatisticsTestPlanApiCaseExecute record);

    List<ShrdcCollectionStatisticsTestPlanApiCaseExecute> selectByExample(ShrdcCollectionStatisticsTestPlanApiCaseExecuteExample example);

    ShrdcCollectionStatisticsTestPlanApiCaseExecute selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") ShrdcCollectionStatisticsTestPlanApiCaseExecute record, @Param("example") ShrdcCollectionStatisticsTestPlanApiCaseExecuteExample example);

    int updateByExample(@Param("record") ShrdcCollectionStatisticsTestPlanApiCaseExecute record, @Param("example") ShrdcCollectionStatisticsTestPlanApiCaseExecuteExample example);

    int updateByPrimaryKeySelective(ShrdcCollectionStatisticsTestPlanApiCaseExecute record);

    int updateByPrimaryKey(ShrdcCollectionStatisticsTestPlanApiCaseExecute record);
}