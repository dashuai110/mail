package com.citc.reporting.dao.entity;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApiDataCountResult {
    //分组统计字段
    private String groupField;
    //数据统计
    private long countNumber;
}



