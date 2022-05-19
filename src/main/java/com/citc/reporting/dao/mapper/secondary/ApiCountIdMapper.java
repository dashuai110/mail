package com.citc.reporting.dao.mapper.secondary;

import com.citc.reporting.dao.entity.ApiCountId;
import com.citc.reporting.dao.entity.ApiCountIdExample;
import java.util.List;

import com.citc.reporting.dao.entity.StatisticsTestPlanExecute;
import com.citc.reporting.dao.entity.TfsTestAssociated;
import com.citc.reporting.dto.ApiDefinitionDto;
import org.apache.ibatis.annotations.Param;

public interface ApiCountIdMapper {
    long countByExample(ApiCountIdExample example);

    int deleteByExample(ApiCountIdExample example);

    int deleteByPrimaryKey(String id);

    int insert(ApiCountId record);

    int insertSelective(ApiCountId record);

    List<ApiCountId> selectByExample(ApiCountIdExample example);

    ApiCountId selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") ApiCountId record, @Param("example") ApiCountIdExample example);

    int updateByExample(@Param("record") ApiCountId record, @Param("example") ApiCountIdExample example);

    int updateByPrimaryKeySelective(ApiCountId record);

    int updateByPrimaryKey(ApiCountId record);

    void bathInsertStatisticsProjectInfo(@Param("statisticsProjectInfoList") List<ApiDefinitionDto> statisticsProjectInfoList);
    List<ApiCountId> selectByTime(@Param("projectIds")List<String> projectIds, @Param("startTime")Long startTime, @Param("endTime")Long endTime);

}