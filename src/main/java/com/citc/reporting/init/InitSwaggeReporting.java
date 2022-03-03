//package com.citc.reporting.init;
//
//import com.citc.reporting.dao.entity.ApiSwaggerReport;
//import com.citc.reporting.dao.entity.SwaggerReport;
//import com.citc.reporting.dao.mapper.primary.ApiSwaggerReportMapper;
//import com.citc.reporting.dao.mapper.secondary.SwaggerReportMapper;
//import com.citc.reporting.service.TestPlanExecuteService;
//import org.springframework.beans.BeanUtils;
//import org.springframework.boot.ApplicationArguments;
//import org.springframework.boot.ApplicationRunner;
//import org.springframework.core.annotation.Order;
//import org.springframework.stereotype.Component;
//
//import javax.annotation.Resource;
//import java.util.List;
//
//@Component
//@Order(2)
//public class InitSwaggeReporting implements ApplicationRunner {
//    @Resource
//    ApiSwaggerReportMapper apiSwaggerReportMapper;
//    @Resource
//    SwaggerReportMapper swaggerReportMapper;
//    @Resource
//    private TestPlanExecuteService testPlanExecuteService;
//    @Override
//    public void run(ApplicationArguments args) throws Exception {
//        //初始化把原来的数据同步过去
//        initSwaggerData();
//    }
//
//    private void initSwaggerData() {
//
//        testPlanExecuteService.saveResult("528364b9-912a-4ec5-9817-adeb7fe77d2d");
//        testPlanExecuteService.saveDynamicAgile("528364b9-912a-4ec5-9817-adeb7fe77d2d");
//        List<ApiSwaggerReport> apiSwaggerReportList= apiSwaggerReportMapper.selectByExample(null);
//        List<SwaggerReport> list= swaggerReportMapper.selectByExample(null);
//        ApiSwaggerReport apiSwaggerReport= new ApiSwaggerReport();
//        BeanUtils.copyProperties(list.get(0), apiSwaggerReport);
//        apiSwaggerReportMapper.insert(apiSwaggerReport);
//        if (apiSwaggerReportList.size()==0)
//        {
////            List<SwaggerReport> list= swaggerReportMapper.selectByExample(null);
////             apiSwaggerReportMapper.bathInsertStatisticsProjectInfo(list);
//        }
//    }
//}
//
//
//
