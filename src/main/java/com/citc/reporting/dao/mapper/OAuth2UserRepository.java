package com.citc.reporting.dao.mapper;

import com.citc.reporting.dao.entity.OAuth2User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OAuth2UserRepository extends JpaRepository<OAuth2User, Integer> {

    Optional<OAuth2User> findByProviderAndProviderUserId(String provider, String providerUserId);

    Optional<OAuth2User> findByUserIdAndProvider(Integer userId, String provider);

    boolean existsByProviderAndProviderUserId(String provider, String providerUserId);
}
