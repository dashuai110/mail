package com.citc.reporting.dao.mapper.secondary;

import com.citc.reporting.dao.entity.StatisticsProjectInfo;
import com.citc.reporting.dao.entity.TfsTestAssociated;
import com.citc.reporting.dao.entity.TfsTestAssociatedExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface TfsTestAssociatedMapper {
    long countByExample(TfsTestAssociatedExample example);

    int deleteByExample(TfsTestAssociatedExample example);

    int deleteByPrimaryKey(String id);

    int insert(TfsTestAssociated record);

    int insertSelective(TfsTestAssociated record);

    List<TfsTestAssociated> selectByExample(TfsTestAssociatedExample example);

    TfsTestAssociated selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") TfsTestAssociated record, @Param("example") TfsTestAssociatedExample example);

    int updateByExample(@Param("record") TfsTestAssociated record, @Param("example") TfsTestAssociatedExample example);

    int updateByPrimaryKeySelective(TfsTestAssociated record);

    int updateByPrimaryKey(TfsTestAssociated record);

    void bathInsertStatisticsProjectInfo(@Param("statisticsProjectInfoList") List<TfsTestAssociated> statisticsProjectInfoList);

}