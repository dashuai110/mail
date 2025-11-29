package com.citc.reporting.controller;

import com.citc.reporting.Request.LoginRequest;
import com.citc.reporting.Request.OAuth2LoginRequest;
import com.citc.reporting.Request.RegisterRequest;
import com.citc.reporting.Response.LoginResponse;
import com.citc.reporting.Response.OAuth2LoginResponse;
import com.citc.reporting.Response.RegisterResponse;
import com.citc.reporting.service.OAuth2Service;
import com.citc.reporting.service.UserService;
import com.citc.reporting.util.JwtTokenUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

// AuthController.java
@RestController
@RequestMapping("/api/auth")
@Slf4j
@Api(tags = "认证管理", description = "用户登录认证接口")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private OAuth2Service oauth2Service;

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @Value("${app.domain:http://localhost:8080}")
    private String appDomain;

    @Value("${spring.security.oauth2.client.registration.google.client-id:}")
    private String googleClientId;

    @Value("${spring.security.oauth2.client.registration.github.client-id:}")
    private String githubClientId;

    @PostMapping("/register")
    @ApiOperation(value = "用户注册", notes = "用户注册接口，前端需要对密码进行MD5加盐加密")
    @ApiResponses({
            @ApiResponse(code = 200, message = "注册成功", response = RegisterResponse.class),
            @ApiResponse(code = 400, message = "请求参数错误"),
            @ApiResponse(code = 409, message = "用户名已存在")
    })
    public ResponseEntity<RegisterResponse> register(@Valid @RequestBody RegisterRequest registerRequest) {
        log.info("用户注册请求: {}", registerRequest.getUsername());

        RegisterResponse response = userService.register(registerRequest);
        HttpStatus status = response.getSuccess() ? HttpStatus.OK : HttpStatus.BAD_REQUEST;

        return ResponseEntity.status(status).body(response);
    }

    @PostMapping("/login")
    @ApiOperation(value = "用户登录", notes = "用户登录接口，登录失败时会提示注册")
    @ApiResponses({
            @ApiResponse(code = 200, message = "登录成功", response = LoginResponse.class),
            @ApiResponse(code = 400, message = "请求参数错误"),
            @ApiResponse(code = 401, message = "用户名或密码错误")
    })
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        log.info("用户登录请求: {}", loginRequest.getUsername());

        LoginResponse response = userService.login(loginRequest);
        HttpStatus status = response.getSuccess() ? HttpStatus.OK : HttpStatus.UNAUTHORIZED;

        return ResponseEntity.status(status).body(response);
    }

    @PostMapping("/oauth2/login")
    @ApiOperation(value = "OAuth2登录", notes = "使用Google或GitHub进行第三方登录")
    @ApiResponses({
            @ApiResponse(code = 200, message = "登录成功", response = OAuth2LoginResponse.class),
            @ApiResponse(code = 400, message = "请求参数错误"),
            @ApiResponse(code = 401, message = "OAuth2登录失败")
    })
    public ResponseEntity<OAuth2LoginResponse> oauth2Login(@Valid @RequestBody OAuth2LoginRequest oauth2Request) {
        log.info("OAuth2登录请求: provider={}", oauth2Request.getProvider());

        OAuth2LoginResponse response = oauth2Service.oauth2Login(oauth2Request);
        HttpStatus status = response.getSuccess() ? HttpStatus.OK : HttpStatus.UNAUTHORIZED;

        return ResponseEntity.status(status).body(response);
    }

    @GetMapping("/oauth2/bindings")
    @ApiOperation(value = "获取OAuth2绑定状态", notes = "获取当前用户的OAuth2绑定信息")
    public ResponseEntity<Map<String, Object>> getOAuth2Bindings(HttpServletRequest request) {
        Integer userId = getUserIdFromToken(request);
        Map<String, Boolean> bindings = oauth2Service.getUserOAuth2Bindings(userId);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("bindings", bindings);

        return ResponseEntity.ok(response);
    }

    @PostMapping("/oauth2/unlink/{provider}")
    @ApiOperation(value = "解除OAuth2绑定", notes = "解除指定提供商的OAuth2绑定")
    public ResponseEntity<Map<String, Object>> unlinkOAuth2(@PathVariable String provider,
                                                            HttpServletRequest request) {
        Integer userId = getUserIdFromToken(request);

        boolean success = oauth2Service.unlinkOAuth2(userId, provider.toUpperCase());
        Map<String, Object> response = new HashMap<>();
        response.put("success", success);
        response.put("message", success ? "解除绑定成功" : "未找到绑定关系");

        return ResponseEntity.ok(response);
    }

    @GetMapping("/check-username")
    @ApiOperation(value = "检查用户名是否可用", notes = "检查用户名是否已被注册")
    public ResponseEntity<Map<String, Object>> checkUsername(
            @RequestParam @NotBlank(message = "用户名不能为空") String username) {

        boolean available = userService.isUsernameAvailable(username);
        Map<String, Object> response = new HashMap<>();
        response.put("available", available);
        response.put("message", available ? "用户名可用" : "用户名已存在");

        return ResponseEntity.ok(response);
    }


    @GetMapping("/oauth2/success")
    @ApiOperation(value = "OAuth2登录回调", notes = "处理OAuth2登录回调，前端应该从这个页面提取授权码")
    public ResponseEntity<Map<String, Object>> oauth2Callback(@RequestParam(value = "code", required = false) String code,
                                                              @RequestParam(value = "error", required = false) String error,
                                                              HttpServletResponse response) {

        Map<String, Object> result = new HashMap<>();

        if (error != null) {
            result.put("success", false);
            result.put("message", "OAuth2登录失败: " + error);
            return ResponseEntity.badRequest().body(result);
        }

        if (code != null) {
            result.put("success", true);
            result.put("code", code);
            result.put("message", "请使用此授权码调用登录接口");

            // 这里可以自动跳转到前端页面，或者返回HTML让前端处理
            try {
                // 重定向到前端页面，携带code参数
                String frontendUrl = "http://windx.co.uk/atp-reporting/#/oauth2-callback?code=" +
                        URLEncoder.encode(code, StandardCharsets.UTF_8.toString());
                response.sendRedirect(frontendUrl);
            } catch (IOException e) {
                log.error("重定向失败", e);
            }

            return ResponseEntity.ok(result);
        }

        result.put("success", false);
        result.put("message", "未收到授权码");
        return ResponseEntity.badRequest().body(result);
    }



    @GetMapping("/oauth2/providers")
    @ApiOperation(value = "获取支持的OAuth2提供商", notes = "获取系统支持的OAuth2登录提供商列表")
    public ResponseEntity<Map<String, Object>> getOAuth2Providers() {
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("providers", new String[]{"GOOGLE", "GITHUB"});

        // 构建多个可能的重定向URL
        String redirectUrlWithoutContext = appDomain + "/atp-reporting/api/auth/oauth2/success";
//        String redirectUrlWithoutContext = appDomain + "/api/auth/oauth2/success";

        Map<String, String> authUrls = new HashMap<>();

        if (googleClientId != null && !googleClientId.startsWith("your-")) {
            // 使用无上下文路径的版本（更常见）
            authUrls.put("GOOGLE", "https://accounts.google.com/o/oauth2/v2/auth?" +
                    "client_id=" + googleClientId + "&" +
                    "response_type=code&" +
                    "scope=profile%20email&" +
                    "redirect_uri=" + URLEncoder.encode(redirectUrlWithoutContext));
        }

        if (githubClientId != null && !githubClientId.startsWith("your-")) {
            authUrls.put("GITHUB", "https://github.com/login/oauth/authorize?" +
                    "client_id=" + githubClientId + "&" +
                    "scope=user:email&" +
                    "redirect_uri=" + URLEncoder.encode(redirectUrlWithoutContext));
        }

        response.put("authUrls", authUrls);

        return ResponseEntity.ok(response);
    }


















