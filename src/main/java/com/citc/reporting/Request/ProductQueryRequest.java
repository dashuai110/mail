package com.citc.reporting.Request;


import com.citc.reporting.reportingenum.ProductCategoryEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel(description = "产品查询请求参数")
public class ProductQueryRequest {

    @NotBlank(message = "商品类型不能为空")
    @ApiModelProperty(
            value = "商品类型",
            required = true,
            example = "1",
            allowableValues = "1,2,3",
            notes = "1:水电燃气账单, 2:司驾照/ID卡/护照, 3:ESIM接码号"
    )
    private String category;

    @ApiModelProperty(
            value = "国家代码",
            example = "US",
            notes = "水电燃气账单和司驾照/D卡/护照类型必填，ESM接码号不需要"
    )
    private String countryCode;

    @ApiModelProperty(value = "品牌", example = "品牌A")
    private String brand;

    @ApiModelProperty(value = "是否只查询推荐商品", example = "true")
    private Boolean featured;

    @ApiModelProperty(value = "页码", example = "1")
    private Integer pageNum = 1;

    @ApiModelProperty(value = "每页大小", example = "10")
    private Integer pageSize = 10;

    /**
     * 获取商品类型枚举
     */
    public ProductCategoryEnum getCategoryEnum() {
        return ProductCategoryEnum.getByCode(this.category);
    }

    /**
     * 验证参数
     */
    public void validate() {
        if (!ProductCategoryEnum.isValidCode(this.category)) {
            throw new IllegalArgumentException("无效的商品类型: " + this.category);
        }

        ProductCategoryEnum categoryEnum = getCategoryEnum();
        if (categoryEnum != null && requiresCountryCode(categoryEnum) && StringUtils.isBlank(this.countryCode)) {
            throw new IllegalArgumentException("商品类型 " + categoryEnum.getDescription() + " 需要国家代码参数");
        }
    }

    /**
     * 判断是否需要国家代码
     */
    private boolean requiresCountryCode(ProductCategoryEnum category) {
        return category == ProductCategoryEnum.UTILITY_BILL || category == ProductCategoryEnum.ID_CARD;
    }
}