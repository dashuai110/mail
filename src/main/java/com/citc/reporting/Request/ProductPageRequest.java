package com.citc.reporting.Request;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.Min;

@Data
@ApiModel(description = "产品分页查询请求参数")
public class ProductPageRequest {

    @ApiModelProperty(value = "页码，从0开始", example = "0")
    @Min(value = 0, message = "页码不能小于0")
    private Integer page = 0;

    @ApiModelProperty(value = "每页大小", example = "10")
    @Min(value = 1, message = "每页大小不能小于1")
    private Integer size = 10;
}