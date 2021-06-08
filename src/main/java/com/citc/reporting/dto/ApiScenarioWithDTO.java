package com.citc.reporting.dto;

import com.citc.reporting.dao.entity.ApiScenario;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.io.Serializable;

@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ApiScenarioWithDTO extends ApiScenario implements Serializable {
    private String scenarioDefinition;

    private String description;

    private static final long serialVersionUID = 1L;
}