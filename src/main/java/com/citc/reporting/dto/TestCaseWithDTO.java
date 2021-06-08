package com.citc.reporting.dto;

import com.citc.reporting.dao.entity.TestCase;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.io.Serializable;

@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TestCaseWithDTO extends TestCase implements Serializable {

    private String remark;

    private String steps;

    private static final long serialVersionUID = 1L;
}