package com.citc.reporting.Response;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
@ApiModel(description = "产品信息响应")
public class ProductResponseCountry {

    @ApiModelProperty(value = "产品ID", example = "1")
    private Integer productId;

    @ApiModelProperty(value = "产品名称", example = "美国水电账单")
    private String productName;

    @ApiModelProperty(value = "产品代码", example = "WATER_US_001")
    private String productCode;

    @ApiModelProperty(value = "商品类型代码", example = "1")
    private String category;

    @ApiModelProperty(value = "商品类型描述", example = "水电燃气账单")
    private String categoryDesc;

    @ApiModelProperty(value = "品牌", example = "UtilityCorp")
    private String brand;

    @ApiModelProperty(value = "基础价格", example = "100.00")
    private BigDecimal basePrice;

    @ApiModelProperty(value = "当前价格", example = "95.00")
    private BigDecimal currentPrice;

    @ApiModelProperty(value = "成本价格", example = "80.00")
    private BigDecimal costPrice;

    @ApiModelProperty(value = "库存数量", example = "50")
    private Integer stockQuantity;

    @ApiModelProperty(value = "最低库存水平", example = "10")
    private Integer minStockLevel;

    @ApiModelProperty(value = "是否激活", example = "true")
    private Boolean active;

    @ApiModelProperty(value = "是否推荐", example = "false")
    private Boolean featured;

    @ApiModelProperty(value = "创建时间", example = "2023-01-01")
    private Date createdAt;

    @ApiModelProperty(value = "更新时间", example = "2023-01-15")
    private Date updatedAt;

    @ApiModelProperty(value = "国家代码", example = "US")
    private String countryCode;

    @ApiModelProperty(value = "PDF模板URL", example = "https://example.com/template.pdf")
    private String pdfTemplateUrl;
}
