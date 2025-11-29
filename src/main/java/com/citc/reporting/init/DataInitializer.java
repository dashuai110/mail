package com.citc.reporting.init;

// DataInitializer.java


import com.citc.reporting.dao.entity.Article;
import com.citc.reporting.dao.entity.User;
import com.citc.reporting.dao.entity.VipConfig;
import com.citc.reporting.dao.mapper.ArticleRepository;
import com.citc.reporting.dao.mapper.UserRepository;
import com.citc.reporting.dao.mapper.VipConfigRepository;
import com.citc.reporting.util.PasswordUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.sql.Timestamp;

@Component
@Slf4j
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ArticleRepository articleRepository;

    @Autowired
    private PasswordUtil passwordUtil;



    @Autowired
    private VipConfigRepository vipConfigRepository;

    @Override
    public void run(String... args) throws Exception {
        initializeDefaultUser();
        initializeSampleArticles();
        initializeVipConfig();
    }




    /**
     * 初始化默认会员配置
     */
    @Transactional
    public void initializeVipConfig() {
        // 检查是否已存在会员配置
        if (vipConfigRepository.count() == 0) {
            VipConfig freeUser = new VipConfig();
            freeUser.setVipLevel(0);
            freeUser.setVipName("普通用户");
            freeUser.setPrice(BigDecimal.ZERO);
            freeUser.setDailyDownloadLimit(0);
            freeUser.setDescription("所有文档单独购买");
            vipConfigRepository.save(freeUser);

            VipConfig annualVip = new VipConfig();
            annualVip.setVipLevel(1);
            annualVip.setVipName("年度会员");
            annualVip.setPrice(new BigDecimal("199.00"));
            annualVip.setDailyDownloadLimit(10);
            annualVip.setDescription("大部分文档免费下载；小部分折扣购买；一天限下载10个");
            vipConfigRepository.save(annualVip);

            VipConfig permanentVip = new VipConfig();
            permanentVip.setVipLevel(2);
            permanentVip.setVipName("永久会员");
            permanentVip.setPrice(new BigDecimal("999.00"));
            permanentVip.setDailyDownloadLimit(50);
            permanentVip.setDescription("所有文档免费下载，一天限下载50个");
            vipConfigRepository.save(permanentVip);

            log.info("默认会员配置初始化成功");
        } else {
            log.info("会员配置已存在，跳过初始化");
        }
    }









    private void initializeDefaultUser() {
        if (!userRepository.existsByUsername("zsm")) {
            // 前端加密后的密码（yangshudixia经过MD5加盐加密）
            String encryptedPassword = passwordUtil.encryptPassword("yangshudixiayangniaoniao");
            log.info("默认用户 zsm 初始化成功");
            User user = new User();
            user.setUsername("zsm");
            user.setEmail("zsm@example.com");
            user.setPasswordHash(encryptedPassword);
            user.setCountryCode("CN");
            user.setCreatedAt(new Timestamp(System.currentTimeMillis()));
            user.setUpdatedAt(new Timestamp(System.currentTimeMillis()));

            userRepository.save(user);
            log.info("默认用户 zsm 初始化成功");
        } else {
            log.info("默认用户 zsm 已存在");
        }
    }

    private void initializeSampleArticles() {
        if (articleRepository.count() == 0) {
            User zsmUser = userRepository.findByUsername("zsm").orElse(null);
            if (zsmUser != null) {
                // 创建示例文章
                Article article1 = new Article();
                article1.setTitle("欢迎使用博客系统");
                article1.setContent("这是第一篇示例文章，欢迎使用我们的博客系统！");
                article1.setAuthor(zsmUser);

                Article article2 = new Article();
                article2.setTitle("系统使用说明");
                article2.setContent("本文档将介绍如何使用本博客系统的基本功能。");
                article2.setAuthor(zsmUser);

                articleRepository.save(article1);
                articleRepository.save(article2);

                log.info("示例文章初始化成功");
            }
        }
    }
}