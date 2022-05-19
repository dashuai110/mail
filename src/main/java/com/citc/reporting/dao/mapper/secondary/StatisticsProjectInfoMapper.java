package com.citc.reporting.dao.mapper.secondary;

import com.citc.reporting.dao.entity.StatisticsProjectInfo;
import com.citc.reporting.dao.entity.StatisticsProjectInfoExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface StatisticsProjectInfoMapper {
    long countByExample(StatisticsProjectInfoExample example);

    int deleteByExample(StatisticsProjectInfoExample example);

    int deleteByPrimaryKey(String id);

    int insert(StatisticsProjectInfo record);

    int insertSelective(StatisticsProjectInfo record);

    List<StatisticsProjectInfo> selectByExample(StatisticsProjectInfoExample example);

    StatisticsProjectInfo selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") StatisticsProjectInfo record, @Param("example") StatisticsProjectInfoExample example);

    int updateByExample(@Param("record") StatisticsProjectInfo record, @Param("example") StatisticsProjectInfoExample example);

    int updateByPrimaryKeySelective(StatisticsProjectInfo record);

    int updateByPrimaryKey(StatisticsProjectInfo record);

    void bathInsertStatisticsProjectInfo(@Param("statisticsProjectInfoList") List<StatisticsProjectInfo> statisticsProjectInfoList);
    List<StatisticsProjectInfo>  listByProjectds(@Param("projectIds")List<String> projectIds);
}