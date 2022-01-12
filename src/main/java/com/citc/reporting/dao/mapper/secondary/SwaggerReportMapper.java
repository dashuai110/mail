package com.citc.reporting.dao.mapper.secondary;

import com.citc.reporting.dao.entity.SwaggerReport;
import com.citc.reporting.dao.entity.SwaggerReportExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface SwaggerReportMapper {
    long countByExample(SwaggerReportExample example);

    int deleteByExample(SwaggerReportExample example);

    int deleteByPrimaryKey(String id);

    int insert(SwaggerReport record);

    int insertSelective(SwaggerReport record);

    List<SwaggerReport> selectByExample(SwaggerReportExample example);

    SwaggerReport selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") SwaggerReport record, @Param("example") SwaggerReportExample example);

    int updateByExample(@Param("record") SwaggerReport record, @Param("example") SwaggerReportExample example);

    int updateByPrimaryKeySelective(SwaggerReport record);

    int updateByPrimaryKey(SwaggerReport record);
}