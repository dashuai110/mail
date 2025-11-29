package com.citc.reporting.controller;

import com.citc.reporting.service.OrderService;
import com.citc.reporting.service.StripePaymentService;
import com.citc.reporting.util.BusinessException;
import com.stripe.model.Event;
import com.stripe.model.PaymentIntent;
import com.stripe.model.checkout.Session;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/atp-reporting/api/payment/stripe")
@Api(tags = "Stripe支付接口", description = "Stripe支付接口")
public class StripePaymentController {

    @Autowired
    private StripePaymentService stripePaymentService;

    @Autowired
    private OrderService orderService;

    /**
     * Stripe支付成功回调（前端重定向）
     */
    @ApiOperation(value = "Stripe支付成功回调（前端重定向）", notes = "Stripe支付成功回调")
    @GetMapping("/success")
    public ResponseEntity<?> paymentSuccess(@RequestParam String session_id) {
        try {
            log.info("Stripe支付成功回调，session_id: {}", session_id);

            // 获取会话详情
            Session session = Session.retrieve(session_id);
            String paymentIntentId = session.getPaymentIntent();

            // 处理支付成功
            boolean success = stripePaymentService.handlePaymentSuccess(paymentIntentId);

            Map<String, Object> result = new HashMap<>();
            result.put("success", success);
            result.put("message", success ? "支付成功" : "支付处理失败");
            result.put("sessionId", session_id);
            result.put("paymentIntentId", paymentIntentId);

            return ResponseEntity.ok(result);

        } catch (Exception e) {
            log.error("Stripe支付成功回调处理失败: {}", e.getMessage(), e);
            throw new BusinessException("支付回调处理失败");
        }
    }

    /**
     * Stripe支付取消回调
     */
    @ApiOperation(value = "Stripe支付取消回调", notes = "Stripe支付取消回调")
    @GetMapping("/cancel")
    public ResponseEntity<?> paymentCancel() {
        Map<String, Object> result = new HashMap<>();
        result.put("success", false);
        result.put("message", "支付已取消");
        return ResponseEntity.ok(result);
    }

    /**
     * Stripe Webhook处理（支付结果异步通知）
     * 注意：根据您的截图，您需要将Stripe的Webhook URL改为这个端点
     * 应该是：http://172.245.148.125:8080/atp-reporting/api/payment/stripe/webhook
     */
    @ApiOperation(value = "Stripe Webhook处理", notes = "Stripe支付结果异步通知")
    @PostMapping("/webhook")
    public String handleWebhook(@RequestBody String payload,
                                @RequestHeader("Stripe-Signature") String sigHeader) {
        try {
            log.info("收到Stripe Webhook请求");

            // 验证Webhook签名
            if (!stripePaymentService.verifyWebhookSignature(payload, sigHeader)) {
                log.error("Webhook签名验证失败");
                return "Error";
            }

            // 解析事件
            Event event = Event.GSON.fromJson(payload, Event.class);
            log.info("处理Stripe事件类型: {}", event.getType());

            // 处理事件
            boolean success = stripePaymentService.handleWebhookEvent(event);

            return success ? "Success" : "Error";

        } catch (Exception e) {
            log.error("处理Stripe Webhook时发生错误: {}", e.getMessage(), e);
            return "Error";
        }
    }

    /**
     * 查询支付状态
     */
    @ApiOperation(value = "查询支付状态", notes = "查询支付状态")
    @GetMapping("/status/{paymentIntentId}")
    public ResponseEntity<?> getPaymentStatus(@PathVariable String paymentIntentId) {
        try {
            String status = stripePaymentService.getPaymentStatus(paymentIntentId);

            Map<String, Object> result = new HashMap<>();
            result.put("paymentIntentId", paymentIntentId);
            result.put("status", status);

            return ResponseEntity.ok(result);

        } catch (Exception e) {
            log.error("查询Stripe支付状态失败: {}", e.getMessage(), e);
            throw new BusinessException("查询支付状态失败");
        }
    }

    /**
     * 退款接口
     */
    @ApiOperation(value = "Stripe退款", notes = "Stripe退款处理")
    @PostMapping("/refund")
    public ResponseEntity<?> refundPayment(@RequestParam String paymentIntentId,
                                           @RequestParam BigDecimal amount) {
        try {
            boolean success = stripePaymentService.refundPayment(paymentIntentId, amount);

            Map<String, Object> result = new HashMap<>();
            result.put("success", success);
            result.put("message", success ? "退款成功" : "退款失败");
            result.put("paymentIntentId", paymentIntentId);
            result.put("amount", amount);

            return ResponseEntity.ok(result);

        } catch (Exception e) {
            log.error("Stripe退款失败: {}", e.getMessage(), e);
            throw new BusinessException("退款处理失败");
        }
    }
}