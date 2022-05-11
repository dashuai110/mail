package com.citc.reporting.dao.mapper.secondary;

import com.citc.reporting.dao.entity.ApiCaseCountId;
import com.citc.reporting.dao.entity.ApiCaseCountIdExample;
import java.util.List;

import com.citc.reporting.dao.entity.StatisticsTestPlanApiCaseExecute;
import com.citc.reporting.dto.ApiCaseDto;
import com.citc.reporting.dto.ApiDefinitionDto;
import org.apache.ibatis.annotations.Param;

public interface ApiCaseCountIdMapper {
    long countByExample(ApiCaseCountIdExample example);

    int deleteByExample(ApiCaseCountIdExample example);

    int deleteByPrimaryKey(String id);

    int insert(ApiCaseCountId record);

    int insertSelective(ApiCaseCountId record);

    List<ApiCaseCountId> selectByExample(ApiCaseCountIdExample example);

    ApiCaseCountId selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") ApiCaseCountId record, @Param("example") ApiCaseCountIdExample example);

    int updateByExample(@Param("record") ApiCaseCountId record, @Param("example") ApiCaseCountIdExample example);

    int updateByPrimaryKeySelective(ApiCaseCountId record);

    int updateByPrimaryKey(ApiCaseCountId record);

    void bathInsertStatisticsProjectInfo(@Param("dtoList") List<ApiCaseDto> dtoList);

    List<ApiCaseCountId> selectByTime(@Param("projectIds")List<String> projectIds, @Param("startTime")Long startTime, @Param("endTime")Long endTime);

}