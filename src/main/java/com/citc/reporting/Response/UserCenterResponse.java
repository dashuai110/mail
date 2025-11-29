package com.citc.reporting.Response;

// UserCenterResponse.java - 响应对象

import com.citc.reporting.dao.entity.DownloadRecord;
import com.citc.reporting.dao.entity.Favorite;
import com.citc.reporting.dao.entity.ShoppingCart;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@ApiModel(description = "个人中心响应")
public class UserCenterResponse {

    @Data
    @ApiModel(description = "用户信息概览响应")
    public static class UserOverviewResponse {
        @ApiModelProperty(value = "用户ID", example = "1")
        private Integer userId;

        @ApiModelProperty(value = "用户名", example = "zsm")
        private String username;

        @ApiModelProperty(value = "邮箱", example = "user@example.com")
        private String email;

        @ApiModelProperty(value = "会员等级", example = "1")
        private Integer vipLevel;

        @ApiModelProperty(value = "会员等级名称", example = "年度会员")
        private String vipLevelName;

        @ApiModelProperty(value = "今日已下载次数", example = "5")
        private Integer dailyDownloadCount;

        @ApiModelProperty(value = "今日下载限制", example = "50")
        private Integer dailyDownloadLimit;

        @ApiModelProperty(value = "剩余下载次数", example = "45")
        private Integer remainingDownloads;

        @ApiModelProperty(value = "总下载次数", example = "150")
        private Integer totalDownloadCount;

        @ApiModelProperty(value = "会员到期时间")
        private String vipExpireTime;

        @ApiModelProperty(value = "会员状态", example = "有效")
        private String vipStatus;

        @ApiModelProperty(value = "购物车商品数量", example = "3")
        private Integer cartItemCount;

        @ApiModelProperty(value = "收藏数量", example = "10")
        private Integer favoriteCount;

        @ApiModelProperty(value = "已购资源数量", example = "25")
        private Integer purchasedCount;
    }

    @Data
    @ApiModel(description = "已购资源列表响应")
    public static class PurchasedResourcesResponse {
        @ApiModelProperty(value = "总数量", example = "25")
        private Integer totalCount;

        @ApiModelProperty(value = "下载记录列表")
        private List<DownloadRecord> downloadRecords;

        @ApiModelProperty(value = "当前页码", example = "1")
        private Integer currentPage;

        @ApiModelProperty(value = "每页大小", example = "10")
        private Integer pageSize;

        @ApiModelProperty(value = "总页数", example = "3")
        private Integer totalPages;
    }

    @Data
    @ApiModel(description = "收藏列表响应")
    public static class FavoriteListResponse {
        @ApiModelProperty(value = "总数量", example = "10")
        private Integer totalCount;

        @ApiModelProperty(value = "收藏列表")
        private List<Favorite> favorites;

        @ApiModelProperty(value = "当前页码", example = "1")
        private Integer currentPage;

        @ApiModelProperty(value = "每页大小", example = "10")
        private Integer pageSize;

        @ApiModelProperty(value = "总页数", example = "1")
        private Integer totalPages;
    }

    @Data
    @ApiModel(description = "购物车响应")
    public static class ShoppingCartResponse {
        @ApiModelProperty(value = "购物车商品列表")
        private List<ShoppingCart> cartItems;

        @ApiModelProperty(value = "商品总数量", example = "5")
        private Integer totalItems;

        @ApiModelProperty(value = "总金额", example = "299.00")
        private BigDecimal totalAmount;

        @ApiModelProperty(value = "选中商品总金额", example = "199.00")
        private BigDecimal selectedAmount;
    }

    @Data
    @ApiModel(description = "结算响应")
    public static class CheckoutResponse {
        @ApiModelProperty(value = "是否成功", example = "true")
        private Boolean success;

        @ApiModelProperty(value = "消息")
        private String message;

        @ApiModelProperty(value = "订单ID")
        private Integer orderId;

        @ApiModelProperty(value = "支付信息")
        private Object paymentInfo;

        @ApiModelProperty(value = "总金额", example = "199.00")
        private BigDecimal totalAmount;
    }

    @Data
    @ApiModel(description = "操作结果响应")
    public static class OperationResult {
        @ApiModelProperty(value = "是否成功", example = "true")
        private Boolean success;

        @ApiModelProperty(value = "消息")
        private String message;

        @ApiModelProperty(value = "数据")
        private Object data;
    }
}
