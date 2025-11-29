package com.citc.reporting.dao.entity;

import lombok.Data;

import javax.persistence.*;



import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import java.util.Date;

@Data
@Entity
@Table(name = "users")

public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Integer userId;

    @Column(name = "username", nullable = false, unique = true)
    private String username;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    @Column(name = "country_code", length = 10)
    private String countryCode;

    @Column(name = "vip_level", nullable = false)
    private Integer vipLevel = 0; // 0-普通用户，1-年度会员，2-永久会员

    @Column(name = "daily_download_count", nullable = false)
    private Integer dailyDownloadCount = 0;

    @Column(name = "total_download_count", nullable = false)
    private Integer totalDownloadCount = 0;

    @Column(name = "last_download_date")
    private Date lastDownloadDate;

    @Column(name = "vip_expire_time")
    private Date vipExpireTime;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "updated_by")
    private String updatedBy;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private Date createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private Date updatedAt;
}
