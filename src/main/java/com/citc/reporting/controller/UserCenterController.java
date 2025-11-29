package com.citc.reporting.controller;

// UserCenterController.java


import com.citc.reporting.Request.UserCenterRequest;
import com.citc.reporting.Response.UserCenterResponse;
import com.citc.reporting.service.UserCenterService;
import com.citc.reporting.util.JwtTokenUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

@Slf4j
@RestController
@RequestMapping("/api/user-center")
@RequiredArgsConstructor
@Api(tags = "个人中心", description = "个人中心相关功能接口")
public class UserCenterController {

    private final UserCenterService userCenterService;
    private final JwtTokenUtil jwtTokenUtil;

    @GetMapping("/overview")
    @ApiOperation(value = "获取用户信息概览", notes = "获取用户的会员状态、下载次数、购物车数量等概览信息")
    public ResponseEntity<UserCenterResponse.UserOverviewResponse> getUserOverview(HttpServletRequest request) {
        Integer userId = getUserIdFromToken(request);
        UserCenterResponse.UserOverviewResponse overview = userCenterService.getUserOverview(userId);
        return ResponseEntity.ok(overview);
    }

    @GetMapping("/purchased-resources")
    @ApiOperation(value = "获取已购资源列表", notes = "获取用户购买过的素材列表，支持分页")
    public ResponseEntity<UserCenterResponse.PurchasedResourcesResponse> getPurchasedResources(
            HttpServletRequest request,
            @ApiParam(value = "页码", defaultValue = "1") @RequestParam(defaultValue = "1") Integer page,
            @ApiParam(value = "每页大小", defaultValue = "10") @RequestParam(defaultValue = "10") Integer size) {
        Integer userId = getUserIdFromToken(request);
        UserCenterResponse.PurchasedResourcesResponse response =
                userCenterService.getPurchasedResources(userId, page, size);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/favorites")
    @ApiOperation(value = "获取收藏列表", notes = "获取用户收藏的素材列表，支持分页")
    public ResponseEntity<UserCenterResponse.FavoriteListResponse> getFavorites(
            HttpServletRequest request,
            @ApiParam(value = "页码", defaultValue = "1") @RequestParam(defaultValue = "1") Integer page,
            @ApiParam(value = "每页大小", defaultValue = "10") @RequestParam(defaultValue = "10") Integer size) {
        Integer userId = getUserIdFromToken(request);
        UserCenterResponse.FavoriteListResponse response = userCenterService.getFavorites(userId, page, size);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/favorites/{productId}")
    @ApiOperation(value = "添加收藏", notes = "用户收藏某个产品")
    public ResponseEntity<UserCenterResponse.OperationResult> addFavorite(
            HttpServletRequest request,
            @ApiParam(value = "产品ID", required = true) @PathVariable Integer productId) {
        Integer userId = getUserIdFromToken(request);
        UserCenterResponse.OperationResult result = userCenterService.addFavorite(userId, productId);
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/favorites/{productId}")
    @ApiOperation(value = "移除收藏", notes = "用户取消收藏某个产品")
    public ResponseEntity<UserCenterResponse.OperationResult> removeFavorite(
            HttpServletRequest request,
            @ApiParam(value = "产品ID", required = true) @PathVariable Integer productId) {
        Integer userId = getUserIdFromToken(request);
        UserCenterResponse.OperationResult result = userCenterService.removeFavorite(userId, productId);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/shopping-cart")
    @ApiOperation(value = "获取购物车", notes = "获取用户购物车中的所有商品")
    public ResponseEntity<UserCenterResponse.ShoppingCartResponse> getShoppingCart(HttpServletRequest request) {
        Integer userId = getUserIdFromToken(request);
        UserCenterResponse.ShoppingCartResponse response = userCenterService.getShoppingCart(userId);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/shopping-cart/add")
    @ApiOperation(value = "添加商品到购物车", notes = "将商品添加到用户的购物车")
    public ResponseEntity<UserCenterResponse.OperationResult> addToCart(
            HttpServletRequest request,
            @Valid @RequestBody UserCenterRequest.AddToCartRequest addRequest) {
        Integer userId = getUserIdFromToken(request);
        UserCenterResponse.OperationResult result = userCenterService.addToCart(userId, addRequest);
        return ResponseEntity.ok(result);
    }

    @PutMapping("/shopping-cart/{cartId}/quantity")
    @ApiOperation(value = "更新购物车商品数量", notes = "修改购物车中商品的数量")
    public ResponseEntity<UserCenterResponse.OperationResult> updateCartQuantity(
            HttpServletRequest request,
            @ApiParam(value = "购物车ID", required = true) @PathVariable Integer cartId,
            @ApiParam(value = "数量", required = true) @RequestParam Integer quantity) {
        Integer userId = getUserIdFromToken(request);
        UserCenterResponse.OperationResult result = userCenterService.updateCartQuantity(userId, cartId, quantity);
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/shopping-cart/{cartId}")
    @ApiOperation(value = "从购物车移除商品", notes = "从购物车中删除指定商品")
    public ResponseEntity<UserCenterResponse.OperationResult> removeFromCart(
            HttpServletRequest request,
            @ApiParam(value = "购物车ID", required = true) @PathVariable Integer cartId) {
        Integer userId = getUserIdFromToken(request);
        UserCenterResponse.OperationResult result = userCenterService.removeFromCart(userId, cartId);
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/shopping-cart/clear")
    @ApiOperation(value = "清空购物车", notes = "清空用户的所有购物车商品")
    public ResponseEntity<UserCenterResponse.OperationResult> clearCart(HttpServletRequest request) {
        Integer userId = getUserIdFromToken(request);
        UserCenterResponse.OperationResult result = userCenterService.clearCart(userId);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/shopping-cart/checkout")
    @ApiOperation(value = "结算购物车", notes = "结算选中的购物车商品")
    public ResponseEntity<UserCenterResponse.CheckoutResponse> checkout(
            HttpServletRequest request,
            @Valid @RequestBody UserCenterRequest.CheckoutRequest checkoutRequest) {
        Integer userId = getUserIdFromToken(request);
        UserCenterResponse.CheckoutResponse response = userCenterService.checkout(userId, checkoutRequest);
        return ResponseEntity.ok(response);
    }

    /**
     * 从JWT token中获取用户ID
     */
    private Integer getUserIdFromToken(HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        if (token != null && token.startsWith("Bearer ")) {
            token = token.substring(7);
            return jwtTokenUtil.getUserIdFromToken(token);
        }
        throw new RuntimeException("未找到有效的认证信息");
    }
}