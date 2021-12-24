package com.citc.reporting.service;

import com.citc.reporting.dao.entity.*;
import com.citc.reporting.dao.example.ApiDefinitionExample;
import com.citc.reporting.dao.example.ApiScenarioExample;
import com.citc.reporting.dao.example.ApiTestCaseExample;
import com.citc.reporting.dao.example.LoadTestExample;
import com.citc.reporting.dao.example.TestCaseExample;
import com.citc.reporting.dao.example.TestPlanExample;
import com.citc.reporting.dao.mapper.primary.*;
import com.citc.reporting.dao.mapper.secondary.StatisticsProjectInfoMapper;
import com.citc.reporting.dao.mapper.secondary.TfsTestAssociatedMapper;
import com.citc.reporting.dto.ApiDataCountDTO;
import com.citc.reporting.dto.ProjectDTO;
import com.google.common.collect.Lists;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.text.DecimalFormat;
import java.util.*;

@Slf4j
@Service
public class StatisticsProjectInfoService {

    @Resource
    private StatisticsProjectInfoMapper statisticsProjectInfoMapper;

    @Resource
    private ProjectMapper projectMapper;

    @Resource
    private TestPlanMapper testPlanMapper;

    @Resource
    private LoadTestMapper loadTestMapper;

    @Resource
    private TestCaseMapper testCaseMapper;

    @Resource
    private ApiTestCaseMapper apiTestCaseMapper;
    @Resource
    private TfsTestAssociatedMapper tfsTestAssociatedMapper;
    @Resource
    private ExtApiDefinitionMapper  extApiDefinitionMapper;
    @Resource
    private ApiScenarioMapper apiScenarioMapper;

    @Resource
    private WorkspaceMapper workspaceMapper;

    @Resource
    private OrganizationMapper organizationMapper;

    @Resource
    private ApiDefinitionMapper apiDefinitionMapper;

    private static final int BATH_INSERT_NUM = 100;

