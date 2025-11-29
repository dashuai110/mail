package com.citc.reporting.Response;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "OAuth2登录响应")
public class OAuth2LoginResponse {

    @ApiModelProperty(value = "是否登录成功", example = "true")
    private Boolean success;

    @ApiModelProperty(value = "消息", example = "登录成功")
    private String message;

    @ApiModelProperty(value = "访问令牌", example = "eyJhbGciOiJIUzUxMiJ9...")
    private String token;

    @ApiModelProperty(value = "令牌类型", example = "Bearer")
    private String tokenType = "Bearer";

    @ApiModelProperty(value = "用户ID", example = "1")
    private Integer userId;

    @ApiModelProperty(value = "用户名", example = "user123")
    private String username;

    @ApiModelProperty(value = "邮箱", example = "user@example.com")
    private String email;

    @ApiModelProperty(value = "是否是首次登录", example = "true")
    private Boolean firstLogin;

    @ApiModelProperty(value = "OAuth2提供商", example = "GOOGLE")
    private String provider;

    public OAuth2LoginResponse() {
    }

    public OAuth2LoginResponse(Boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public OAuth2LoginResponse(Boolean success, String message, String token, Integer userId,
                               String username, String email, Boolean firstLogin, String provider) {
        this.success = success;
        this.message = message;
        this.token = token;
        this.userId = userId;
        this.username = username;
        this.email = email;
        this.firstLogin = firstLogin;
        this.provider = provider;
    }
}
