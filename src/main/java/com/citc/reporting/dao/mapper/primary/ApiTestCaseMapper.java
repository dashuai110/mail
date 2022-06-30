package com.citc.reporting.dao.mapper.primary;

import com.citc.reporting.dao.entity.ApiTestCase;
import com.citc.reporting.dao.example.ApiTestCaseExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface ApiTestCaseMapper {
    long countByExample(ApiTestCaseExample example);

    int deleteByExample(ApiTestCaseExample example);

    int deleteByPrimaryKey(String id);

    int insert(ApiTestCase record);

    int insertSelective(ApiTestCase record);

    List<ApiTestCase> selectByExampleWithBLOBs(ApiTestCaseExample example);

    List<ApiTestCase> selectByExample(ApiTestCaseExample example);

    List<ApiTestCase> selectByapiCaseId( String apiCaseId);


    List<ApiTestCase> selectAllProjectId( String projectId);

    ApiTestCase selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") ApiTestCase record, @Param("example") ApiTestCaseExample example);

    int updateByExampleWithBLOBs(@Param("record") ApiTestCase record, @Param("example") ApiTestCaseExample example);

    int updateByExample(@Param("record") ApiTestCase record, @Param("example") ApiTestCaseExample example);

    int updateByPrimaryKeySelective(ApiTestCase record);

    int updateByPrimaryKeyWithBLOBs(ApiTestCase record);

    int updateByPrimaryKey(ApiTestCase record);

    Integer apiTestcaseCount(@Param("projectId")String projectId);

    List<ApiTestCase> countProtocolByAll();
}
