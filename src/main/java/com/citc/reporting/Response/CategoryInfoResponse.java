package com.citc.reporting.Response;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "商品类型信息响应")
public class CategoryInfoResponse {

    @ApiModelProperty(value = "商品类型代码", example = "1")
    private String code;

    @ApiModelProperty(value = "商品类型描述", example = "水电燃气账单")
    private String description;

    @ApiModelProperty(value = "是否需要国家代码", example = "true")
    private Boolean requiresCountry;
}
