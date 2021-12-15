package com.citc.reporting.service;

import com.citc.reporting.dao.entity.SwaggerReport;

import com.citc.reporting.dao.mapper.secondary.SwaggerReportMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

@Service
public class SwaggerService {
    @Resource
    SwaggerReportMapper swaggerReportMapper;
    @Transactional(rollbackFor = Exception.class)
    public int insert(SwaggerReport swaggerReport){
        return   swaggerReportMapper.insert(swaggerReport);
    }
}
