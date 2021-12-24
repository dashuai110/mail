package com.citc.reporting.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProjectDTO {

    private String id;

    private String name;

    private String workspaceId;

    private String workspaceName;

    private String organizationName;

    private String description;

    private Long createTime;

    private Long updateTime;

    private String tapdId;

    private String jiraKey;

    private String zentaoId;

    private String organizationId;

    private String tfsProjectName;

    private String tfsCollectionName;

    private String tfsProjectId;

    private String coverageRage;

    private String tfsorizationId;
    private boolean repeatable;

    private String coverageCount;
    private String uncoverageCount;

}
