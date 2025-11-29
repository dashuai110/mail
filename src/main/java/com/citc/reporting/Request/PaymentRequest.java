package com.citc.reporting.Request;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import javax.validation.constraints.NotNull;

@Data
@ApiModel(description = "支付请求")
public class PaymentRequest {

    @ApiModelProperty(value = "订单ID", required = true, example = "1001")
    @NotNull(message = "订单ID不能为空")
    private Integer orderId;

    @ApiModelProperty(value = "支付方式", required = true, example = "ALIPAY")
    @NotNull(message = "支付方式不能为空")
    private OrderRequest.PaymentMethod paymentMethod;
}