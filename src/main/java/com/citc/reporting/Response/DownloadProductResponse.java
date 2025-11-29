package com.citc.reporting.Response;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
@ApiModel(description = "下载产品响应")
public class DownloadProductResponse {

    @ApiModelProperty(value = "是否成功", example = "true")
    private Boolean success;

    @ApiModelProperty(value = "消息", example = "下载成功")
    private String message;

    @ApiModelProperty(value = "下载类型", example = "1")
    private Integer downloadType; // 1-免费，2-付费

    @ApiModelProperty(value = "实际支付价格", example = "0.00")
    private BigDecimal paidPrice;

    @ApiModelProperty(value = "原价", example = "10.00")
    private BigDecimal originalPrice;

    @ApiModelProperty(value = "今日剩余下载次数", example = "5")
    private Integer remainingDownloads;

    @ApiModelProperty(value = "下载URL", example = "https://example.com/file.pdf")
    private String downloadUrl;
}
