package com.citc.reporting.Request;

// UserCenterRequest.java - 请求对象

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.List;

@Data
@ApiModel(description = "个人中心相关请求")
public class UserCenterRequest {

    @Data
    @ApiModel(description = "添加购物车请求")
    public static class AddToCartRequest {
        @ApiModelProperty(value = "产品ID", required = true, example = "1")
        @NotNull(message = "产品ID不能为空")
        private Integer productId;

        @ApiModelProperty(value = "数量", example = "1")
        private Integer quantity = 1;
    }

    @Data
    @ApiModel(description = "更新购物车数量请求")
    public static class UpdateCartQuantityRequest {
        @ApiModelProperty(value = "购物车ID", required = true, example = "1")
        @NotNull(message = "购物车ID不能为空")
        private Integer cartId;

        @ApiModelProperty(value = "数量", required = true, example = "2")
        @NotNull(message = "数量不能为空")
        private Integer quantity;
    }

    @Data
    @ApiModel(description = "结算请求")
    public static class CheckoutRequest {
        @ApiModelProperty(value = "购物车ID列表", required = true)
        @NotNull(message = "购物车ID列表不能为空")
        private List<Integer> cartIds;

        @ApiModelProperty(value = "支付方式", required = true, example = "stripe")
        @NotNull(message = "支付方式不能为空")
        private String paymentMethod;
    }
}