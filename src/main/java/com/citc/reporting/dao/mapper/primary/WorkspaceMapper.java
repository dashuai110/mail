package com.citc.reporting.dao.mapper.primary;

import com.citc.reporting.dao.entity.Workspace;
import com.citc.reporting.dao.example.WorkspaceExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface WorkspaceMapper {
    long countByExample(WorkspaceExample example);

    int deleteByExample(WorkspaceExample example);

    int deleteByPrimaryKey(String id);

    int insert(Workspace record);

    int insertSelective(Workspace record);

    List<Workspace> selectByExample(WorkspaceExample example);

    Workspace selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") Workspace record, @Param("example") WorkspaceExample example);

    int updateByExample(@Param("record") Workspace record, @Param("example") WorkspaceExample example);

    int updateByPrimaryKeySelective(Workspace record);

    int updateByPrimaryKey(Workspace record);
}
