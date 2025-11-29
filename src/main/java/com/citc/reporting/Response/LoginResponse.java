package com.citc.reporting.Response;// LoginResponse.java (更新版)
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "用户登录响应")
public class LoginResponse {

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

    @ApiModelProperty(value = "用户名", example = "zsm")
    private String username;

    @ApiModelProperty(value = "邮箱", example = "zsm@example.com")
    private String email;

    public LoginResponse() {
    }

    public LoginResponse(Boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public LoginResponse(Boolean success, String message, String token, Integer userId, String username, String email) {
        this.success = success;
        this.message = message;
        this.token = token;
        this.userId = userId;
        this.username = username;
        this.email = email;
    }
}