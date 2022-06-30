package com.citc.reporting.dto;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class ApiCaseDto {
    private String id;

    private String organizationId;

    private String organizationName;

    private String workspaceId;

    private String workspaceName;

    private String projectId;

    private String projectName;

    private String apiCaseId;

    private Long createTime;

    private Long updateTime;

    private  int tfsId;
}
