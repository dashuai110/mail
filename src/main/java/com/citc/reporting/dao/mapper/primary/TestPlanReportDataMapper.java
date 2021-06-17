package com.citc.reporting.dao.mapper.primary;

import com.citc.reporting.dao.entity.TestPlanReportData;
import com.citc.reporting.dao.example.TestPlanReportDataExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface TestPlanReportDataMapper {
    long countByExample(TestPlanReportDataExample example);

    int deleteByExample(TestPlanReportDataExample example);

    int deleteByPrimaryKey(String id);

    int insert(TestPlanReportData record);

    int insertSelective(TestPlanReportData record);

    List<TestPlanReportData> selectByExampleWithBLOBs(TestPlanReportDataExample example);

    List<TestPlanReportData> selectByExample(TestPlanReportDataExample example);

    TestPlanReportData selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") TestPlanReportData record, @Param("example") TestPlanReportDataExample example);

    int updateByExampleWithBLOBs(@Param("record") TestPlanReportData record, @Param("example") TestPlanReportDataExample example);

    int updateByExample(@Param("record") TestPlanReportData record, @Param("example") TestPlanReportDataExample example);

    int updateByPrimaryKeySelective(TestPlanReportData record);

    int updateByPrimaryKeyWithBLOBs(TestPlanReportData record);

    int updateByPrimaryKey(TestPlanReportData record);
}
