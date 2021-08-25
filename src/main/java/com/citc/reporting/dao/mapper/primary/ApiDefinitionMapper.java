package com.citc.reporting.dao.mapper.primary;

import com.citc.reporting.dao.entity.ApiDefinition;
import com.citc.reporting.dao.example.ApiDefinitionExample;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ApiDefinitionMapper {
    long countByExample(ApiDefinitionExample example);

    int deleteByExample(ApiDefinitionExample example);

    int deleteByPrimaryKey(String id);

    int insert(ApiDefinition record);

    int insertSelective(ApiDefinition record);

    List<ApiDefinition> selectByExampleWithBLOBs(ApiDefinitionExample example);

    List<ApiDefinition> selectByExample(ApiDefinitionExample example);

    ApiDefinition selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") ApiDefinition record, @Param("example") ApiDefinitionExample example);

    int updateByExampleWithBLOBs(@Param("record") ApiDefinition record, @Param("example") ApiDefinitionExample example);

    int updateByExample(@Param("record") ApiDefinition record, @Param("example") ApiDefinitionExample example);

    int updateByPrimaryKeySelective(ApiDefinition record);

    int updateByPrimaryKeyWithBLOBs(ApiDefinition record);

    int updateByPrimaryKey(ApiDefinition record);
}