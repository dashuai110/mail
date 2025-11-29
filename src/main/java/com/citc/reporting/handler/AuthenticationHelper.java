package com.citc.reporting.handler;

import com.citc.reporting.dao.entity.User;
import com.citc.reporting.dao.mapper.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

// 在某个 Service 或 Util 类中添加
@Component
public class AuthenticationHelper {

    @Autowired
    private UserRepository userRepository;

    public User getUserFromAuthentication(Authentication authentication) {
        String username = authentication.getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("用户不存在: " + username));
    }
}