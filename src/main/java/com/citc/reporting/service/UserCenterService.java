package com.citc.reporting.service;

// UserCenterService.java

import com.citc.reporting.Request.UserCenterRequest;
import com.citc.reporting.Response.UserCenterResponse;
import com.citc.reporting.dao.entity.*;
import com.citc.reporting.dao.mapper.*;
import com.citc.reporting.util.BusinessException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
@Transactional(rollbackFor = Exception.class)
public class UserCenterService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private VipConfigRepository vipConfigRepository;

    @Autowired
    private DownloadRecordRepository downloadRecordRepository;

    @Autowired
    private FavoriteRepository favoriteRepository;

    @Autowired
    private ShoppingCartRepository shoppingCartRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private VipService vipService;

    /**
     * 获取用户信息概览
     */
    public UserCenterResponse.UserOverviewResponse getUserOverview(Integer userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException("用户不存在"));

        // 检查会员状态
        vipService.checkAndUpdateVipStatus(user);

        VipConfig vipConfig = vipConfigRepository.findByVipLevel(user.getVipLevel())
                .orElseThrow(() -> new BusinessException("会员配置不存在"));

        // 统计数量
        int cartItemCount = shoppingCartRepository.countByUserId(userId);
        int favoriteCount = favoriteRepository.countByUserId(userId);
        int purchasedCount = downloadRecordRepository.countByUserId(userId);

        UserCenterResponse.UserOverviewResponse response = new UserCenterResponse.UserOverviewResponse();
        response.setUserId(user.getUserId());
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());
        response.setVipLevel(user.getVipLevel());
        response.setVipLevelName(vipConfig.getVipName());
        response.setDailyDownloadCount(user.getDailyDownloadCount());
        response.setDailyDownloadLimit(vipConfig.getDailyDownloadLimit());
        response.setRemainingDownloads(vipConfig.getDailyDownloadLimit() - user.getDailyDownloadCount());
        response.setTotalDownloadCount(user.getTotalDownloadCount());
        response.setVipExpireTime(user.getVipExpireTime() != null ? user.getVipExpireTime().toString() : "永久有效");
        response.setVipStatus(getVipStatus(user));
        response.setCartItemCount(cartItemCount);
        response.setFavoriteCount(favoriteCount);
        response.setPurchasedCount(purchasedCount);

        return response;
    }

    /**
     * 获取会员状态描述
     */
    private String getVipStatus(User user) {
        if (user.getVipLevel() == 0) {
            return "普通用户";
        } else if (user.getVipLevel() == 1) {
            if (user.getVipExpireTime() != null && user.getVipExpireTime().before(new Date())) {
                return "已过期";
            } else {
                return "有效";
            }
        } else if (user.getVipLevel() == 2) {
            return "永久有效";
        }
        return "未知";
    }

    /**
     * 获取已购资源列表（分页）
     */
    public UserCenterResponse.PurchasedResourcesResponse getPurchasedResources(Integer userId, Integer page, Integer size) {
        // 设置分页参数
        Pageable pageable = PageRequest.of(page - 1, size, Sort.by(Sort.Direction.DESC, "downloadTime"));

        // 查询下载记录
        Page<DownloadRecord> downloadPage = downloadRecordRepository.findByUserId(userId, pageable);

        // 获取产品信息并设置到下载记录中
        List<DownloadRecord> records = downloadPage.getContent();
        setProductInfoToDownloadRecords(records);

        UserCenterResponse.PurchasedResourcesResponse response = new UserCenterResponse.PurchasedResourcesResponse();
        response.setTotalCount((int) downloadPage.getTotalElements());
        response.setDownloadRecords(records);
        response.setCurrentPage(page);
        response.setPageSize(size);
        response.setTotalPages(downloadPage.getTotalPages());

        return response;
    }






    /**
     * 为下载记录设置产品信息
     */
    private void setProductInfoToDownloadRecords(List<DownloadRecord> records) {
        Set<Integer> productIds = records.stream()
                .map(DownloadRecord::getProductId)
                .collect(Collectors.toSet());

        if (!productIds.isEmpty()) {
            // 使用新添加的方法，只查询激活的产品
            Map<Integer, Product> productMap = productRepository.findByProductIdInAndIsActiveTrue(new ArrayList<>(productIds))
                    .stream()
                    .collect(Collectors.toMap(Product::getProductId, product -> product));

            for (DownloadRecord record : records) {
                Product product = productMap.get(record.getProductId());
                if (product != null) {
                    record.setProductName(product.getProductName());
                    record.setProductCode(product.getProductCode());
                    record.setCategory(product.getCategory());
                    record.setBrand(product.getBrand());
                    record.setPdfTemplateUrl(product.getPdfTemplateUrl());
                }
            }
        }
    }

    /**
     * 为收藏记录设置产品信息
     */
    private void setProductInfoToFavorites(List<Favorite> favorites) {
        Set<Integer> productIds = favorites.stream()
                .map(Favorite::getProductId)
                .collect(Collectors.toSet());

        if (!productIds.isEmpty()) {
            // 使用新添加的方法，只查询激活的产品
            Map<Integer, Product> productMap = productRepository.findByProductIdInAndIsActiveTrue(new ArrayList<>(productIds))
                    .stream()
                    .collect(Collectors.toMap(Product::getProductId, product -> product));

            for (Favorite favorite : favorites) {
                Product product = productMap.get(favorite.getProductId());
                if (product != null) {
                    favorite.setProductName(product.getProductName());
                    favorite.setProductCode(product.getProductCode());
                    favorite.setCategory(product.getCategory());
                    favorite.setBrand(product.getBrand());
                    favorite.setCurrentPrice(product.getCurrentPrice());
                    favorite.setPdfTemplateUrl(product.getPdfTemplateUrl());
                }
            }
        }
    }












    /**
     * 获取收藏列表（分页）
     */
    public UserCenterResponse.FavoriteListResponse getFavorites(Integer userId, Integer page, Integer size) {
        // 设置分页参数
        Pageable pageable = PageRequest.of(page - 1, size, Sort.by(Sort.Direction.DESC, "createdAt"));

        // 查询收藏记录
        Page<Favorite> favoritePage = favoriteRepository.findByUserId(userId, pageable);

        // 获取产品信息并设置到收藏记录中
        List<Favorite> favorites = favoritePage.getContent();
        setProductInfoToFavorites(favorites);

        UserCenterResponse.FavoriteListResponse response = new UserCenterResponse.FavoriteListResponse();
        response.setTotalCount((int) favoritePage.getTotalElements());
        response.setFavorites(favorites);
        response.setCurrentPage(page);
        response.setPageSize(size);
        response.setTotalPages(favoritePage.getTotalPages());

        return response;
    }



    /**
     * 添加收藏
     */
    public UserCenterResponse.OperationResult addFavorite(Integer userId, Integer productId) {
        // 检查产品是否存在
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new BusinessException("产品不存在"));

        // 检查是否已收藏
        Optional<Favorite> existingFavorite = favoriteRepository.findByUserIdAndProductId(userId, productId);
        if (existingFavorite.isPresent()) {
            throw new BusinessException("该产品已在收藏夹中");
        }

        // 添加收藏
        Favorite favorite = new Favorite();
        favorite.setUserId(userId);
        favorite.setProductId(productId);
        favorite.setCreatedAt(new Date());
        favoriteRepository.save(favorite);

        log.info("用户 {} 收藏产品 {}", userId, productId);

        UserCenterResponse.OperationResult result = new UserCenterResponse.OperationResult();
        result.setSuccess(true);
        result.setMessage("收藏成功");
        return result;
    }

    /**
     * 移除收藏
     */
    public UserCenterResponse.OperationResult removeFavorite(Integer userId, Integer productId) {
        // 检查收藏是否存在
        Favorite favorite = favoriteRepository.findByUserIdAndProductId(userId, productId)
                .orElseThrow(() -> new BusinessException("收藏记录不存在"));

        // 移除收藏
        favoriteRepository.delete(favorite);

        log.info("用户 {} 取消收藏产品 {}", userId, productId);

        UserCenterResponse.OperationResult result = new UserCenterResponse.OperationResult();
        result.setSuccess(true);
        result.setMessage("取消收藏成功");
        return result;
    }

    /**
     * 下载后自动收藏产品
     */
    public void autoFavoriteAfterDownload(Integer userId, Integer productId) {
        try {
            // 检查是否已收藏
            Optional<Favorite> existingFavorite = favoriteRepository.findByUserIdAndProductId(userId, productId);
            if (!existingFavorite.isPresent()) {
                // 自动添加收藏
                Favorite favorite = new Favorite();
                favorite.setUserId(userId);
                favorite.setProductId(productId);
                favorite.setCreatedAt(new Date());
                favoriteRepository.save(favorite);
                log.info("用户 {} 下载后自动收藏产品 {}", userId, productId);
            }
        } catch (Exception e) {
            log.error("自动收藏失败: {}", e.getMessage());
            // 自动收藏失败不影响主要下载流程
        }
    }

    /**
     * 获取购物车信息
     */
    public UserCenterResponse.ShoppingCartResponse getShoppingCart(Integer userId) {
        List<ShoppingCart> cartItems = shoppingCartRepository.findByUserId(userId);

        // 设置产品信息
        setProductInfoToCartItems(cartItems);

        // 计算总金额
        BigDecimal totalAmount = shoppingCartRepository.getTotalAmountByUserId(userId);

        UserCenterResponse.ShoppingCartResponse response = new UserCenterResponse.ShoppingCartResponse();
        response.setCartItems(cartItems);
        response.setTotalItems(cartItems.size());
        response.setTotalAmount(totalAmount);
        response.setSelectedAmount(totalAmount); // 默认全选

        return response;
    }

    /**
     * 为购物车商品设置产品信息
     */
    private void setProductInfoToCartItems(List<ShoppingCart> cartItems) {
        List<Integer> productIds = cartItems.stream()
                .map(ShoppingCart::getProductId)
                .collect(Collectors.toList());

        if (!productIds.isEmpty()) {
            Map<Integer, Product> productMap = productRepository.findByProductIdIn(productIds)
                    .stream()
                    .collect(Collectors.toMap(Product::getProductId, product -> product));

            for (ShoppingCart cartItem : cartItems) {
                Product product = productMap.get(cartItem.getProductId());
                if (product != null) {
                    cartItem.setProductName(product.getProductName());
                    cartItem.setProductCode(product.getProductCode());
                    cartItem.setCategory(product.getCategory());
                    cartItem.setBrand(product.getBrand());
                    cartItem.setPdfTemplateUrl(product.getPdfTemplateUrl());

                    // 如果购物车中的价格为null，使用产品当前价格
                    if (cartItem.getUnitPrice() == null) {
                        cartItem.setUnitPrice(product.getCurrentPrice());
                        cartItem.setTotalPrice(product.getCurrentPrice().multiply(BigDecimal.valueOf(cartItem.getQuantity())));
                    }
                }
            }
        }
    }

    /**
     * 添加商品到购物车
     */
    public UserCenterResponse.OperationResult addToCart(Integer userId, UserCenterRequest.AddToCartRequest request) {
        // 检查产品是否存在
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new BusinessException("产品不存在"));

        // 检查产品是否可用
        if (!product.getIsActive()) {
            throw new BusinessException("产品已下架");
        }

        // 检查是否已在购物车中
        Optional<ShoppingCart> existingCartItem = shoppingCartRepository.findByUserIdAndProductId(userId, request.getProductId());

        if (existingCartItem.isPresent()) {
            // 如果已存在，更新数量
            ShoppingCart cartItem = existingCartItem.get();
            int newQuantity = cartItem.getQuantity() + request.getQuantity();
            cartItem.setQuantity(newQuantity);
            cartItem.setTotalPrice(product.getCurrentPrice().multiply(BigDecimal.valueOf(newQuantity)));
            cartItem.setUpdatedAt(new Date());
            shoppingCartRepository.save(cartItem);
        } else {
            // 新增购物车商品
            ShoppingCart cartItem = new ShoppingCart();
            cartItem.setUserId(userId);
            cartItem.setProductId(request.getProductId());
            cartItem.setQuantity(request.getQuantity());
            cartItem.setUnitPrice(product.getCurrentPrice());
            cartItem.setTotalPrice(product.getCurrentPrice().multiply(BigDecimal.valueOf(request.getQuantity())));
            cartItem.setCreatedAt(new Date());
            cartItem.setUpdatedAt(new Date());
            shoppingCartRepository.save(cartItem);
        }

        log.info("用户 {} 添加产品 {} 到购物车，数量: {}", userId, request.getProductId(), request.getQuantity());

        UserCenterResponse.OperationResult result = new UserCenterResponse.OperationResult();
        result.setSuccess(true);
        result.setMessage("添加购物车成功");
        return result;
    }

    /**
     * 更新购物车商品数量
     */
    public UserCenterResponse.OperationResult updateCartQuantity(Integer userId, Integer cartId, Integer quantity) {
        if (quantity <= 0) {
            throw new BusinessException("数量必须大于0");
        }

        // 检查购物车商品是否存在且属于该用户
        ShoppingCart cartItem = shoppingCartRepository.findById(cartId)
                .orElseThrow(() -> new BusinessException("购物车商品不存在"));

        if (!cartItem.getUserId().equals(userId)) {
            throw new BusinessException("无权操作此购物车商品");
        }

        // 获取产品信息
        Product product = productRepository.findById(cartItem.getProductId())
                .orElseThrow(() -> new BusinessException("产品不存在"));

        // 更新数量和价格
        cartItem.setQuantity(quantity);
        cartItem.setTotalPrice(product.getCurrentPrice().multiply(BigDecimal.valueOf(quantity)));
        cartItem.setUpdatedAt(new Date());
        shoppingCartRepository.save(cartItem);

        log.info("用户 {} 更新购物车商品 {} 数量为 {}", userId, cartId, quantity);

        UserCenterResponse.OperationResult result = new UserCenterResponse.OperationResult();
        result.setSuccess(true);
        result.setMessage("更新数量成功");
        return result;
    }

    /**
     * 从购物车移除商品
     */
    public UserCenterResponse.OperationResult removeFromCart(Integer userId, Integer cartId) {
        // 检查购物车商品是否存在且属于该用户
        ShoppingCart cartItem = shoppingCartRepository.findById(cartId)
                .orElseThrow(() -> new BusinessException("购物车商品不存在"));

        if (!cartItem.getUserId().equals(userId)) {
            throw new BusinessException("无权操作此购物车商品");
        }

        shoppingCartRepository.delete(cartItem);

        log.info("用户 {} 从购物车移除商品 {}", userId, cartId);

        UserCenterResponse.OperationResult result = new UserCenterResponse.OperationResult();
        result.setSuccess(true);
        result.setMessage("移除成功");
        return result;
    }

    /**
     * 清空购物车
     */
    public UserCenterResponse.OperationResult clearCart(Integer userId) {
        shoppingCartRepository.deleteByUserId(userId);

        log.info("用户 {} 清空购物车", userId);

        UserCenterResponse.OperationResult result = new UserCenterResponse.OperationResult();
        result.setSuccess(true);
        result.setMessage("购物车已清空");
        return result;
    }

    /**
     * 结算购物车
     */
    @Transactional
    public UserCenterResponse.CheckoutResponse checkout(Integer userId, UserCenterRequest.CheckoutRequest request) {
        if (request.getCartIds() == null || request.getCartIds().isEmpty()) {
            throw new BusinessException("请选择要结算的商品");
        }

        // 获取选中的购物车商品
        List<ShoppingCart> selectedCartItems = shoppingCartRepository.findAllById(request.getCartIds());

        // 过滤出属于当前用户的商品
        selectedCartItems = selectedCartItems.stream()
                .filter(item -> item.getUserId().equals(userId))
                .collect(Collectors.toList());

        if (selectedCartItems.isEmpty()) {
            throw new BusinessException("未找到有效的购物车商品");
        }

        // 计算总金额
        BigDecimal totalAmount = selectedCartItems.stream()
                .map(ShoppingCart::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 创建订单（这里简化处理，实际应该创建完整的订单流程）
//        Orders order = new Orders();
//        order.setUserId(userId);
//        order.setOrderStatus("PENDING");
//        order.setTotalAmount(totalAmount);
//        order.setOrderDate(new Date());
//        order.setShippingAddress("虚拟商品，无需物流");
//        Orders savedOrder = orderRepository.save(order);
//
//        // 从购物车中移除已结算的商品
//        for (ShoppingCart cartItem : selectedCartItems) {
//            shoppingCartRepository.delete(cartItem);
//        }
//
//        log.info("用户 {} 结算购物车，订单ID: {}，总金额: {}", userId, savedOrder.getOrderId(), totalAmount);
//
//        UserCenterResponse.CheckoutResponse response = new UserCenterResponse.CheckoutResponse();
//        response.setSuccess(true);
//        response.setMessage("结算成功");
//        response.setOrderId(savedOrder.getOrderId());
//        response.setTotalAmount(totalAmount);

        // 这里可以集成支付流程
        // response.setPaymentInfo(paymentService.createPayment(order));

        return null;
    }
}