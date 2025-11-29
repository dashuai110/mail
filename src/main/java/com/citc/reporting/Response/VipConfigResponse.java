package com.citc.reporting.Response;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
@ApiModel(description = "会员配置响应")
public class VipConfigResponse {

    @ApiModelProperty(value = "会员等级", example = "1")
    private Integer vipLevel;

    @ApiModelProperty(value = "会员名称", example = "年度会员")
    private String vipName;

    @ApiModelProperty(value = "价格", example = "199.00")
    private BigDecimal price;

    @ApiModelProperty(value = "每日下载限制", example = "10")
    private Integer dailyDownloadLimit;

    @ApiModelProperty(value = "会员描述", example = "大部分文档免费下载；小部分折扣购买；一天限下载10个")
    private String description;
}