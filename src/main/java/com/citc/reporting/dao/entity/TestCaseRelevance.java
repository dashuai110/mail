package com.citc.reporting.dao.entity;

import java.io.Serializable;
import lombok.Data;

@Data
public class TestCaseRelevance implements Serializable {
    private String id;

    private String apiDynamicAgileId;

    private String execCaseId;

    private String apiTestplanId;

    private static final long serialVersionUID = 1L;
}