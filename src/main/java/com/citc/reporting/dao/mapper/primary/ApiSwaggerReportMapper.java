package com.citc.reporting.dao.mapper.primary;

import com.citc.reporting.dao.entity.ApiSwaggerReport;
import com.citc.reporting.dao.entity.ApiSwaggerReportExample;
import java.util.List;

import com.citc.reporting.dao.entity.SwaggerReport;
import org.apache.ibatis.annotations.Param;

public interface ApiSwaggerReportMapper {
    long countByExample(ApiSwaggerReportExample example);

    int deleteByExample(ApiSwaggerReportExample example);

    int deleteByPrimaryKey(Long id);

    int insert(ApiSwaggerReport record);

    int insertSelective(ApiSwaggerReport record);

    List<ApiSwaggerReport> selectByExample(ApiSwaggerReportExample example);

    ApiSwaggerReport selectByPrimaryKey(Long id);

    int updateByExampleSelective(@Param("record") ApiSwaggerReport record, @Param("example") ApiSwaggerReportExample example);

    int updateByExample(@Param("record") ApiSwaggerReport record, @Param("example") ApiSwaggerReportExample example);

    int updateByPrimaryKeySelective(ApiSwaggerReport record);

    int updateByPrimaryKey(ApiSwaggerReport record);

    //第一次同步更新
    void bathInsertStatisticsProjectInfo(@Param("statisticsProjectInfoList") List<SwaggerReport> statisticsProjectInfoList);
}