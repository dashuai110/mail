package com.citc.reporting.service;

import com.citc.reporting.Request.LoginRequest;
import com.citc.reporting.Request.RegisterRequest;
import com.citc.reporting.Response.LoginResponse;
import com.citc.reporting.Response.RegisterResponse;
import com.citc.reporting.dao.entity.User;
import com.citc.reporting.dao.entity.VipConfig;
import com.citc.reporting.dao.mapper.UserRepository;
import com.citc.reporting.dao.mapper.VipConfigRepository;
import com.citc.reporting.util.JwtTokenUtil;
import com.citc.reporting.util.PasswordUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.sql.Timestamp;

// UserService.java
@Service
@Slf4j
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordUtil passwordUtil;

    @Autowired
    private JwtTokenUtil jwtTokenUtil;


    /**
     * 初始化默认用户
     */
    @Transactional
    public void initializeDefaultUser() {
        if (!userRepository.existsByUsername("zsm")) {
            // 前端加密后的密码（yangshudixiayangniaoniao经过MD5加盐加密）
            String encryptedPassword = "5d41402abc4b2a76b9719d911017c592"; // 示例加密值，实际需要计算

            User user = new User();
            user.setUsername("zsm");
            user.setEmail("zsm@example.com");
            user.setPasswordHash(encryptedPassword); // 直接存储前端加密后的密码
            user.setCountryCode("CN");
            user.setCreatedAt(new Timestamp(System.currentTimeMillis()));
            user.setUpdatedAt(new Timestamp(System.currentTimeMillis()));

            userRepository.save(user);
            log.info("默认用户 zsm 初始化成功");
        } else {
            log.info("默认用户 zsm 已存在");
        }
    }

    /**
     * 用户注册
     */
    @Transactional
    public RegisterResponse register(RegisterRequest registerRequest) {
        // 检查用户名是否已存在
        if (userRepository.existsByUsername(registerRequest.getUsername())) {
            log.warn("用户名已存在: {}", registerRequest.getUsername());
            return new RegisterResponse(false, "用户名已存在");
        }

        try {
            User user = new User();
            user.setUsername(registerRequest.getUsername());
            user.setEmail(registerRequest.getUsername() + "@example.com"); // 生成默认邮箱
            user.setPasswordHash(registerRequest.getPassword()); // 直接存储前端加密后的密码
            user.setCountryCode("CN");
            user.setCreatedAt(new Timestamp(System.currentTimeMillis()));
            user.setUpdatedAt(new Timestamp(System.currentTimeMillis()));

            User savedUser = userRepository.save(user);
            log.info("用户注册成功: {}", registerRequest.getUsername());

            return new RegisterResponse(true, "注册成功", savedUser.getUserId(), savedUser.getUsername());

        } catch (Exception e) {
            log.error("用户注册失败: {}", e.getMessage(), e);
            return new RegisterResponse(false, "注册失败，请稍后重试");
        }
    }

    /**
     * 用户登录
     */
    public LoginResponse login(LoginRequest loginRequest) {
        try {
            User user = userRepository.findByUsername(loginRequest.getUsername())
                    .orElseThrow(() -> {
                        log.warn("用户不存在: {}", loginRequest.getUsername());
                        return new RuntimeException("用户名或密码错误，请检查或注册新账号");
                    });

            // 直接比较前端加密后的密码和数据库存储的密码
            if (!loginRequest.getPassword().equals(user.getPasswordHash())) {
                log.warn("密码错误，用户名: {}", loginRequest.getUsername());
                throw new RuntimeException("用户名或密码错误，请检查或注册新账号");
            }

            String token = jwtTokenUtil.generateToken(user);
            log.info("用户登录成功: {}", loginRequest.getUsername());

            return new LoginResponse(true, "登录成功", token, user.getUserId(), user.getUsername(), user.getEmail());

        } catch (RuntimeException e) {
            log.warn("登录失败: {}", e.getMessage());
            return new LoginResponse(false, e.getMessage());
        } catch (Exception e) {
            log.error("登录异常: {}", e.getMessage(), e);
            return new LoginResponse(false, "登录失败，请稍后重试");
        }
    }

    public User getUserById(Integer userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
    }



    /**
     * 验证用户名是否可用
     */
    public boolean isUsernameAvailable(String username) {
        return !userRepository.existsByUsername(username);
    }
}