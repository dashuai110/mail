package com.citc.reporting.dao.entity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "payments")
@ApiModel(description = "支付记录实体")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @ApiModelProperty(value = "支付记录ID", example = "1")
    private Integer paymentId;

    @ApiModelProperty(value = "订单ID", example = "1001")
    private Integer orderId;

    @ApiModelProperty(value = "支付方式", example = "ALIPAY", allowableValues = "ALIPAY, WECHAT")
    private String paymentMethod;

    @ApiModelProperty(value = "支付金额", example = "299.99")
    private BigDecimal paymentAmount;

    @ApiModelProperty(value = "支付状态", example = "SUCCESS", allowableValues = "PENDING, SUCCESS, FAILED, CANCELLED")
    private String paymentStatus;

    @ApiModelProperty(value = "第三方支付交易号", example = "20241028123456789")
    private String transactionId;

    @ApiModelProperty(value = "商户订单号", example = "ORDER_1698480000000_abc123")
    private String outTradeNo;

    @ApiModelProperty(value = "支付时间")
    private LocalDateTime paidAt;

    @ApiModelProperty(value = "创建时间")
    private LocalDateTime createdAt;

    @ApiModelProperty(value = "更新时间")
    private LocalDateTime updatedAt;
}