package com.citc.reporting.dao.entity;

import lombok.Data;

import javax.persistence.*;
import java.math.BigDecimal;
import java.sql.Timestamp;
@Entity
@Table(name = "product_details")
@Data
public class ProductDetails {
    @Id
    private Integer productId;

    private String shortDescription;
    private String fullDescription;
    private String mainImage;
    private String additionalImages;
    private String specifications; // 这里我们使用String，实际可以用Json类型，但需要自定义转换器
    private BigDecimal weight;
    private String dimensions;

    @OneToOne
    @MapsId
    @JoinColumn(name = "product_id")
    private Product product;

}
