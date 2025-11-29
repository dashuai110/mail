package com.citc.reporting.Response;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@ApiModel(description = "商品上传响应")
public class ProductUploadResponse {

    @ApiModelProperty(value = "商品ID")
    private Integer productId;

    @ApiModelProperty(value = "商品名称")
    private String productName;

    @ApiModelProperty(value = "商品编码")
    private String productCode;

    @ApiModelProperty(value = "PDF模板URL")
    private String pdfTemplateUrl;

    @ApiModelProperty(value = "创建时间")
    private LocalDate createdAt;

    @ApiModelProperty(value = "操作结果消息")
    private String message;
}