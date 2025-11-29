package com.citc.reporting.service.user;


import com.citc.reporting.dao.entity.User;
import com.citc.reporting.dao.mapper.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    private final UserRepository userRepository;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        OAuth2User oAuth2User = super.loadUser(userRequest);

        try {
            return processOAuth2User(userRequest, oAuth2User);
        } catch (Exception e) {
//            throw new OAuth2AuthenticationException("OAuth2 登录失败", e);
        }
        return oAuth2User;
    }


    private OAuth2User processOAuth2User(OAuth2UserRequest userRequest, OAuth2User oAuth2User) {
        String provider = userRequest.getClientRegistration().getRegistrationId();
        String email = oAuth2User.getAttribute("email");
        String name = oAuth2User.getAttribute("name");

        if (email == null) {
//            throw new OAuth2AuthenticationException("无法从 OAuth2 提供者获取邮箱");
        }

        // 查找或创建用户
        Optional<User> userOptional = userRepository.findByEmail(email);
        User user;

        if (userOptional.isPresent()) {
            user = userOptional.get();
        } else {
            user = registerNewUser(provider, oAuth2User);
        }

        return new CustomOAuth2User(user, oAuth2User.getAttributes());
    }

    private User registerNewUser(String provider, OAuth2User oAuth2User) {
        String email = oAuth2User.getAttribute("email");
        String name = oAuth2User.getAttribute("name");

        User user = new User();
        user.setUsername(generateUsername(email, name));
        user.setEmail(email);
        user.setPasswordHash("OAUTH2_USER");
        user.setVipLevel(0);
        user.setDailyDownloadCount(0);
        user.setTotalDownloadCount(0);
        user.setCreatedAt(new Date());
        user.setUpdatedAt(new Date());

        return userRepository.save(user);
    }

    private String generateUsername(String email, String name) {
        String baseUsername = name != null ? name.replaceAll("[^a-zA-Z0-9]", "").toLowerCase()
                : email.split("@")[0].replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        String username = baseUsername;
        int counter = 1;
        while (userRepository.existsByUsername(username)) {
            username = baseUsername + counter;
            counter++;
        }
        return username;
    }
}
