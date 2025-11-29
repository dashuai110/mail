package com.citc.reporting.service;

import com.citc.reporting.Request.OrderRequest;
import com.citc.reporting.Request.PaymentRequest;
import com.citc.reporting.Response.OrderResponse;
import com.citc.reporting.dao.entity.*;
import com.citc.reporting.dao.mapper.*;
import com.citc.reporting.service.inter.PaymentService;
import com.citc.reporting.util.BusinessException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    @Qualifier("alipayService")
    private PaymentService alipayService;

    @Autowired
    @Qualifier("wechatPayService")
    private PaymentService wechatPayService;


    @Autowired
    private UserRepository userRepository;

    @Autowired
    @Qualifier("stripePaymentService")
    private PaymentService stripePaymentService;


    /**
     * 创建订单
     */
    @Transactional
    public OrderResponse createOrder(OrderRequest request, Integer userId, String clientIp) {
        // 根据userId获取User实体
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException("用户不存在"));

        // 验证商品库存和价格
        validateOrderItems(request.getItems());

        // 计算总金额
        BigDecimal totalAmount = calculateTotalAmount(request.getItems());

        // 创建订单
        Order order = new Order();
        order.setUser(user);  // 设置User对象
        order.setOrderStatus("PENDING");
        order.setTotalAmount(totalAmount);
        order.setShippingAddress(request.getShippingAddress());
        order.setOrderDate(Timestamp.valueOf(LocalDateTime.now()));

        order = orderRepository.save(order);

        // 创建订单项
        for (OrderRequest.OrderItemRequest itemRequest : request.getItems()) {
            // 获取Product实体
            Product product = productRepository.findById(itemRequest.getProductId())
                    .orElseThrow(() -> new BusinessException("商品不存在: " + itemRequest.getProductId()));

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);  // 设置Order对象
            orderItem.setProduct(product);  // 设置Product对象
            orderItem.setQuantity(itemRequest.getQuantity());
            orderItem.setUnitPrice(itemRequest.getUnitPrice());
            orderItem.setSubtotal(itemRequest.getUnitPrice().multiply(BigDecimal.valueOf(itemRequest.getQuantity())));

            orderItemRepository.save(orderItem);

            // 更新商品库存
            updateProductStock(itemRequest.getProductId(), itemRequest.getQuantity());
        }

        // 创建支付记录
        // 创建支付记录
        Payment payment = new Payment();
        payment.setOrderId(order.getOrderId());
        payment.setPaymentMethod(request.getPaymentMethod().name());
        payment.setPaymentAmount(totalAmount);
        payment.setPaymentStatus("PENDING");
        payment.setOutTradeNo(generateOutTradeNo());
        payment.setCreatedAt(LocalDateTime.now());
        payment.setUpdatedAt(LocalDateTime.now());

        payment = paymentRepository.save(payment);

        // 调用支付服务
        Map<String, Object> paymentResult;
        PaymentService paymentService = getPaymentService(request.getPaymentMethod());
        paymentResult = paymentService.createPayment(payment, clientIp);

        // 构建响应
        return buildOrderResponse(order, payment, paymentResult);
    }



    /**
     * 根据外部订单号查询支付记录
     */
    public Optional<Payment> findByOutTradeNo(String outTradeNo) {
        return paymentRepository.findByOutTradeNo(outTradeNo);
    }

    @Transactional
    public void updatePaymentStatus(String outTradeNo, String status, String transactionId) {
        Payment payment = paymentRepository.findByOutTradeNo(outTradeNo)
                .orElseThrow(() -> new RuntimeException("支付记录不存在"));

        payment.setPaymentStatus(status);
        if (transactionId != null) {
            payment.setTransactionId(transactionId);
        }
        if ("SUCCESS".equals(status)) {
            payment.setPaidAt(LocalDateTime.now());
        }
        payment.setUpdatedAt(LocalDateTime.now());

        paymentRepository.save(payment);
    }


    /**
     * 处理支付
     */
    public OrderResponse processPayment(PaymentRequest request, String clientIp) {
        Payment payment = paymentRepository.findByOrderId(request.getOrderId())
                .orElseThrow(() -> new BusinessException("支付记录不存在"));

        if (!"PENDING".equals(payment.getPaymentStatus())) {
            throw new BusinessException("订单已支付或已取消");
        }

        // 调用支付服务
        Map<String, Object> paymentResult;
        PaymentService paymentService = getPaymentService(request.getPaymentMethod());
        paymentResult = paymentService.createPayment(payment, clientIp);

        // 更新支付方式（如果改变了支付方式）
        if (!payment.getPaymentMethod().equals(request.getPaymentMethod().name())) {
            payment.setPaymentMethod(request.getPaymentMethod().name());
            paymentRepository.save(payment);
        }

        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new BusinessException("订单不存在"));

        return buildOrderResponse(order, payment, paymentResult);
    }

    /**
     * 查询订单详情
     */
    public OrderResponse getOrderDetail(Integer orderId, Integer userId) {
        Order order = orderRepository.findByOrderIdAndUserUserId(orderId, userId)
                .orElseThrow(() -> new BusinessException("订单不存在或无权访问"));

        Payment payment = paymentRepository.findByOrderId(orderId).orElse(null);
        List<OrderItem> orderItems = orderItemRepository.findByOrderOrderId(orderId);

        return buildOrderResponse(order, payment, orderItems, null);
    }

    /**
     * 处理支付回调
     */
    @Transactional
    public boolean handlePaymentCallback(String outTradeNo, String paymentMethod,
                                         String transactionId, boolean success) {
        Payment payment = paymentRepository.findByOutTradeNo(outTradeNo)
                .orElse(null);

        if (payment == null) {
            log.error("支付回调：支付记录不存在，outTradeNo: {}", outTradeNo);
            return false;
        }

        if (!"PENDING".equals(payment.getPaymentStatus())) {
            log.warn("支付回调：订单状态已更新，outTradeNo: {}", outTradeNo);
            return true;
        }

        String newPaymentStatus = success ? "SUCCESS" : "FAILED";
        String newOrderStatus = success ? "PAID" : "FAILED";

        // 更新支付状态
        int updated = paymentRepository.updatePaymentStatus(outTradeNo, newPaymentStatus, transactionId);

        if (updated > 0) {
            // 更新订单状态
            orderRepository.updateOrderStatus(payment.getOrderId(), newOrderStatus);
            log.info("支付回调处理完成，outTradeNo: {}, 支付状态: {}, 订单状态: {}",
                    outTradeNo, newPaymentStatus, newOrderStatus);
            return true;
        }

        return false;
    }

    private void validateOrderItems(List<OrderRequest.OrderItemRequest> items) {
        for (OrderRequest.OrderItemRequest item : items) {
            Product product = productRepository.findById(item.getProductId())
                    .orElseThrow(() -> new BusinessException("商品不存在: " + item.getProductId()));

            if (!product.getIsActive()) {
                throw new BusinessException("商品已下架: " + product.getProductName());
            }

            if (product.getStockQuantity() < item.getQuantity()) {
                throw new BusinessException("商品库存不足: " + product.getProductName() + "，当前库存: " + product.getStockQuantity());
            }

            // 验证价格（可选）
            if (item.getUnitPrice().compareTo(product.getCurrentPrice()) != 0) {
                log.warn("商品价格发生变化，商品ID: {}, 请求价格: {}, 当前价格: {}",
                        item.getProductId(), item.getUnitPrice(), product.getCurrentPrice());
                // 可以选择更新为最新价格或抛出异常
                // throw new BusinessException("商品价格已更新，请重新下单");
            }
        }
    }

    private BigDecimal calculateTotalAmount(List<OrderRequest.OrderItemRequest> items) {
        return items.stream()
                .map(item -> item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private void updateProductStock(Integer productId, Integer quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new BusinessException("商品不存在: " + productId));

        int newStock = product.getStockQuantity() - quantity;
        if (newStock < 0) {
            throw new BusinessException("商品库存不足: " + product.getProductName());
        }

        product.setStockQuantity(newStock);
        productRepository.save(product);
    }

    // 更新getPaymentService方法，添加Stripe支付方式
    private PaymentService getPaymentService(OrderRequest.PaymentMethod paymentMethod) {
        switch (paymentMethod) {
            case ALIPAY:
                return alipayService;
            case WECHAT:
                return wechatPayService;
            case STRIPE:  // 添加Stripe支付
                return stripePaymentService;
            default:
                throw new BusinessException("不支持的支付方式: " + paymentMethod);
        }
    }

    private String generateOutTradeNo() {
        return "ORDER_" + System.currentTimeMillis() + "_" + UUID.randomUUID().toString().substring(0, 8);
    }

    private OrderResponse buildOrderResponse(Order order, Payment payment,
                                             Map<String, Object> paymentResult) {
        List<OrderItem> orderItems = orderItemRepository.findByOrderOrderId(order.getOrderId());
        return buildOrderResponse(order, payment, orderItems, paymentResult);
    }


    @Transactional
    public void updateOrderStatus(Integer orderId, String status, String transactionId) {
        try {
            // 查找订单
            Order order = orderRepository.findById(orderId)
                    .orElseThrow(() -> new RuntimeException("订单不存在: " + orderId));

            // 更新订单状态
            order.setOrderStatus(status);
            orderRepository.save(order);

            // 更新支付记录状态
            Payment payment = paymentRepository.findByOrderId(orderId)
                    .orElseThrow(() -> new RuntimeException("支付记录不存在"));

            payment.setPaymentStatus("SUCCESS");
            payment.setTransactionId(transactionId);
            payment.setPaidAt(LocalDateTime.now());
            paymentRepository.save(payment);

            log.info("订单状态更新完成，订单ID: {}, 状态: {}, 交易号: {}",
                    orderId, status, transactionId);

        } catch (Exception e) {
            log.error("更新订单状态失败，订单ID: {}, 错误: {}", orderId, e.getMessage(), e);
            throw new RuntimeException("更新订单状态失败", e);
        }
    }


    // 在buildOrderResponse方法中，更新支付信息构建
    private OrderResponse buildOrderResponse(Order order, Payment payment,
                                             List<OrderItem> orderItems,
                                             Map<String, Object> paymentResult) {
        OrderResponse response = new OrderResponse();
        response.setOrderId(order.getOrderId());
        response.setOrderStatus(order.getOrderStatus());
        response.setTotalAmount(order.getTotalAmount());
        response.setOrderDate(order.getOrderDate().toLocalDateTime());
        response.setShippingAddress(order.getShippingAddress());

        // 设置订单项
        List<OrderResponse.OrderItemResponse> itemResponses = orderItems.stream()
                .map(item -> {
                    OrderResponse.OrderItemResponse itemResponse = new OrderResponse.OrderItemResponse();
                    itemResponse.setProductId(item.getProduct().getProductId());

                    String productName = productRepository.findById(item.getProduct().getProductId())
                            .map(Product::getProductName)
                            .orElse("未知商品");
                    itemResponse.setProductName(productName);

                    itemResponse.setQuantity(item.getQuantity());
                    itemResponse.setUnitPrice(item.getUnitPrice());
                    itemResponse.setSubtotal(item.getSubtotal());
                    return itemResponse;
                })
                .collect(Collectors.toList());
        response.setItems(itemResponses);

        // 设置支付信息
        if (payment != null) {
            OrderResponse.PaymentResponse paymentResponse = new OrderResponse.PaymentResponse();
            paymentResponse.setPaymentId(payment.getPaymentId());
            paymentResponse.setPaymentMethod(payment.getPaymentMethod());
            paymentResponse.setPaymentStatus(payment.getPaymentStatus());
            paymentResponse.setPaymentAmount(payment.getPaymentAmount());
            paymentResponse.setOutTradeNo(payment.getOutTradeNo());

            if (paymentResult != null) {
                // 兼容不同支付方式的返回结果
                paymentResponse.setQrCodeUrl((String) paymentResult.get("qrCodeUrl"));
                paymentResponse.setPaymentUrl((String) paymentResult.get("paymentUrl")); // Stripe支付URL
                paymentResponse.setClientSecret((String) paymentResult.get("clientSecret")); // Stripe客户端密钥
                paymentResponse.setPaymentIntentId((String) paymentResult.get("paymentIntentId")); // Stripe支付意图ID
                paymentResponse.setPublicKey((String) paymentResult.get("publicKey")); // Stripe公钥
            }

            response.setPayment(paymentResponse);
        }

        return response;
    }




    /**
     * 获取用户订单列表
     */
    public List<OrderResponse> getUserOrders(Integer userId) {
        List<Order> orders = orderRepository.findByUserUserId(userId);
        return orders.stream()
                .map(order -> {
                    Payment payment = paymentRepository.findByOrderId(order.getOrderId()).orElse(null);
                    List<OrderItem> orderItems = orderItemRepository.findByOrderOrderId(order.getOrderId());
                    return buildOrderResponse(order, payment, orderItems, null);
                })
                .collect(Collectors.toList());
    }
}