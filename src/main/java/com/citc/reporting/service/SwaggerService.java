package com.citc.reporting.service;

import com.citc.reporting.dao.entity.ApiSwaggerReport;
import com.citc.reporting.dao.entity.SwaggerReport;
import com.citc.reporting.dao.mapper.primary.ApiSwaggerReportMapper;
import com.citc.reporting.dao.mapper.secondary.SwaggerReportMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

@Service
public class SwaggerService {
    @Resource
    SwaggerReportMapper swaggerReportMapper;

    @Resource
    ApiSwaggerReportMapper apiSwaggerReportMapper;

    @Transactional(rollbackFor = Exception.class)
    public int insert(SwaggerReport swaggerReport){
        ApiSwaggerReport apiSwaggerReport= new ApiSwaggerReport();
        BeanUtils.copyProperties(swaggerReport, apiSwaggerReport);
        if (!" ".equals(swaggerReport.getCountApi())&&swaggerReport.getCountApi()!=null){
            apiSwaggerReport.setCountApi(Integer.valueOf(swaggerReport.getCountApi()));
        }
        apiSwaggerReportMapper.insert(apiSwaggerReport);
        return   swaggerReportMapper.insert(swaggerReport);
    }

}
