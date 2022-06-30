package com.citc.reporting.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApiDefinitionDto {
    private String id;

    private String organizationId;

    private String organizationName;

    private String worspaceId;

    private String worspaceName;

    private String projectId;

    private String projectName;

    private String apiId;

    private int tfsId;

    private Long createTime;

    private Long updateTime;
}
