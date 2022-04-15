package com.citc.reporting.dao.mapper.primary;


import java.util.List;

import com.citc.reporting.dao.entity.TestCaseRelevance;
import com.citc.reporting.dao.entity.TestCaseRelevanceExample;
import org.apache.ibatis.annotations.Param;

public interface TestCaseRelevanceMapper {
    long countByExample(TestCaseRelevanceExample example);

    int deleteByExample(TestCaseRelevanceExample example);

    int deleteByPrimaryKey(String id);

    int insert(TestCaseRelevance record);

    int insertSelective(TestCaseRelevance record);

    List<TestCaseRelevance> selectByExample(TestCaseRelevanceExample example);

    TestCaseRelevance selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") TestCaseRelevance record, @Param("example") TestCaseRelevanceExample example);

    int updateByExample(@Param("record") TestCaseRelevance record, @Param("example") TestCaseRelevanceExample example);

    int updateByPrimaryKeySelective(TestCaseRelevance record);

    int updateByPrimaryKey(TestCaseRelevance record);

    void bathInsertStatisticsProjectInfo(List<TestCaseRelevance> testCaseRelevanceList);
}