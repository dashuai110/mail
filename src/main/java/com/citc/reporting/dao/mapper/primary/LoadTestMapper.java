package com.citc.reporting.dao.mapper.primary;

import com.citc.reporting.dao.entity.LoadTest;
import com.citc.reporting.dao.example.LoadTestExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface LoadTestMapper {
    long countByExample(LoadTestExample example);

    int deleteByExample(LoadTestExample example);

    int deleteByPrimaryKey(String id);

    int insert(LoadTest record);

    int insertSelective(LoadTest record);

    List<LoadTest> selectByExampleWithBLOBs(LoadTestExample example);

    List<LoadTest> selectByExample(LoadTestExample example);

    LoadTest selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") LoadTest record, @Param("example") LoadTestExample example);

    int updateByExampleWithBLOBs(@Param("record") LoadTest record, @Param("example") LoadTestExample example);

    int updateByExample(@Param("record") LoadTest record, @Param("example") LoadTestExample example);

    int updateByPrimaryKeySelective(LoadTest record);

    int updateByPrimaryKeyWithBLOBs(LoadTest record);

    int updateByPrimaryKey(LoadTest record);
}
