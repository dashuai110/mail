package com.citc.reporting.service;


import com.citc.reporting.Request.OAuth2LoginRequest;
import com.citc.reporting.Response.OAuth2LoginResponse;
import com.citc.reporting.dao.entity.OAuth2User;
import com.citc.reporting.dao.entity.User;
import com.citc.reporting.dao.mapper.OAuth2UserRepository;
import com.citc.reporting.dao.mapper.UserRepository;

import com.citc.reporting.util.JwtTokenUtil;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.sql.Timestamp;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Slf4j
@Service
@Transactional(rollbackFor = Exception.class)
public class OAuth2Service {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OAuth2UserRepository oauth2UserRepository;

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    @Value("${spring.security.oauth2.client.registration.google.client-id:}")
    private String googleClientId;

    @Value("${spring.security.oauth2.client.registration.google.client-secret:}")
    private String googleClientSecret;

    @Value("${spring.security.oauth2.client.registration.github.client-id:}")
    private String githubClientId;

    @Value("${spring.security.oauth2.client.registration.github.client-secret:}")
    private String githubClientSecret;

    @Value("${app.oauth2.redirect-url:http://localhost:8080/api/auth/oauth2/success}")
    private String redirectUrl;

    /**
     * OAuth2 登录处理
     */
    public OAuth2LoginResponse oauth2Login(OAuth2LoginRequest request) {
        try {
            log.info("OAuth2登录请求: provider={}", request.getProvider());

            // 根据提供商获取用户信息
            Map<String, String> userInfo;
            switch (request.getProvider().toUpperCase()) {
                case "GOOGLE":
                    userInfo = getGoogleUserInfo(request.getCode(), request.getRedirectUri());
                    break;
                case "GITHUB":
                    userInfo = getGitHubUserInfo(request.getCode(), request.getRedirectUri());
                    break;
                default:
                    throw new IllegalArgumentException("不支持的OAuth2提供商: " + request.getProvider());
            }

            String providerUserId = userInfo.get("id");
            String email = userInfo.get("email");
            String name = userInfo.get("name");
            String picture = userInfo.get("picture");

            // 检查是否已经绑定过
            Optional<OAuth2User> existingOAuth2User = oauth2UserRepository
                    .findByProviderAndProviderUserId(request.getProvider(), providerUserId);

            User user;
            boolean firstLogin = false;

            if (existingOAuth2User.isPresent()) {
                // 已有绑定关系，直接登录
                user = userRepository.findById(existingOAuth2User.get().getUserId())
                        .orElseThrow(() -> new RuntimeException("用户不存在"));
                log.info("OAuth2用户登录成功: provider={}, userId={}", request.getProvider(), user.getUserId());
            } else {
                // 新用户，自动注册
                user = createOrGetUserFromOAuth2(email, name);
                createOAuth2UserBinding(user.getUserId(), request.getProvider(), providerUserId, email, name, picture);
                firstLogin = true;
                log.info("OAuth2用户自动注册: provider={}, userId={}", request.getProvider(), user.getUserId());
            }

            // 生成JWT令牌
            String token = jwtTokenUtil.generateToken(user);

            return new OAuth2LoginResponse(true, "登录成功", token, user.getUserId(),
                    user.getUsername(), user.getEmail(), firstLogin, request.getProvider());

        } catch (Exception e) {
            log.error("OAuth2登录失败: {}", e.getMessage(), e);
            return new OAuth2LoginResponse(false, "OAuth2登录失败: " + e.getMessage());
        }
    }

