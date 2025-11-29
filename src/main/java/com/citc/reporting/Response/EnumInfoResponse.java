package com.citc.reporting.Response;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "枚举信息响应")
public class EnumInfoResponse {

    @Data
    @ApiModel(description = "枚举项")
    public static class EnumItem {
        @ApiModelProperty(value = "枚举值", example = "1")
        private String value;

        @ApiModelProperty(value = "枚举描述", example = "水电燃气账单")
        private String label;

        @ApiModelProperty(value = "是否需要国家代码", example = "true")
        private Boolean requiresCountry;
    }

    @ApiModelProperty(value = "枚举类型", example = "ProductCategory")
    private String enumType;

    @ApiModelProperty(value = "枚举项列表")
    private List<EnumItem> items;
}