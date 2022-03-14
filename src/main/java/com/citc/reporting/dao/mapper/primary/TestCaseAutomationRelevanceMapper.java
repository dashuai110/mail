package com.citc.reporting.dao.mapper.primary;

import com.citc.reporting.dao.entity.TestCaseAutomationRelevance;
import com.citc.reporting.dao.entity.TestCaseAutomationRelevanceExample;
import java.util.List;

import com.citc.reporting.dao.entity.TfsTestAssociated;
import org.apache.ibatis.annotations.Param;

public interface TestCaseAutomationRelevanceMapper {
    long countByExample(TestCaseAutomationRelevanceExample example);

    int deleteByExample(TestCaseAutomationRelevanceExample example);

    int deleteByPrimaryKey(String id);

    int insert(TestCaseAutomationRelevance record);

    int insertSelective(TestCaseAutomationRelevance record);

    List<TestCaseAutomationRelevance> selectByExample(TestCaseAutomationRelevanceExample example);

    TestCaseAutomationRelevance selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") TestCaseAutomationRelevance record, @Param("example") TestCaseAutomationRelevanceExample example);

    int updateByExample(@Param("record") TestCaseAutomationRelevance record, @Param("example") TestCaseAutomationRelevanceExample example);

    int updateByPrimaryKeySelective(TestCaseAutomationRelevance record);

    int updateByPrimaryKey(TestCaseAutomationRelevance record);
    void bathInsertStatisticsProjectInfo(@Param("statisticsProjectInfoList") List<TestCaseAutomationRelevance> statisticsProjectInfoList);
}