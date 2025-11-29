package com.citc.reporting.dao.entity;



import lombok.Data;

import javax.persistence.*;
import java.math.BigDecimal;
import java.sql.Timestamp;

@Entity
@Table(name = "orders")
@Data
public class Order{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer orderId;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private String orderStatus;
    private BigDecimal totalAmount;
    private Timestamp orderDate;
    private String shippingAddress;
}
