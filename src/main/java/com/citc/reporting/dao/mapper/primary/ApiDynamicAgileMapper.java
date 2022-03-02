package com.citc.reporting.dao.mapper.primary;

import com.citc.reporting.dao.entity.ApiDynamicAgile;
import com.citc.reporting.dao.entity.ApiDynamicAgileExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface ApiDynamicAgileMapper {
    long countByExample(ApiDynamicAgileExample example);

    int deleteByExample(ApiDynamicAgileExample example);

    int deleteByPrimaryKey(String id);

    int insert(ApiDynamicAgile record);

    int insertSelective(ApiDynamicAgile record);

    List<ApiDynamicAgile> selectByExample(ApiDynamicAgileExample example);

    ApiDynamicAgile selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") ApiDynamicAgile record, @Param("example") ApiDynamicAgileExample example);

    int updateByExample(@Param("record") ApiDynamicAgile record, @Param("example") ApiDynamicAgileExample example);

    int updateByPrimaryKeySelective(ApiDynamicAgile record);

    int updateByPrimaryKey(ApiDynamicAgile record);
}