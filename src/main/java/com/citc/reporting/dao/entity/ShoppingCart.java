package com.citc.reporting.dao.entity;

import lombok.Data;
import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 购物车实体类
 * 用于存储用户购物车中的商品信息
 *
 * @author System
 * @version 1.0
 * @since 2024
 */
@Data
@Entity
@Table(name = "shopping_cart")
public class ShoppingCart {

    /**
     * 购物车ID - 主键，自增长
     * 唯一标识每条购物车记录
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cart_id")
    private Integer cartId;

    /**
     * 用户ID - 外键关联users表
     * 标识购物车所属的用户
     */
    @Column(name = "user_id", nullable = false)
    private Integer userId;

    /**
     * 产品ID - 外键关联products表
     * 标识购物车中的产品
     */
    @Column(name = "product_id", nullable = false)
    private Integer productId;

    /**
     * 商品数量 - 购物车中该产品的数量
     * 默认值为1，必须大于0
     */
    @Column(name = "quantity", nullable = false)
    private Integer quantity = 1;

    /**
     * 单价 - 加入购物车时的产品单价
     * 用于价格计算和显示
     */
    @Column(name = "unit_price")
    private BigDecimal unitPrice;

    /**
     * 总价 - 该商品在购物车中的总金额
     * 计算公式：unit_price * quantity
     */
    @Column(name = "total_price")
    private BigDecimal totalPrice;

    /**
     * 创建时间 - 商品加入购物车的时间
     * 默认值为当前时间戳
     */
    @Column(name = "created_at")
    private Date createdAt = new Date();

    /**
     * 更新时间 - 购物车记录最后修改时间
     * 自动更新为当前时间戳
     */
    @Column(name = "updated_at")
    private Date updatedAt = new Date();

    // ========== 关联产品信息字段（非数据库字段，用于查询展示） ==========

    /**
     * 产品名称 - 关联产品表的名称字段
     * 用于前端购物车显示产品名称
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
     * 用于产品分类展示和筛选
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
     * 用于购物车中产品预览
     */
    @Transient
    private String pdfTemplateUrl;
}