//    @GetMapping("/oauth2/providers")
//    @ApiOperation(value = "获取支持的OAuth2提供商", notes = "获取系统支持的OAuth2登录提供商列表")
//    public ResponseEntity<Map<String, Object>> getOAuth2Providers() {
//        Map<String, Object> response = new HashMap<>();
//        response.put("success", true);
//        response.put("providers", new String[]{"GOOGLE", "GITHUB"});
//
//        // 构建重定向URL - 包含上下文路径
//        String redirectUrl = appDomain + "/atp-reporting/api/auth/oauth2/success";
//
//        // 返回OAuth2授权URL（前端可以使用这些URL发起OAuth2登录）
//        Map<String, String> authUrls = new HashMap<>();
//
//        if (googleClientId != null && !googleClientId.startsWith("your-")) {
//            authUrls.put("GOOGLE", "https://accounts.google.com/o/oauth2/v2/auth?" +
//                    "client_id=" + googleClientId + "&" +
//                    "response_type=code&" +
//                    "scope=profile%20email&" +
//                    "redirect_uri=" + URLEncoder.encode(redirectUrl));
//        }
//
//        if (githubClientId != null && !githubClientId.startsWith("your-")) {
//            authUrls.put("GITHUB", "https://github.com/login/oauth/authorize?" +
//                    "client_id=" + githubClientId + "&" +
//                    "scope=user:email&" +
//                    "redirect_uri=" + URLEncoder.encode(redirectUrl));
//        }
//
//        response.put("authUrls", authUrls);
//
//        return ResponseEntity.ok(response);
//    }

    /**
     * 从JWT token中获取用户ID
     */
    private Integer getUserIdFromToken(HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        if (token != null && token.startsWith("Bearer ")) {
            token = token.substring(7);
            return jwtTokenUtil.getUserIdFromToken(token);
        }
        throw new RuntimeException("未找到有效的认证信息");
    }
}