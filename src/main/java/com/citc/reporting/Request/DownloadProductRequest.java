package com.citc.reporting.Request;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
@ApiModel(description = "下载产品请求")
public class DownloadProductRequest {

    @NotNull(message = "产品ID不能为空")
    @ApiModelProperty(value = "产品ID", required = true, example = "1")
    private Integer productId;

    @ApiModelProperty(value = "IP地址", example = "192.168.1.1")
    private String ipAddress;

    @ApiModelProperty(value = "用户代理", example = "Mozilla/5.0...")
    private String userAgent;
}