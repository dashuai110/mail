package com.citc.reporting.dao.mapper.primary;

import com.citc.reporting.dao.entity.TestPlanApiCase;
import com.citc.reporting.dao.example.TestPlanApiCaseExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface TestPlanApiCaseMapper {
    long countByExample(TestPlanApiCaseExample example);

    int deleteByExample(TestPlanApiCaseExample example);

    int deleteByPrimaryKey(String id);

    int insert(TestPlanApiCase record);

    int insertSelective(TestPlanApiCase record);

    List<TestPlanApiCase> selectByExample(TestPlanApiCaseExample example);

    TestPlanApiCase selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") TestPlanApiCase record, @Param("example") TestPlanApiCaseExample example);

    int updateByExample(@Param("record") TestPlanApiCase record, @Param("example") TestPlanApiCaseExample example);

    int updateByPrimaryKeySelective(TestPlanApiCase record);

    int updateByPrimaryKey(TestPlanApiCase record);
}