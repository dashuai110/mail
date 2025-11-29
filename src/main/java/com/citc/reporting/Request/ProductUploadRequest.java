package com.citc.reporting.Request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.math.BigDecimal;

@Data
@ApiModel(description = "商家上传商品请求")
public class ProductUploadRequest {

    @NotBlank(message = "商品名称不能为空")
    @ApiModelProperty(value = "商品名称", required = true)
    private String productName;

    @NotBlank(message = "PDF模板URL不能为空")
    @ApiModelProperty(value = "PDF模板URL", required = true)
    private String pdfTemplateUrl;

    @ApiModelProperty(value = "商品编码")
    private String productCode;

    @ApiModelProperty(value = "商品分类")
    private String category;

    @ApiModelProperty(value = "品牌")
    private String brand;

    @ApiModelProperty(value = "基础价格")
    private BigDecimal basePrice;

    @ApiModelProperty(value = "当前价格")
    private BigDecimal currentPrice;

    @ApiModelProperty(value = "成本价格")
    private BigDecimal costPrice;

    @ApiModelProperty(value = "库存数量")
    private Integer stockQuantity = 0;

    @ApiModelProperty(value = "最低库存水平")
    private Integer minStockLevel = 0;

    @ApiModelProperty(value = "是否特色商品")
    private Boolean isFeatured = false;

    @ApiModelProperty(value = "国家代码")
    private String countryCode;
}