package com.citc.reporting.reportingenum;



import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;

@Getter
@ApiModel(description = "商品类型枚举 - 1:水电燃气账单, 2:司驾照/ID卡/护照, 3:ESIM接码号")
public enum ProductCategoryEnum {

    @ApiModelProperty(value = "水电燃气账单", example = "1")
    UTILITY_BILL("1", "水电燃气账单"),

    @ApiModelProperty(value = "司驾照/ID卡/护照", example = "2")
    ID_CARD("2", "司驾照/ID卡/护照"),

    @ApiModelProperty(value = "ESIM接码号", example = "3")
    ESM_NUMBER("3", "ESIM接码号");

    @ApiModelProperty(value = "枚举值", example = "1")
    private final String code;

    @ApiModelProperty(value = "描述", example = "水电燃气账单")
    private final String description;

    ProductCategoryEnum(String code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * 根据code获取枚举
     */
    public static ProductCategoryEnum getByCode(String code) {
        for (ProductCategoryEnum category : values()) {
            if (category.getCode().equals(code)) {
                return category;
            }
        }
        return null;
    }

    /**
     * 根据description获取枚举
     */
    public static ProductCategoryEnum getByDescription(String description) {
        for (ProductCategoryEnum category : values()) {
            if (category.getDescription().equals(description)) {
                return category;
            }
        }
        return null;
    }

    /**
     * 检查code是否有效
     */
    public static boolean isValidCode(String code) {
        return getByCode(code) != null;
    }
}