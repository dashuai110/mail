package com.citc.reporting.dao.entity;

import lombok.Data;

import java.io.Serializable;

@Data
public class TestCase implements Serializable {

    private String id;

    private String nodeId;

    private String testId;

    private String nodePath;

    private String projectId;

    private String name;

    private String type;

    private String maintainer;

    private String priority;

    private String method;

    private String prerequisite;

    private Long createTime;

    private Long updateTime;

    private Integer sort;

    private Integer num;

    private String otherTestName;

    private String reviewStatus;

    private String tags;

    private String remark;

    private String steps;

    private static final long serialVersionUID = 1L;

}