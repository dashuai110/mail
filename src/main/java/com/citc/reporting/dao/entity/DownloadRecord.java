package com.citc.reporting.dao.entity;


import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

@Data
@Entity
@Table(name = "download_records")
public class DownloadRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "user_id", nullable = false)
    private Integer userId;

    @Column(name = "product_id", nullable = false)
    private Integer productId;

    @Column(name = "vip_level", nullable = false)
    private Integer vipLevel;

    @Column(name = "download_type", nullable = false)
    private Integer downloadType; // 1-免费，2-付费

    @Column(name = "price", precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "original_price", precision = 10, scale = 2)
    private BigDecimal originalPrice;

    @CreationTimestamp
    @Column(name = "download_time")
    private Date downloadTime;

    @Column(name = "ip_address", length = 45)
    private String ipAddress;

    @Column(name = "user_agent", columnDefinition = "TEXT")
    private String userAgent;


    // ========== 关联产品信息字段（非数据库字段，用于查询展示） ==========

    /**
     * 产品名称 - 关联产品表的名称字段
     * 用于前端显示，不存储到数据库
     */
    @Transient
    private String productName;

    /**
     * 产品代码 - 关联产品表的代码字段
     * 用于产品识别和管理
     */
    @Transient
    private String productCode;

    /**
     * 产品分类 - 关联产品表的分类字段
     * 用于产品分类展示
     */
    @Transient
    private String category;

    /**
     * 产品品牌 - 关联产品表的品牌字段
     * 用于品牌信息展示
     */
    @Transient
    private String brand;

    /**
     * PDF模板URL - 关联产品表的PDF模板链接
     * 用于产品预览和重新下载
     */
    @Transient
    private String pdfTemplateUrl;
}