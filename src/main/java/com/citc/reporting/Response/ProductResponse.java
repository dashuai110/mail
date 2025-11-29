package com.citc.reporting.Response;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.sql.Timestamp;

@Data
@ApiModel(description = "产品信息响应")
public class ProductResponse {

    @ApiModelProperty(value = "产品ID", example = "1")
    private Integer productId;

    @ApiModelProperty(value = "产品名称", example = "智能手机")
    private String productName;

    @ApiModelProperty(value = "产品编码", example = "PROD001")
    private String productCode;

    @ApiModelProperty(value = "产品分类", example = "电子产品")
    private String category;

    @ApiModelProperty(value = "品牌", example = "华为")
    private String brand;

    @ApiModelProperty(value = "基础价格", example = "2999.00")
    private BigDecimal basePrice;

    @ApiModelProperty(value = "当前价格", example = "2599.00")
    private BigDecimal currentPrice;

    @ApiModelProperty(value = "成本价格", example = "2000.00")
    private BigDecimal costPrice;

    @ApiModelProperty(value = "库存数量", example = "100")
    private Integer stockQuantity;

    @ApiModelProperty(value = "最小库存级别", example = "10")
    private Integer minStockLevel;

    @ApiModelProperty(value = "是否激活", example = "true")
    private Boolean isActive;

    @ApiModelProperty(value = "是否推荐", example = "true")
    private Boolean isFeatured;

    @ApiModelProperty(value = "创建时间", example = "2023-01-01 10:00:00")
    private Timestamp createdAt;

    @ApiModelProperty(value = "更新时间", example = "2023-01-01 10:00:00")
    private Timestamp updatedAt;

    @ApiModelProperty(value = "PDF模板URL", example = "https://example.com/template.pdf")
    private String pdfTemplateUrl;
}