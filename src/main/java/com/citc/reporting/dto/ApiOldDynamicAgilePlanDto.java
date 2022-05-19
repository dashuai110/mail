package com.citc.reporting.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApiOldDynamicAgilePlanDto {
    /**统计再某个时间段项目下面包含多少个去重的测试用例接口个数(是测试计划下统计表即再测试计划下执行了多少去重测试用例接口个数)*/
    private  String apiCaseNum;
   /**统计再某个时间段项目下面包含多少个去重的测试用例接口个数(在某个项目下所有的去重的测试用例接口个数)*/
    private  String apiAllCaseNum;
    /**统计再某个时间段项目下面包含多少个去重的接口个数(是测试计划下统计表即再测试计划下执行了多少去重接口个数)*/
    private  String apiNum;
    /**统计再某个时间段项目下面包含多少个去重的接口个数(在某个项目下所有的去重的接口个数)*/
    private  String apiAllNum;
    /** 组织名字*/
    private  String organizationName;
   /**试计划数量*/
    private  String testPlanNum;
    /**场景数量*/
    private  String scenarioNum;
    /**接口覆盖率*/
    private  String coverageCount;

    /**接口未覆盖率*/
    private  String uncoverageCount;
}
