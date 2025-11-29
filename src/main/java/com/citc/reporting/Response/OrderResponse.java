package com.citc.reporting.Response;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@ApiModel(description = "订单响应")
public class OrderResponse {
    @ApiModelProperty(value = "订单ID", example = "1001")
    private Integer orderId;

    @ApiModelProperty(value = "订单号", example = "ORDER20241028001")
    private String orderNumber;

    @ApiModelProperty(value = "订单状态", example = "PAID")
    private String orderStatus;

    @ApiModelProperty(value = "订单总金额", example = "5999.98")
    private BigDecimal totalAmount;

    @ApiModelProperty(value = "订单日期")
    private LocalDateTime orderDate;

    @ApiModelProperty(value = "收货地址", example = "北京市朝阳区xxx街道xxx号")
    private String shippingAddress;

    @ApiModelProperty(value = "订单项列表")
    private List<OrderItemResponse> items;

    @ApiModelProperty(value = "支付信息")
    private PaymentResponse payment;

    @Data
    @ApiModel(description = "订单项响应")
    public static class OrderItemResponse {
        @ApiModelProperty(value = "商品ID", example = "501")
        private Integer productId;

        @ApiModelProperty(value = "商品名称", example = "iPhone 15 Pro")
        private String productName;

        @ApiModelProperty(value = "购买数量", example = "2")
        private Integer quantity;

        @ApiModelProperty(value = "商品单价", example = "2999.99")
        private BigDecimal unitPrice;

        @ApiModelProperty(value = "小计金额", example = "5999.98")
        private BigDecimal subtotal;
    }

    @Data
    @ApiModel(description = "支付响应")
    public static class PaymentResponse {
        @ApiModelProperty(value = "支付记录ID", example = "1")
        private Integer paymentId;

        @ApiModelProperty(value = "支付方式", example = "ALIPAY")
        private String paymentMethod;

        @ApiModelProperty(value = "支付状态", example = "SUCCESS")
        private String paymentStatus;

        @ApiModelProperty(value = "支付金额", example = "5999.98")
        private BigDecimal paymentAmount;

        @ApiModelProperty(value = "支付二维码URL", example = "https://qr.alipay.com/xxx")
        private String qrCodeUrl;

        @ApiModelProperty(value = "商户订单号", example = "ORDER_1698480000000_abc123")
        private String outTradeNo;


        // ========== Stripe支付相关字段 ==========
        @ApiModelProperty(value = "Stripe支付页面URL", example = "https://checkout.stripe.com/pay/cs_test_xxx")
        private String paymentUrl;

        @ApiModelProperty(value = "Stripe客户端密钥", example = "pi_xxx_secret_xxx")
        private String clientSecret;

        @ApiModelProperty(value = "Stripe支付意图ID", example = "pi_3Oa1b2EPLk9Xgq4l0xxx")
        private String paymentIntentId;

        @ApiModelProperty(value = "Stripe公钥", example = "pk_test_51ABC123...")
        private String publicKey;

        @ApiModelProperty(value = "Stripe会话ID", example = "cs_test_xxx")
        private String sessionId;

        @ApiModelProperty(value = "货币类型", example = "USD")
        private String currency;

        @ApiModelProperty(value = "支付金额（分）", example = "599998")
        private Long amount;
    }
}
