package com.citc.reporting.dao.mapper;


import com.citc.reporting.dao.entity.VipConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VipConfigRepository extends JpaRepository<VipConfig, Integer> {

    Optional<VipConfig> findByVipLevel(Integer vipLevel);

    List<VipConfig> findByIsActiveTrueOrderByVipLevelAsc();

    @Query("SELECT v FROM VipConfig v WHERE v.isActive = true AND v.vipLevel > 0 ORDER BY v.vipLevel ASC")
    List<VipConfig> findActiveVipConfigs();
}