    /**
     * 获取Google用户信息
     */
    private Map<String, String> getGoogleUserInfo(String code, String redirectUri) {
        try {
            // 获取访问令牌
            String tokenUrl = "https://oauth2.googleapis.com/token";

            MultiValueMap<String, String> tokenRequest = new LinkedMultiValueMap<>();
            tokenRequest.add("client_id", googleClientId);
            tokenRequest.add("client_secret", googleClientSecret);
            tokenRequest.add("code", code);
            tokenRequest.add("grant_type", "authorization_code");
            tokenRequest.add("redirect_uri", redirectUri != null ? redirectUri : redirectUrl);

            HttpHeaders tokenHeaders = new HttpHeaders();
            tokenHeaders.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

            HttpEntity<MultiValueMap<String, String>> tokenEntity = new HttpEntity<>(tokenRequest, tokenHeaders);
            ResponseEntity<String> tokenResponse = restTemplate.postForEntity(tokenUrl, tokenEntity, String.class);

            JsonNode tokenJson = objectMapper.readTree(tokenResponse.getBody());
            String accessToken = tokenJson.get("access_token").asText();

            // 获取用户信息
            String userInfoUrl = "https://www.googleapis.com/oauth2/v2/userinfo";
            HttpHeaders userInfoHeaders = new HttpHeaders();
            userInfoHeaders.setBearerAuth(accessToken);

            HttpEntity<String> userInfoEntity = new HttpEntity<>(userInfoHeaders);
            ResponseEntity<String> userInfoResponse = restTemplate.exchange(
                    userInfoUrl, HttpMethod.GET, userInfoEntity, String.class);

            JsonNode userInfoJson = objectMapper.readTree(userInfoResponse.getBody());

            Map<String, String> userInfo = new HashMap<>();
            userInfo.put("id", userInfoJson.get("id").asText());
            userInfo.put("email", userInfoJson.get("email").asText());
            userInfo.put("name", userInfoJson.get("name").asText());
            userInfo.put("picture", userInfoJson.get("picture").asText());

            return userInfo;

        } catch (Exception e) {
            log.error("获取Google用户信息失败: {}", e.getMessage(), e);
            throw new RuntimeException("获取Google用户信息失败");
        }
    }

    /**
     * 获取GitHub用户信息
     */
    private Map<String, String> getGitHubUserInfo(String code, String redirectUri) {
        try {
            // 获取访问令牌
            String tokenUrl = "https://github.com/login/oauth/access_token";

            MultiValueMap<String, String> tokenRequest = new LinkedMultiValueMap<>();
            tokenRequest.add("client_id", githubClientId);
            tokenRequest.add("client_secret", githubClientSecret);
            tokenRequest.add("code", code);
            tokenRequest.add("redirect_uri", redirectUri != null ? redirectUri : redirectUrl);

            HttpHeaders tokenHeaders = new HttpHeaders();
            tokenHeaders.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
            tokenHeaders.set("Accept", MediaType.APPLICATION_JSON_VALUE);

            HttpEntity<MultiValueMap<String, String>> tokenEntity = new HttpEntity<>(tokenRequest, tokenHeaders);
            ResponseEntity<String> tokenResponse = restTemplate.postForEntity(tokenUrl, tokenEntity, String.class);

            JsonNode tokenJson = objectMapper.readTree(tokenResponse.getBody());
            String accessToken = tokenJson.get("access_token").asText();

            // 获取用户信息
            String userInfoUrl = "https://api.github.com/user";
            HttpHeaders userInfoHeaders = new HttpHeaders();
            userInfoHeaders.setBearerAuth(accessToken);
            userInfoHeaders.set("Accept", MediaType.APPLICATION_JSON_VALUE);

            HttpEntity<String> userInfoEntity = new HttpEntity<>(userInfoHeaders);
            ResponseEntity<String> userInfoResponse = restTemplate.exchange(
                    userInfoUrl, HttpMethod.GET, userInfoEntity, String.class);

            JsonNode userInfoJson = objectMapper.readTree(userInfoResponse.getBody());

            // 获取用户邮箱（GitHub需要额外请求）
            String email = getUserEmailFromGitHub(accessToken, userInfoJson);

            Map<String, String> userInfo = new HashMap<>();
            userInfo.put("id", userInfoJson.get("id").asText());
            userInfo.put("email", email);
            userInfo.put("name", userInfoJson.get("name") != null ?
                    userInfoJson.get("name").asText() : userInfoJson.get("login").asText());
            userInfo.put("picture", userInfoJson.get("avatar_url").asText());

            return userInfo;

        } catch (Exception e) {
            log.error("获取GitHub用户信息失败: {}", e.getMessage(), e);
            throw new RuntimeException("获取GitHub用户信息失败");
        }
    }

