package com.citc.reporting.service;

import io.metersphere.base.domain.StatisticsProjectInfo;
import io.metersphere.base.mapperdb2.StatisticsProjectInfoMapper;
import io.metersphere.controller.RemoteResult;
import io.metersphere.dto.ProjectDTO;
import io.metersphere.performance.service.PerformanceTestService;
import io.metersphere.remoteapi.apitest.service.RemoteApiAutomationService;
import io.metersphere.remoteapi.apitest.service.RemoteApiTestCaseService;
import io.metersphere.track.service.TestCaseService;
import io.metersphere.track.service.TestPlanService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

@Service
@Transactional(rollbackFor = Exception.class)
public class StatisticsProjectInfoService {

    /**
     * 项目表
     */
    @Resource
    private ProjectService projectService;
    /**
     * 功能测试
     */
    @Resource
    private TestCaseService testCaseService;
    /**
     * 测试计划
     */
    @Resource
    private TestPlanService testPlanService;
    /**
     * 性能测试
     */
    @Resource
    private PerformanceTestService performanceTestService;
    /**
     * api接口测试
     */
    @Resource
    private RemoteApiTestCaseService remoteApiTestCaseService;
    /**
     * 场景测试 / 自动化测试
     */
    @Resource
    private RemoteApiAutomationService remoteApiAutomationService;
    /**
     * 项目表
     */
    @Resource
    private StatisticsProjectInfoMapper statisticsProjectInfoMapper;

    /**
     * 每日统计-项目信息
     */
    public void execute() {
        //先删除存量表内数据
        statisticsProjectInfoMapper.deleteByExample(null);
        List<ProjectDTO> projectList = projectService.getAllProjectAndOrganization();
        for (ProjectDTO projectDTO : projectList) {
            StatisticsProjectInfo projectInfo = new StatisticsProjectInfo();
            //统计项目信息表主键采用项目id
            projectInfo.setId(projectDTO.getId());
            //设置项目名称
            projectInfo.setProjectName(projectDTO.getName());
            //设置处室名称
            projectInfo.setOrganizationName(projectDTO.getOrganizationName());
            //设置测试计划数
            Integer testPlanNum = testPlanService.getTestPlanNumByProjectId(projectDTO.getId());
            projectInfo.setTestPlanNum(testPlanNum);
            //设置性能测试用例数
            Integer loadTestNum = performanceTestService.getLoadTestNumByProjectId(projectDTO.getId());
            projectInfo.setLoadTestNum(loadTestNum);
            //设置功能用例数
            Integer testCaseNum = testCaseService.getTestCaseNumByProjectId(projectDTO.getId());
            projectInfo.setTestCaseNum(testCaseNum);
            //设置接口用例数
            RemoteResult<Integer> apiTestCaseNumRemoteResult = remoteApiTestCaseService.getApiTestCaseNumByProjectId(projectDTO.getId());
            projectInfo.setApiCaseNum(apiTestCaseNumRemoteResult.getData());
            //设置场景数
            RemoteResult<Integer> apiScenarioNumRemoteResult = remoteApiAutomationService.getApiScenarioNumByProjectId(projectDTO.getId());
            projectInfo.setScenarioNum(apiScenarioNumRemoteResult.getData());
            //插入该条数据
            statisticsProjectInfoMapper.insertSelective(projectInfo);
        }
    }
}
