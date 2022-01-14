package com.citc.reporting.service;

import com.citc.reporting.dao.entity.*;
import com.citc.reporting.dao.mapper.primary.ApiDefinitionMapper;
import com.citc.reporting.dao.mapper.secondary.ApiDefinitionSwaggerReportMapper;
import com.citc.reporting.dao.mapper.secondary.SwaggerReportMapper;
import com.citc.reporting.dto.ApiDefinitionDto;
import com.google.common.collect.Lists;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
public class SwaggerimportinfoService {
    @Resource
    private ApiDefinitionMapper apiDefinitionMapper;
    @Resource
    private SwaggerReportMapper swaggerReportMapper;
    @Resource
    private ApiDefinitionSwaggerReportMapper apiDefinitionSwaggerReportMapper;

    private static final int BATH_INSERT_NUM = 100;
    @Transactional(rollbackFor = Exception.class)
    public void execute() {
        //先删除存量表内数据
        apiDefinitionSwaggerReportMapper.deleteByExample(null);
        //查询记录总数的表找到对应的关联id
        List<SwaggerReport> swaggerReports = swaggerReportMapper.selectByExample(null);
        for (SwaggerReport swaggerReport : swaggerReports) {
            List<ApiDefinitionSwaggerReport> apiDefinitionSwaggerReportList= new ArrayList<>();;

            List<ApiDefinition> apiDefinitionList=null;
            if (swaggerReport.getImportSwaggerId()!=null){
                ApiDefinitionExample apiDefinitionExample = new ApiDefinitionExample();
                apiDefinitionExample.createCriteria().andImportSwaggerIdEqualTo(swaggerReport.getImportSwaggerId());
               apiDefinitionList = apiDefinitionMapper.selectByExample(apiDefinitionExample);
            }
            if (apiDefinitionList != null) {
                for (ApiDefinition apiDefinition : apiDefinitionList) {
                    ApiDefinitionSwaggerReport apiDefinitionSwaggerReport = new ApiDefinitionSwaggerReport();
                    apiDefinitionSwaggerReport.setCreateTime(System.currentTimeMillis());
                    apiDefinitionSwaggerReport.setMethod(apiDefinition.getMethod());
                    apiDefinitionSwaggerReport.setImportSwaggerId(apiDefinition.getImportSwaggerId());
                    apiDefinitionSwaggerReport.setPath(apiDefinition.getPath());
                    apiDefinitionSwaggerReport.setProtocol(apiDefinition.getProtocol());
                    apiDefinitionSwaggerReport.setRequest(apiDefinition.getRequest());
                    apiDefinitionSwaggerReport.setResponse(apiDefinition.getResponse());
                    apiDefinitionSwaggerReport.setTriggered(swaggerReport.getTriggered());
                    apiDefinitionSwaggerReport.setType(swaggerReport.getType());
                    apiDefinitionSwaggerReport.setUpdateTime(System.currentTimeMillis());
                    apiDefinitionSwaggerReportList.add(apiDefinitionSwaggerReport);
                }
                //分批次批量入库
                if (CollectionUtils.isNotEmpty(apiDefinitionSwaggerReportList)) {
                    if (apiDefinitionSwaggerReportList.size() > BATH_INSERT_NUM) {
                        List<List<ApiDefinitionSwaggerReport>> apiDefinitionSwaggerReportListData = Lists.partition(apiDefinitionSwaggerReportList, BATH_INSERT_NUM);
                        for (List<ApiDefinitionSwaggerReport> statisticsProjectInfos : apiDefinitionSwaggerReportListData) {
                            apiDefinitionSwaggerReportMapper.bathInsertStatisticsProjectInfo(statisticsProjectInfos);
                        }
                    } else {
                        apiDefinitionSwaggerReportMapper.bathInsertStatisticsProjectInfo(apiDefinitionSwaggerReportList);
                    }
                }
            }
        }
    }
}