    /**
     * 从GitHub获取用户邮箱
     */
    private String getUserEmailFromGitHub(String accessToken, JsonNode userInfoJson) {
        try {
            String emailUrl = "https://api.github.com/user/emails";
            HttpHeaders emailHeaders = new HttpHeaders();
            emailHeaders.setBearerAuth(accessToken);
            emailHeaders.set("Accept", MediaType.APPLICATION_JSON_VALUE);

            HttpEntity<String> emailEntity = new HttpEntity<>(emailHeaders);
            ResponseEntity<String> emailResponse = restTemplate.exchange(
                    emailUrl, HttpMethod.GET, emailEntity, String.class);

            JsonNode emailsJson = objectMapper.readTree(emailResponse.getBody());

            // 查找主邮箱或第一个已验证的邮箱
            for (JsonNode emailNode : emailsJson) {
                if (emailNode.get("primary").asBoolean() && emailNode.get("verified").asBoolean()) {
                    return emailNode.get("email").asText();
                }
            }

            // 如果没有主邮箱，返回第一个已验证的邮箱
            for (JsonNode emailNode : emailsJson) {
                if (emailNode.get("verified").asBoolean()) {
                    return emailNode.get("email").asText();
                }
            }

            // 如果都没有，使用用户名生成邮箱
            return userInfoJson.get("login").asText() + "@github.com";

        } catch (Exception e) {
            log.warn("获取GitHub邮箱失败，使用默认邮箱: {}", e.getMessage());
            return userInfoJson.get("login").asText() + "@github.com";
        }
    }

    /**
     * 创建或获取OAuth2用户
     */
    private User createOrGetUserFromOAuth2(String email, String name) {
        // 首先尝试通过邮箱查找用户
        Optional<User> existingUser = userRepository.findByEmail(email);
        if (existingUser.isPresent()) {
            return existingUser.get();
        }

        // 生成唯一用户名
        String username = generateUniqueUsername(email, name);

        // 创建新用户
        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPasswordHash("OAUTH2_USER"); // OAuth2用户使用特殊密码标识
        user.setCountryCode("CN");
        user.setCreatedAt(new Timestamp(System.currentTimeMillis()));
        user.setUpdatedAt(new Timestamp(System.currentTimeMillis()));

        return userRepository.save(user);
    }

    /**
     * 创建OAuth2用户绑定
     */
    private void createOAuth2UserBinding(Integer userId, String provider, String providerUserId,
                                         String email, String name, String pictureUrl) {
        OAuth2User oauth2User = new OAuth2User();
        oauth2User.setUserId(userId);
        oauth2User.setProvider(provider);
        oauth2User.setProviderUserId(providerUserId);
        oauth2User.setEmail(email);
        oauth2User.setName(name);
        oauth2User.setPictureUrl(pictureUrl);
        oauth2User.setCreatedAt(new Date());
        oauth2User.setUpdatedAt(new Date());

        oauth2UserRepository.save(oauth2User);
    }

    /**
     * 生成唯一用户名
     */
    private String generateUniqueUsername(String email, String name) {
        String baseUsername;
        if (name != null && !name.trim().isEmpty()) {
            // 使用名称作为基础用户名
            baseUsername = name.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        } else {
            // 使用邮箱前缀作为基础用户名
            baseUsername = email.split("@")[0].replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        }

        // 检查用户名是否已存在
        String username = baseUsername;
        int counter = 1;
        while (userRepository.existsByUsername(username)) {
            username = baseUsername + counter;
            counter++;
        }

        return username;
    }

    /**
     * 解除OAuth2绑定
     */
    @Transactional
    public boolean unlinkOAuth2(Integer userId, String provider) {
        Optional<OAuth2User> oauth2User = oauth2UserRepository.findByUserIdAndProvider(userId, provider);
        if (oauth2User.isPresent()) {
            oauth2UserRepository.delete(oauth2User.get());
            log.info("用户 {} 解除 {} OAuth2绑定", userId, provider);
            return true;
        }
        return false;
    }

    /**
     * 获取用户的OAuth2绑定信息
     */
    public Map<String, Boolean> getUserOAuth2Bindings(Integer userId) {
        Map<String, Boolean> bindings = new HashMap<>();
        bindings.put("GOOGLE", oauth2UserRepository.findByUserIdAndProvider(userId, "GOOGLE").isPresent());
        bindings.put("GITHUB", oauth2UserRepository.findByUserIdAndProvider(userId, "GITHUB").isPresent());
        return bindings;
    }
}