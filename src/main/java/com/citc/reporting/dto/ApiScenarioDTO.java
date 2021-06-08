package com.citc.reporting.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ApiScenarioDTO extends ApiScenarioWithDTO {

    private String projectName;

    private String userName;

    private List<String> tagNames;

}
