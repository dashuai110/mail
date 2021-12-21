package com.citc.reporting.dao.mapper.primary;


import com.citc.reporting.dao.entity.ApiDataCountResult;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ExtApiDefinitionMapper {

    List<ApiDataCountResult> countApiCoverageByProjectID(String projectId);
}