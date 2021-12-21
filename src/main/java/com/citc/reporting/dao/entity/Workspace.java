package com.citc.reporting.dao.entity;

import lombok.Data;

import java.io.Serializable;

@Data
public class Workspace implements Serializable {

    private String id;

    private String organizationId;

    private String name;

    private String description;

    private Long createTime;

    private Long updateTime;

    private int tfsId;

    private String  tfsProjectId;

    private String tfsCollectionName;
    private static final long serialVersionUID = 1L;

}