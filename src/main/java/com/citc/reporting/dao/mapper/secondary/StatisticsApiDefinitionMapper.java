package com.citc.reporting.dao.mapper.secondary;

import com.citc.reporting.dao.entity.StatisticsApiDefinition;
import com.citc.reporting.dao.example.StatisticsApiDefinitionExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface StatisticsApiDefinitionMapper {
    long countByExample(StatisticsApiDefinitionExample example);

    int deleteByExample(StatisticsApiDefinitionExample example);

    int deleteByPrimaryKey(String id);

    int insert(StatisticsApiDefinition record);

    int insertSelective(StatisticsApiDefinition record);

    List<StatisticsApiDefinition> selectByExample(StatisticsApiDefinitionExample example);

    StatisticsApiDefinition selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") StatisticsApiDefinition record, @Param("example") StatisticsApiDefinitionExample example);

    int updateByExample(@Param("record") StatisticsApiDefinition record, @Param("example") StatisticsApiDefinitionExample example);

    int updateByPrimaryKeySelective(StatisticsApiDefinition record);

    int updateByPrimaryKey(StatisticsApiDefinition record);
}