package com.citc.reporting.service;

import com.citc.reporting.dao.entity.*;
import com.citc.reporting.dao.mapper.primary.ApiDefinitionMapper;
import com.citc.reporting.dao.mapper.secondary.ApiDefinitionSwaggerReportMapper;
import com.citc.reporting.dao.mapper.secondary.SwaggerReportMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@ExtendWith(MockitoExtension.class)
public class SwaggerimportinfoServiceTest {
    @InjectMocks
    private SwaggerimportinfoService swaggerimportinfoService;
    @Mock
    private ApiDefinitionMapper apiDefinitionMapper;
    @Mock
    private SwaggerReportMapper swaggerReportMapper;
    @Mock
    private ApiDefinitionSwaggerReportMapper apiDefinitionSwaggerReportMapper;

    @Mock
    private ApiDefinitionExample apiDefinitionExample;
    @Test
    public void addTestPlanApiCaseExecute(){
        List<ApiDefinition> apiDefinitionList=new ArrayList<>();
        ApiDefinition apiDefinition=new ApiDefinition();
        apiDefinition.setCreateTime(System.currentTimeMillis());
        apiDefinition.setId("id");
        apiDefinitionList.add(apiDefinition);
        SwaggerReport swaggerReport = new SwaggerReport();
        swaggerReport.setCountApi("10");
        swaggerReport.setImportSwaggerId("importswaggerId");
        List<SwaggerReport> swaggerReports = new ArrayList<>();
        swaggerReports.add(swaggerReport);
        Mockito.when(swaggerReportMapper.selectByExample(null)).thenReturn(swaggerReports);
        ApiDefinitionExample apiDefinitionExample = new ApiDefinitionExample();
        apiDefinitionExample.createCriteria().andImportSwaggerIdEqualTo(swaggerReport.getImportSwaggerId());
//        Mockito.when(apiDefinitionMapper.selectByExample(apiDefinitionExample)).thenReturn(apiDefinitionList);
        swaggerimportinfoService.execute();

    }
}
