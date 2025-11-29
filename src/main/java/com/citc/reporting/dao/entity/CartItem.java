package com.citc.reporting.dao.entity;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@ApiModel(description = "购物车项实体")
public class CartItem {
    @ApiModelProperty(value = "购物车项ID", example = "1")
    private Integer cartItemId;

    @ApiModelProperty(value = "用户ID", example = "123")
    private Integer userId;

    @ApiModelProperty(value = "商品ID", example = "501")
    private Integer productId;

    @ApiModelProperty(value = "商品数量", example = "1")
    private Integer quantity;

    @ApiModelProperty(value = "创建时间")
    private LocalDateTime createdAt;
}
