package com.citc.reporting.service;

import com.citc.reporting.dao.entity.Payment;
import com.citc.reporting.dao.entity.VipPayment;
import com.citc.reporting.dao.mapper.VipPaymentRepository;
import com.citc.reporting.service.inter.PaymentService;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.Event;
import com.stripe.model.PaymentIntent;
import com.stripe.model.PaymentIntentCollection;
import com.stripe.model.Refund;
import com.stripe.model.checkout.Session;
import com.stripe.net.Webhook;
import com.stripe.param.PaymentIntentCreateParams;
import com.stripe.param.RefundCreateParams;
import com.stripe.param.checkout.SessionCreateParams;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.math.BigDecimal;
import java.util.*;

@Slf4j
@Service("stripePaymentService")
public class StripePaymentService implements PaymentService {

    @Value("${stripe.secret-key:sk_test_your_test_key}")
    private String secretKey;

    @Value("${stripe.public-key:pk_test_your_test_key}")
    private String publicKey;

    @Value("${stripe.webhook-secret:whsec_your_webhook_secret}")
    private String webhookSecret;

    @Value("${app.domain:http://localhost:8080}")
    private String appDomain;

    @Autowired
    private OrderService orderService;

    @Autowired
    private VipPaymentRepository vipPaymentRepository;

    @Autowired
    private VipService vipService;

    @PostConstruct
    public void init() {
        Stripe.apiKey = secretKey;
        log.info("Stripe支付服务初始化完成，使用密钥: {}", secretKey.substring(0, Math.min(8, secretKey.length())) + "...");
    }

    /**
     * 创建普通订单支付 - 保持原有方法不变
     */
    @Override
    public Map<String, Object> createPayment(Payment payment, String clientIp) {
        try {
            // 验证支付参数
            if (payment.getPaymentAmount() == null || payment.getPaymentAmount().compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("支付金额必须大于0");
            }
            if (payment.getOrderId() == null) {
                throw new IllegalArgumentException("订单ID不能为空");
            }

            // 将金额转换为分（Stripe要求最小单位）
            long amount = payment.getPaymentAmount()
                    .multiply(BigDecimal.valueOf(100))
                    .longValue();

            log.info("创建Stripe支付会话，订单ID: {}, 金额: {} 分", payment.getOrderId(), amount);

            // 创建Stripe支付会话
            SessionCreateParams params = SessionCreateParams.builder()
                    .addPaymentMethodType(SessionCreateParams.PaymentMethodType.CARD)
                    // 暂时只启用信用卡，避免配置复杂化
                    // .addPaymentMethodType(SessionCreateParams.PaymentMethodType.ALIPAY)
                    // .addPaymentMethodType(SessionCreateParams.PaymentMethodType.WECHAT_PAY)
                    .setMode(SessionCreateParams.Mode.PAYMENT)
                    .setSuccessUrl(appDomain + "/atp-reporting/api/payment/stripe/success?session_id={CHECKOUT_SESSION_ID}")
                    .setCancelUrl(appDomain + "/atp-reporting/api/payment/stripe/cancel")
                    .setCustomerEmail(getCustomerEmail(payment.getOrderId()))
                    .addLineItem(
                            SessionCreateParams.LineItem.builder()
                                    .setQuantity(1L)
                                    .setPriceData(
                                            SessionCreateParams.LineItem.PriceData.builder()
                                                    .setCurrency("usd")
                                                    .setUnitAmount(amount)
                                                    .setProductData(
                                                            SessionCreateParams.LineItem.PriceData.ProductData.builder()
                                                                    .setName("Order #" + payment.getOrderId())
                                                                    .setDescription("Payment for order " + payment.getOrderId())
                                                                    .build())
                                                    .build())
                                    .build())
                    .putMetadata("orderId", payment.getOrderId().toString())
                    .putMetadata("outTradeNo", payment.getOutTradeNo())
                    .setPaymentIntentData(
                            SessionCreateParams.PaymentIntentData.builder()
                                    .putMetadata("orderId", payment.getOrderId().toString())
                                    .putMetadata("outTradeNo", payment.getOutTradeNo())
                                    .build())
                    .build();

            log.debug("Stripe请求参数构建完成，开始创建会话");
            Session session = Session.create(params);

            Map<String, Object> result = new HashMap<>();
            result.put("sessionId", session.getId());
            result.put("paymentUrl", session.getUrl());
            result.put("publicKey", publicKey);
            result.put("paymentIntentId", session.getPaymentIntent());

            log.info("Stripe支付会话创建成功，订单ID: {}, Session ID: {}", payment.getOrderId(), session.getId());
            return result;

        } catch (StripeException e) {
            log.error("Stripe支付创建失败，订单ID: {}, Stripe错误: {}, 错误代码: {}",
                    payment.getOrderId(), e.getMessage(), e.getCode(), e);
            throw new RuntimeException("Stripe支付创建失败: " + e.getMessage() + " (代码: " + e.getCode() + ")", e);
        } catch (Exception e) {
            log.error("创建Stripe支付时发生未知异常，订单ID: {}, 错误: {}", payment.getOrderId(), e.getMessage(), e);
            throw new RuntimeException("支付系统异常: " + e.getMessage(), e);
        }
    }

