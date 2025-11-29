package com.citc.reporting.Response;
// RegisterResponse.java
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "用户注册响应")
public class RegisterResponse {

    @ApiModelProperty(value = "是否注册成功", example = "true")
    private Boolean success;

    @ApiModelProperty(value = "消息", example = "注册成功")
    private String message;

    @ApiModelProperty(value = "用户ID", example = "1")
    private Integer userId;

    @ApiModelProperty(value = "用户名", example = "zsm")
    private String username;

    public RegisterResponse(Boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public RegisterResponse(Boolean success, String message, Integer userId, String username) {
        this.success = success;
        this.message = message;
        this.userId = userId;
        this.username = username;
    }
}