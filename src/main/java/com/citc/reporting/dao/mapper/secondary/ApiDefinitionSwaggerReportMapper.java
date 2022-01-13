package com.citc.reporting.dao.mapper.secondary;

import com.citc.reporting.dao.entity.ApiDefinitionSwaggerReport;
import com.citc.reporting.dao.entity.ApiDefinitionSwaggerReportExample;
import java.util.List;

import com.citc.reporting.dto.ApiDefinitionDto;
import org.apache.ibatis.annotations.Param;

public interface ApiDefinitionSwaggerReportMapper {
    long countByExample(ApiDefinitionSwaggerReportExample example);

    int deleteByExample(ApiDefinitionSwaggerReportExample example);

    int deleteByPrimaryKey(Long id);

    int insert(ApiDefinitionSwaggerReport record);

    int insertSelective(ApiDefinitionSwaggerReport record);

    List<ApiDefinitionSwaggerReport> selectByExampleWithBLOBs(ApiDefinitionSwaggerReportExample example);

    List<ApiDefinitionSwaggerReport> selectByExample(ApiDefinitionSwaggerReportExample example);

    ApiDefinitionSwaggerReport selectByPrimaryKey(Long id);

    int updateByExampleSelective(@Param("record") ApiDefinitionSwaggerReport record, @Param("example") ApiDefinitionSwaggerReportExample example);

    int updateByExampleWithBLOBs(@Param("record") ApiDefinitionSwaggerReport record, @Param("example") ApiDefinitionSwaggerReportExample example);

    int updateByExample(@Param("record") ApiDefinitionSwaggerReport record, @Param("example") ApiDefinitionSwaggerReportExample example);

    int updateByPrimaryKeySelective(ApiDefinitionSwaggerReport record);

    int updateByPrimaryKeyWithBLOBs(ApiDefinitionSwaggerReport record);

    int updateByPrimaryKey(ApiDefinitionSwaggerReport record);

    void bathInsertStatisticsProjectInfo(@Param("statisticsProjectInfoList") List<ApiDefinitionSwaggerReport> statisticsProjectInfoList);

}