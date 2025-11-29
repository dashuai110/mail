package com.citc.reporting.Request;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel(description = "OAuth2登录请求")
public class OAuth2LoginRequest {

    @NotBlank(message = "授权码不能为空")
    @ApiModelProperty(value = "OAuth2授权码", required = true, example = "4/0Adeu5BV...")
    private String code;

    @NotBlank(message = "提供商不能为空")
    @ApiModelProperty(value = "OAuth2提供商", required = true, example = "GOOGLE", allowableValues = "GOOGLE,GITHUB")
    private String provider;

    @ApiModelProperty(value = "重定向URI", example = "http://localhost:8080/oauth2/callback")
    private String redirectUri;
}