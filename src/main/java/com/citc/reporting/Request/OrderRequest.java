package com.citc.reporting.Request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.List;

@Data
@ApiModel(description = "创建订单请求")
public class OrderRequest {

    @ApiModelProperty(value = "订单商品列表", required = true)
    @NotEmpty(message = "订单商品不能为空")
    @Valid
    private List<OrderItemRequest> items;

    @ApiModelProperty(value = "支付方式", required = true, example = "ALIPAY")
    @NotNull(message = "支付方式不能为空")
    private PaymentMethod paymentMethod;

    @ApiModelProperty(value = "收货地址", example = "北京市朝阳区xxx街道xxx号")
    private String shippingAddress;

    @ApiModelProperty(value = "货币类型", example = "USD")
    private String currency = "USD";

    public enum PaymentMethod {
        ALIPAY, WECHAT, STRIPE  // 添加STRIPE支付方式
    }

    @Data
    @ApiModel(description = "订单项请求")
    public static class OrderItemRequest {
        @ApiModelProperty(value = "商品ID", required = true, example = "501")
        @NotNull(message = "商品ID不能为空")
        private Integer productId;

        @ApiModelProperty(value = "商品数量", required = true, example = "2")
        @NotNull(message = "商品数量不能为空")
        private Integer quantity;

        @ApiModelProperty(value = "商品单价", required = true, example = "2999.99")
        @NotNull(message = "商品单价不能为空")
        private BigDecimal unitPrice;
    }
}