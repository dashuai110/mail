package com.citc.reporting.Response;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * JWT认证响应
 *
 * @author System
 * @version 1.0
 * @since 2024
 */
@Data
@NoArgsConstructor

@ApiModel(description = "JWT认证响应")
public class JwtResponse {

    @ApiModelProperty(value = "访问令牌", example = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...")
    private String token;

    @ApiModelProperty(value = "令牌类型", example = "Bearer")
    private String type;

    @ApiModelProperty(value = "用户名", example = "john_doe")
    private String username;

    @ApiModelProperty(value = "用户ID", example = "1")
    private Integer userId;

    @ApiModelProperty(value = "邮箱", example = "john@example.com")
    private String email;

    @ApiModelProperty(value = "会员等级", example = "1")
    private Integer vipLevel;

    public JwtResponse(String token, String type, String username) {
        this.token = token;
        this.type = type;
        this.username = username;
    }

    public JwtResponse(String token, String type, String username, Integer userId, String email, Integer vipLevel) {
        this.token = token;
        this.type = type;
        this.username = username;
        this.userId = userId;
        this.email = email;
        this.vipLevel = vipLevel;
    }
}
