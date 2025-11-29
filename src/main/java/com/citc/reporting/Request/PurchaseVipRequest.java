package com.citc.reporting.Request;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
@ApiModel(description = "购买会员请求")
public class PurchaseVipRequest {

    @NotNull(message = "会员等级不能为空")
    @ApiModelProperty(value = "会员等级", required = true, example = "1", allowableValues = "1,2")
    private Integer vipLevel;

    @ApiModelProperty(value = "支付方式", example = "alipay")
    private String paymentMethod;
}
