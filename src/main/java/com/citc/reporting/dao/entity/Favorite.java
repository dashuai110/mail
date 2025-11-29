package com.citc.reporting.dao.entity;

import lombok.Data;
import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 收藏实体类
 * 用于存储用户收藏的产品信息
 *
 * @author System
 * @version 1.0
 * @since 2024
 */
@Data
@Entity
@Table(name = "favorites")
public class Favorite {

    /**
     * 收藏ID - 主键，自增长
     * 唯一标识每条收藏记录
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "favorite_id")
    private Integer favoriteId;

    /**
     * 用户ID - 外键关联users表
     * 标识收藏所属的用户
     */
    @Column(name = "user_id", nullable = false)
    private Integer userId;

    /**
     * 产品ID - 外键关联products表
     * 标识被收藏的产品
     */
    @Column(name = "product_id", nullable = false)
    private Integer productId;

    /**
     * 创建时间 - 收藏记录的创建时间
     * 默认值为当前时间戳
     */
    @Column(name = "created_at")
    private Date createdAt = new Date();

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
     * 当前价格 - 关联产品表的当前价格字段
     * 用于显示产品的实时价格
     */
    @Transient
    private BigDecimal currentPrice;

    /**
     * PDF模板URL - 关联产品表的PDF模板链接
     * 用于产品预览和下载
     */
    @Transient
    private String pdfTemplateUrl;
}