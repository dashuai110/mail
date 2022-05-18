package com.citc.reporting.service;

import com.citc.reporting.dao.entity.ApiSwaggerReport;
import com.citc.reporting.dao.entity.SwaggerReport;
import com.citc.reporting.dao.mapper.primary.ApiSwaggerReportMapper;
import com.citc.reporting.dao.mapper.secondary.SwaggerReportMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

@ExtendWith(MockitoExtension.class)
public class SwaggerServiceTest {

    @InjectMocks
    private SwaggerService swaggerService;

    @Mock
    private ApiSwaggerReportMapper apiSwaggerReportMapper;

    @Mock
    private SwaggerReportMapper swaggerReportMapper;

    @Test
    public void insert(){
        SwaggerReport swaggerReport = new SwaggerReport();
        swaggerReport.setCountApi("10");
        Mockito.when(apiSwaggerReportMapper.insert(Mockito.any(ApiSwaggerReport.class))).thenReturn(1);
        Mockito.when(swaggerReportMapper.insert(swaggerReport)).thenReturn(1);
//        ReflectionTestUtils.invokeMethod(swaggerService,"insert",swaggerReport);
        swaggerService.insert(swaggerReport);

    }


}
