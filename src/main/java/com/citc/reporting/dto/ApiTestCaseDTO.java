package com.citc.reporting.dto;


import com.citc.reporting.dao.entity.ApiTestCase;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApiTestCaseDTO extends ApiTestCase {

    private String moduleId;

    private String path;

    private String protocol;

    private String updateUser;

    private String createUser;

}