    /**
     * 创建会员支付 - 新增方法
     */
    @Override
    public Map<String, Object> createVipPayment(VipPayment payment, String clientIp) {
        try {
            // 验证支付参数
            if (payment.getAmount() == null || payment.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("支付金额必须大于0");
            }

            // 生成唯一的外部订单号
            if (payment.getOutTradeNo() == null) {
                payment.setOutTradeNo(generateVipOutTradeNo());
            }

            // 将金额转换为分（Stripe要求最小单位）
            long amount = payment.getAmount()
                    .multiply(BigDecimal.valueOf(100))
                    .longValue();

            log.info("创建会员Stripe支付会话，会员支付ID: {}, 金额: {} {}, 外部订单号: {}",
                    payment.getId(), payment.getAmount(), payment.getCurrency(), payment.getOutTradeNo());

            // 设置支付过期时间（30分钟）
            Calendar calendar = Calendar.getInstance();
            calendar.add(Calendar.MINUTE, 30);
            payment.setExpiresAt(calendar.getTime());
            vipPaymentRepository.save(payment);

            // 创建Stripe支付会话 - 专门为会员支付定制
            SessionCreateParams params = SessionCreateParams.builder()
                    .addPaymentMethodType(SessionCreateParams.PaymentMethodType.CARD)
                    .setMode(SessionCreateParams.Mode.PAYMENT)
                    .setSuccessUrl(appDomain + "/api/payment/stripe/vip/success?session_id={CHECKOUT_SESSION_ID}")
                    .setCancelUrl(appDomain + "/api/payment/stripe/vip/cancel")
                    .setCustomerEmail(getVipCustomerEmail(payment.getUserId()))
                    .addLineItem(
                            SessionCreateParams.LineItem.builder()
                                    .setQuantity(1L)
                                    .setPriceData(
                                            SessionCreateParams.LineItem.PriceData.builder()
                                                    .setCurrency(payment.getCurrency().toLowerCase())
                                                    .setUnitAmount(amount)
                                                    .setProductData(
                                                            SessionCreateParams.LineItem.PriceData.ProductData.builder()
                                                                    .setName(payment.getVipName())
                                                                    .setDescription("VIP Membership - " + payment.getVipName())
                                                                    .addImage("https://your-domain.com/images/vip-icon.png") // 可以添加会员图标
                                                                    .build())
                                                    .build())
                                    .build())
                    .putMetadata("vipPaymentId", payment.getId().toString())
                    .putMetadata("userId", payment.getUserId().toString())
                    .putMetadata("vipLevel", payment.getVipLevel().toString())
                    .putMetadata("vipName", payment.getVipName())
                    .putMetadata("outTradeNo", payment.getOutTradeNo())
                    .putMetadata("paymentType", "VIP_MEMBERSHIP") // 标记为会员支付
                    .setPaymentIntentData(
                            SessionCreateParams.PaymentIntentData.builder()
                                    .putMetadata("vipPaymentId", payment.getId().toString())
                                    .putMetadata("userId", payment.getUserId().toString())
                                    .putMetadata("vipLevel", payment.getVipLevel().toString())
                                    .putMetadata("vipName", payment.getVipName())
                                    .putMetadata("outTradeNo", payment.getOutTradeNo())
                                    .putMetadata("paymentType", "VIP_MEMBERSHIP")
                                    .build())
                    .setExpiresAt(calendar.getTimeInMillis() / 1000) // Stripe使用秒时间戳
                    .build();

            Session session = Session.create(params);

            // 更新支付记录
            payment.setStripeSessionId(session.getId());
            payment.setStripePaymentIntentId(session.getPaymentIntent());
            vipPaymentRepository.save(payment);

            Map<String, Object> result = new HashMap<>();
            result.put("sessionId", session.getId());
            result.put("paymentUrl", session.getUrl());
            result.put("publicKey", publicKey);
            result.put("paymentIntentId", session.getPaymentIntent());
            result.put("outTradeNo", payment.getOutTradeNo());
            result.put("expiresAt", payment.getExpiresAt());
            result.put("vipName", payment.getVipName());
            result.put("vipLevel", payment.getVipLevel());

            log.info("会员Stripe支付会话创建成功，会员支付ID: {}, Session ID: {}", payment.getId(), session.getId());
            return result;

        } catch (StripeException e) {
            log.error("会员Stripe支付创建失败，会员支付ID: {}, Stripe错误: {}, 错误代码: {}",
                    payment.getId(), e.getMessage(), e.getCode(), e);
            throw new RuntimeException("会员支付创建失败: " + e.getMessage() + " (代码: " + e.getCode() + ")", e);
        } catch (Exception e) {
            log.error("创建会员Stripe支付时发生未知异常，会员支付ID: {}, 错误: {}", payment.getId(), e.getMessage(), e);
            throw new RuntimeException("会员支付系统异常: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean handlePaymentCallback(Map<String, String> params) {
        // 这个方法用于处理同步回调，Stripe主要使用Webhook异步回调
        String sessionId = params.get("session_id");
        if (sessionId != null) {
            try {
                Session session = Session.retrieve(sessionId);
                String paymentIntentId = session.getPaymentIntent();

                // 检查支付类型
                String paymentType = session.getMetadata().get("paymentType");
                if ("VIP_MEMBERSHIP".equals(paymentType)) {
                    return handleVipPaymentSuccess(paymentIntentId);
                } else {
                    return handlePaymentSuccess(paymentIntentId);
                }
            } catch (StripeException e) {
                log.error("处理Stripe支付回调失败: {}", e.getMessage(), e);
                return false;
            }
        }
        return false;
    }

    @Override
    public Map<String, Object> queryPaymentStatus(String outTradeNo) {
        try {
            // 先尝试查询会员支付
            Optional<VipPayment> vipPaymentOpt = vipPaymentRepository.findByOutTradeNo(outTradeNo);
            if (vipPaymentOpt.isPresent()) {
                VipPayment payment = vipPaymentOpt.get();
                Map<String, Object> result = new HashMap<>();
                result.put("paymentType", "VIP_MEMBERSHIP");
                result.put("status", payment.getPaymentStatus());
                result.put("outTradeNo", payment.getOutTradeNo());
                result.put("amount", payment.getAmount());
                result.put("currency", payment.getCurrency());
                result.put("vipName", payment.getVipName());
                result.put("vipLevel", payment.getVipLevel());
                result.put("createdAt", payment.getCreatedAt());
                result.put("paidAt", payment.getPaidAt());

                // 如果支付成功，查询Stripe详情
                if ("SUCCESS".equals(payment.getPaymentStatus()) && payment.getStripePaymentIntentId() != null) {
                    try {
                        PaymentIntent paymentIntent = PaymentIntent.retrieve(payment.getStripePaymentIntentId());
                        result.put("stripeStatus", paymentIntent.getStatus());
                        result.put("paymentMethod", paymentIntent.getPaymentMethodTypes());
                    } catch (StripeException e) {
                        log.warn("查询Stripe支付详情失败: {}", e.getMessage());
                    }
                }

                return result;
            }

            // 如果不是会员支付，使用原有逻辑查询普通订单支付
            Map<String, Object> params = new HashMap<>();
            params.put("limit", 1);
            Map<String, String> queryParams = new HashMap<>();
            queryParams.put("query", "metadata['outTradeNo']:'" + outTradeNo + "'");

            PaymentIntentCollection paymentIntents = PaymentIntent.list(params);
            if (!paymentIntents.getData().isEmpty()) {
                PaymentIntent paymentIntent = paymentIntents.getData().get(0);
                Map<String, Object> result = new HashMap<>();
                result.put("paymentType", "ORDER");
                result.put("status", paymentIntent.getStatus());
                result.put("paymentIntentId", paymentIntent.getId());
                result.put("amount", paymentIntent.getAmount());
                result.put("currency", paymentIntent.getCurrency());
                return result;
            }

            return Collections.singletonMap("error", "支付记录不存在");
        } catch (StripeException e) {
            log.error("查询Stripe支付状态失败: {}", e.getMessage(), e);
            return Collections.singletonMap("error", "查询失败");
        } catch (Exception e) {
            log.error("查询支付状态失败: {}", e.getMessage(), e);
            return Collections.singletonMap("error", "查询失败");
        }
    }

    @Override
    public boolean refundPayment(String paymentIntentId, String reason) {
        try {
            RefundCreateParams params = RefundCreateParams.builder()
                    .setPaymentIntent(paymentIntentId)
                    .setReason(RefundCreateParams.Reason.REQUESTED_BY_CUSTOMER)
                    .build();

            Refund refund = Refund.create(params);
            log.info("Stripe退款成功，PaymentIntent ID: {}, 退款ID: {}", paymentIntentId, refund.getId());
            return true;
        } catch (StripeException e) {
            log.error("Stripe退款失败: {}", e.getMessage(), e);
            return false;
        }
    }

    /**
     * 验证Stripe Webhook签名
     */
    public boolean verifyWebhookSignature(String payload, String sigHeader) {
        try {
            log.info("开始验证Webhook签名，签名头长度: {}, 载荷长度: {}",
                    sigHeader != null ? sigHeader.length() : 0,
                    payload != null ? payload.length() : 0);

            // 检查必要的参数
            if (payload == null || payload.isEmpty()) {
                log.error("Webhook载荷为空");
                return false;
            }

            if (sigHeader == null || sigHeader.isEmpty()) {
                log.error("Webhook签名头为空");
                return false;
            }

            if (webhookSecret == null || webhookSecret.isEmpty() || webhookSecret.startsWith("whsec_your_webhook_secret")) {
                log.error("Webhook密钥未正确配置");
                return false;
            }

            // 使用Stripe官方方法验证Webhook签名
            Event event = Webhook.constructEvent(payload, sigHeader, webhookSecret);
            log.info("Webhook签名验证成功，事件类型: {}", event.getType());
            return true;

        } catch (Exception e) {
            log.error("Webhook签名验证失败: {}", e.getMessage(), e);
            return false;
        }
    }

    /**
     * 处理Webhook事件
     */
    public boolean handleWebhookEvent(Event event) {
        try {
            switch (event.getType()) {
                case "payment_intent.succeeded":
                    PaymentIntent paymentIntent = (PaymentIntent) event.getData().getObject();
                    // 检查支付类型
                    String paymentType = paymentIntent.getMetadata().get("paymentType");
                    if ("VIP_MEMBERSHIP".equals(paymentType)) {
                        return handleVipPaymentSuccess(paymentIntent.getId());
                    } else {
                        return handlePaymentSuccess(paymentIntent.getId());
                    }

                case "payment_intent.payment_failed":
                    PaymentIntent failedPaymentIntent = (PaymentIntent) event.getData().getObject();
                    handlePaymentFailed(failedPaymentIntent);
                    return true;

                case "checkout.session.completed":
                    Session session = (Session) event.getData().getObject();
                    handleCheckoutSessionCompleted(session);
                    return true;

                default:
                    log.info("未处理的Stripe事件类型: {}", event.getType());
                    return false;
            }
        } catch (Exception e) {
            log.error("处理Stripe Webhook事件失败: {}", e.getMessage(), e);
            return false;
        }
    }

    /**
     * 处理普通订单支付成功
     */
    public boolean handlePaymentSuccess(String paymentIntentId) {
        try {
            PaymentIntent paymentIntent = PaymentIntent.retrieve(paymentIntentId);

            if ("succeeded".equals(paymentIntent.getStatus())) {
                String outTradeNo = paymentIntent.getMetadata().get("outTradeNo");
                String orderIdStr = paymentIntent.getMetadata().get("orderId");
                String transactionId = paymentIntent.getId();

                log.info("Stripe支付成功，PaymentIntent ID: {}, 外部订单号: {}, 订单ID: {}",
                        paymentIntentId, outTradeNo, orderIdStr);

                if (orderIdStr != null) {
                    Integer orderId = Integer.parseInt(orderIdStr);
                    // 调用订单服务更新订单状态
                    orderService.updateOrderStatus(orderId, "PAID", transactionId);
                    log.info("订单状态更新成功，订单ID: {}", orderId);
                    return true;
                } else {
                    log.error("支付成功但未找到订单ID，PaymentIntent ID: {}", paymentIntentId);
                    return false;
                }
            }
            return false;

        } catch (StripeException e) {
            log.error("处理Stripe支付成功回调失败: {}", e.getMessage(), e);
            return false;
        } catch (NumberFormatException e) {
            log.error("订单ID格式错误: {}", e.getMessage());
            return false;
        }
    }

    /**
     * 处理会员支付成功
     */
    public boolean handleVipPaymentSuccess(String paymentIntentId) {
        try {
            PaymentIntent paymentIntent = PaymentIntent.retrieve(paymentIntentId);

            if ("succeeded".equals(paymentIntent.getStatus())) {
                String vipPaymentIdStr = paymentIntent.getMetadata().get("vipPaymentId");
                String userIdStr = paymentIntent.getMetadata().get("userId");
                String vipLevelStr = paymentIntent.getMetadata().get("vipLevel");
                String outTradeNo = paymentIntent.getMetadata().get("outTradeNo");

                log.info("会员Stripe支付成功，PaymentIntent ID: {}, 会员支付ID: {}, 用户ID: {}, VIP等级: {}",
                        paymentIntentId, vipPaymentIdStr, userIdStr, vipLevelStr);

                if (vipPaymentIdStr != null) {
                    Integer vipPaymentId = Integer.parseInt(vipPaymentIdStr);
                    Optional<VipPayment> paymentOpt = vipPaymentRepository.findById(vipPaymentId);

                    if (paymentOpt.isPresent()) {
                        VipPayment payment = paymentOpt.get();

                        // 更新支付记录
                        payment.setPaymentStatus("SUCCESS");
                        payment.setTransactionId(paymentIntentId);
                        payment.setPaidAt(new Date());
                        payment.setPaymentMethod(paymentIntent.getPaymentMethodTypes() != null &&
                                !paymentIntent.getPaymentMethodTypes().isEmpty() ?
                                paymentIntent.getPaymentMethodTypes().get(0) : "card");
                        vipPaymentRepository.save(payment);

                        // 激活用户会员
                        if (userIdStr != null && vipLevelStr != null) {
                            Integer userId = Integer.parseInt(userIdStr);
                            Integer vipLevel = Integer.parseInt(vipLevelStr);

                            // 调用VIP服务激活会员
                            vipService.activateUserVip(userId, vipLevel);
                            log.info("用户会员激活成功，用户ID: {}, VIP等级: {}", userId, vipLevel);
                        }

                        return true;
                    } else {
                        log.error("支付成功但未找到会员支付记录，支付ID: {}", vipPaymentId);
                        return false;
                    }
                } else {
                    log.error("支付成功但未找到会员支付ID，PaymentIntent ID: {}", paymentIntentId);
                    return false;
                }
            }
            return false;

        } catch (StripeException e) {
            log.error("处理会员Stripe支付成功回调失败: {}", e.getMessage(), e);
            return false;
        } catch (NumberFormatException e) {
            log.error("会员支付记录ID格式错误: {}", e.getMessage());
            return false;
        }
    }

    /**
     * 处理支付失败
     */
    private void handlePaymentFailed(PaymentIntent paymentIntent) {
        String paymentIntentId = paymentIntent.getId();
        String errorMessage = paymentIntent.getLastPaymentError() != null ?
                paymentIntent.getLastPaymentError().getMessage() : "未知错误";

        log.warn("Stripe支付失败，PaymentIntent ID: {}, 错误: {}", paymentIntentId, errorMessage);

        // 可以在这里添加支付失败的业务逻辑，如发送通知等
    }

    /**
     * 处理Checkout会话完成
     */
    private void handleCheckoutSessionCompleted(Session session) {
        log.info("Stripe Checkout会话完成，Session ID: {}", session.getId());
        // 可以在这里处理Checkout会话完成后的业务逻辑
    }

    /**
     * 查询支付状态
     */
    public String getPaymentStatus(String paymentIntentId) {
        try {
            PaymentIntent paymentIntent = PaymentIntent.retrieve(paymentIntentId);
            return paymentIntent.getStatus();
        } catch (StripeException e) {
            log.error("查询Stripe支付状态失败: {}", e.getMessage(), e);
            return "unknown";
        }
    }

    /**
     * 退款处理
     */
    public boolean refundPayment(String paymentIntentId, BigDecimal amount) {
        try {
            com.stripe.model.Refund.create(
                    com.stripe.param.RefundCreateParams.builder()
                            .setPaymentIntent(paymentIntentId)
                            .setAmount(amount.multiply(BigDecimal.valueOf(100)).longValue())
                            .build()
            );
            log.info("Stripe退款成功，PaymentIntent ID: {}, 金额: {}", paymentIntentId, amount);
            return true;
        } catch (StripeException e) {
            log.error("Stripe退款失败: {}", e.getMessage(), e);
            return false;
        }
    }

    /**
     * 生成会员支付唯一的外部订单号
     */
    private String generateVipOutTradeNo() {
        return "VIP" + System.currentTimeMillis() + (int)(Math.random() * 1000);
    }

    /**
     * 获取会员客户邮箱
     */
    private String getVipCustomerEmail(Integer userId) {
        // 这里应该根据用户ID查询用户邮箱
        // 简化实现，返回默认邮箱
        return "vip_user_" + userId + "@example.com";
    }

    private String getCustomerEmail(Integer orderId) {
        // 这里应该根据订单ID查询用户邮箱
        // 简化实现，返回默认邮箱
        return "customer@example.com";
    }
}