    /**
     * 未覆盖
     */
    private long uncoverageCount = 0;
    /**
     * 已覆盖
     */
    private long coverageCount = 0;
    /**
     * 每日统计-项目信息
     */
    @Transactional(rollbackFor = Exception.class)
    public void execute() {
        //先删除存量表内数据
        ApiDataCountDTO apiCountResult = new ApiDataCountDTO();
        statisticsProjectInfoMapper.deleteByExample(null);
        tfsTestAssociatedMapper.deleteByExample(null);
        //查询所有项目及对应的组织名称
        List<ProjectDTO> projectList = new ArrayList<>();
        List<Project> projects = projectMapper.selectByExample(null);
        //获取所有工作空间
        Map<String,String> workspaceMap = new HashMap<>();
        Map<String,String> workspaceMaptfsProject = new HashMap<>();
        Map<String,String> workspacCollectionName = new HashMap<>();
        Map<String,String> workspaceName = new HashMap<>();
        List<Workspace> workspaces = workspaceMapper.selectByExample(null);
        for (Workspace workspace : workspaces) {
            workspaceMap.put(workspace.getId(),workspace.getOrganizationId());
            workspaceMaptfsProject.put(workspace.getId(),workspace.getTfsProjectId());
            workspacCollectionName.put(workspace.getId(),workspace.getTfsCollectionName());
            workspaceName.put(workspace.getId(),workspace.getName());
        }
        //获取所有组织
        Map<String,String> organizationMap = new HashMap<>();
        Map<String,String> organizationMapName = new HashMap<>();
        List<Organization> organizations = organizationMapper.selectByExample(null);
        for (Organization organization : organizations) {
            organizationMapName.put(organization.getId(),organization.getName());
            organizationMap.put(organization.getId(),String.valueOf(organization.getTfsId()));
        }
        //根据项目id 查询项目对应的组织名称 以project维度去新增
        for (Project project : projects) {
            String organizationId = workspaceMap.get(project.getWorkspaceId());
//            String tfsProjectId=workspaceMaptfsProject.get(project.getWorkspaceId());
            String tfsProjectId=" ";
            String tfsCollectionName=" ";
            Workspace workspacesid = workspaceMapper.selectByPrimaryKey(project.getWorkspaceId());
            if (workspacesid!=null){
                 tfsProjectId=workspacesid.getTfsProjectId();
                 tfsCollectionName=workspacesid.getTfsCollectionName();
            }
//            String tfsCollectionName=workspacCollectionName.get(project.getWorkspaceId());
            log.info(project.getName()+"对应的tfsCollectionName"+tfsCollectionName+" "+tfsProjectId);
            String tfsProjectName=workspaceName.get(project.getWorkspaceId());
            String organizationName = organizationMapName.get(organizationId);
            String tfsorizationid=organizationMap.get(organizationId);
            ProjectDTO projectDTO = new ProjectDTO();
            projectDTO.setId(project.getId());
            List<ApiDataCountResult> countResultByApiCoverageList = extApiDefinitionMapper.countApiCoverageByProjectID(project.getId());
            if (countResultByApiCoverageList!=null){
                try {
                    for (ApiDataCountResult countResult : countResultByApiCoverageList) {
                        if("coverage".equals(countResult.getGroupField())){
                            this.coverageCount+= countResult.getCountNumber();
                        }else if("uncoverage".equals(countResult.getGroupField())){
                            this.uncoverageCount+= countResult.getCountNumber();
                        }
                    }
                    log.info(project.getName()+"覆盖率"+coverageCount+"未覆盖数"+uncoverageCount+"%"+project.getId());
                    long allCount = coverageCount+uncoverageCount;
                    if(allCount!=0){
                        float coverageRageNumber =(float)coverageCount*100/allCount;
                        DecimalFormat df = new DecimalFormat("0.0");
                        projectDTO.setCoverageRage(df.format(coverageRageNumber)+"%");
                        projectDTO.setCoverageCount(String.valueOf(coverageCount));
                        projectDTO.setUncoverageCount(String.valueOf(uncoverageCount));
                        log.info(project.getName()+"项目下统计的覆盖率"+df.format(coverageRageNumber)+"%"+project.getId());
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }

            }
            projectDTO.setTfsCollectionName(tfsCollectionName);
            projectDTO.setTfsProjectId(tfsProjectId);
            projectDTO.setTfsProjectName(tfsProjectName);
            projectDTO.setName(project.getName());
            projectDTO.setOrganizationName(organizationName);
            projectDTO.setOrganizationId(organizationId);
            projectDTO.setWorkspaceId(project.getWorkspaceId());
            projectDTO.setTfsorizationId(tfsorizationid);
            projectList.add(projectDTO);

            coverageCount=0;
            uncoverageCount=0;
        }

        List<StatisticsProjectInfo> statisticsProjectInfoList = new ArrayList<>();
        List<TfsTestAssociated> listproject=new ArrayList<>();
        //将所有项目信息储存到 统计项目信息表中
        for (ProjectDTO projectDTO : projectList) {
            StatisticsProjectInfo statisticsProjectInfo = new StatisticsProjectInfo();
            TfsTestAssociated tfsTestAssociated=new TfsTestAssociated();
            tfsTestAssociated.setId(UUID.randomUUID().toString());
            tfsTestAssociated.setOrganizationId(projectDTO.getOrganizationId());
            tfsTestAssociated.setOrganizationName(projectDTO.getOrganizationName());
            tfsTestAssociated.setProjectId(projectDTO.getId());
            tfsTestAssociated.setWorspaceId(projectDTO.getWorkspaceId());
            tfsTestAssociated.setProjectName(projectDTO.getTfsProjectName());
            tfsTestAssociated.setTfsProjectId(projectDTO.getTfsProjectId());
            tfsTestAssociated.setTfsOrizationId(projectDTO.getTfsorizationId());
            //主键用项目ID
            statisticsProjectInfo.setId(projectDTO.getId());
            //存项目名称
            statisticsProjectInfo.setProjectName(projectDTO.getName());
            //存组织名称
            statisticsProjectInfo.setOrganizationName(projectDTO.getOrganizationName());
            statisticsProjectInfo.setCoverageRage(projectDTO.getCoverageRage());
            statisticsProjectInfo.setCoverageCount(projectDTO.getCoverageCount());
            statisticsProjectInfo.setUncoverageCount(projectDTO.getUncoverageCount());
            //存项目id和组织id.
            statisticsProjectInfo.setProjectId(projectDTO.getId());
            //tfs工作空间维度对应的projectname,projectid
            statisticsProjectInfo.setTfsProjectId(projectDTO.getTfsProjectId());
            statisticsProjectInfo.setTfsCollectionName(projectDTO.getTfsCollectionName());
            statisticsProjectInfo.setTfsProjectName(projectDTO.getTfsProjectName());
//            statisticsProjectInfo.setTfsCollectionName(projectDTO.get);
            statisticsProjectInfo.setOrganizationId(projectDTO.getOrganizationId());
            //存测试计划数量
            TestPlanExample testPlanExample = new TestPlanExample();
            testPlanExample.createCriteria().andProjectIdEqualTo(projectDTO.getId());
            long testPlanNum = testPlanMapper.countByExample(testPlanExample);
            statisticsProjectInfo.setTestPlanNum((int) testPlanNum);
            //存性能测试用例数量
            LoadTestExample loadTestExample = new LoadTestExample();
            loadTestExample.createCriteria().andProjectIdEqualTo(projectDTO.getId());
            long loadTestNum = loadTestMapper.countByExample(loadTestExample);
            statisticsProjectInfo.setLoadTestNum((int) loadTestNum);
            //存功能-测试用例数量
            TestCaseExample testCaseExample = new TestCaseExample();
            testCaseExample.createCriteria().andProjectIdEqualTo(projectDTO.getId());
            long testCaseNum = testCaseMapper.countByExample(testCaseExample);
            statisticsProjectInfo.setTestCaseNum((int) testCaseNum);
            //存接口用例数量
            ApiTestCaseExample apiTestCaseExample = new ApiTestCaseExample();
            apiTestCaseExample.createCriteria().andProjectIdEqualTo(projectDTO.getId());
            long apiTestCaseNum = apiTestCaseMapper.countByExample(apiTestCaseExample);
            statisticsProjectInfo.setApiCaseNum((int) apiTestCaseNum);
            //存场景数量
            ApiScenarioExample apiScenarioExample = new ApiScenarioExample();
            apiScenarioExample.createCriteria().andProjectIdEqualTo(projectDTO.getId()).andStatusNotEqualTo("Trash");
            long apiScenarioNum = apiScenarioMapper.countByExample(apiScenarioExample);
            statisticsProjectInfo.setScenarioNum((int) apiScenarioNum);
            //存接口数量
            ApiDefinitionExample apiDefinitionExample = new ApiDefinitionExample();
            apiDefinitionExample.createCriteria().andProjectIdEqualTo(projectDTO.getId()).andStatusNotEqualTo("Trash");
            long apiDefinitionNum = apiDefinitionMapper.countByExample(apiDefinitionExample);
            statisticsProjectInfo.setApiDefinitionNum((int) apiDefinitionNum);
            //添加这条数据到集合中
            statisticsProjectInfoList.add(statisticsProjectInfo);
            listproject.add(tfsTestAssociated);
        }
        //分批次批量入库
        if (CollectionUtils.isNotEmpty(statisticsProjectInfoList)){
            if (statisticsProjectInfoList.size()>BATH_INSERT_NUM){
                List<List<StatisticsProjectInfo>> partitionList = Lists.partition(statisticsProjectInfoList, BATH_INSERT_NUM);
                for (List<StatisticsProjectInfo> statisticsProjectInfos : partitionList) {
                    statisticsProjectInfoMapper.bathInsertStatisticsProjectInfo(statisticsProjectInfos);
                }
            }else {
                statisticsProjectInfoMapper.bathInsertStatisticsProjectInfo(statisticsProjectInfoList);
            }
        }

        if (CollectionUtils.isNotEmpty(listproject)){
            if (listproject.size()>BATH_INSERT_NUM){
                List<List<TfsTestAssociated>> partitionList = Lists.partition(listproject, BATH_INSERT_NUM);
                for (List<TfsTestAssociated> statisticsProjectInfos : partitionList) {
                    tfsTestAssociatedMapper.bathInsertStatisticsProjectInfo(statisticsProjectInfos);
                }
            }else {
                tfsTestAssociatedMapper.bathInsertStatisticsProjectInfo(listproject);
            }
        }
    }

}
