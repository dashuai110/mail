package com.citc.reporting.controller;


import com.citc.reporting.Request.OrderRequest;
import com.citc.reporting.Request.PaymentRequest;
import com.citc.reporting.Response.OrderResponse;
import com.citc.reporting.service.OrderService;
import com.citc.reporting.util.BusinessException;
import com.citc.reporting.util.JwtTokenUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/orders")
@Api(tags = "订单管理", description = "订单创建、支付相关接口")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @PostMapping("/create")
    @ApiOperation(value = "创建订单", notes = "用户创建新订单")
    public ResponseEntity<OrderResponse> createOrder(
            @Valid @RequestBody OrderRequest request,
            @RequestHeader("Authorization") String authHeader,
            HttpServletRequest httpRequest) {

        Integer userId = getUserIdFromToken(authHeader);
        String clientIp = getClientIp(httpRequest);

        log.info("用户创建订单，用户ID: {}, 支付方式: {}", userId, request.getPaymentMethod());

        OrderResponse response = orderService.createOrder(request, userId, clientIp);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/payment")
    @ApiOperation(value = "订单支付", notes = "对已创建订单进行支付")
    public ResponseEntity<OrderResponse> processPayment(
            @Valid @RequestBody PaymentRequest request,
            @RequestHeader("Authorization") String authHeader,
            HttpServletRequest httpRequest) {

        Integer userId = getUserIdFromToken(authHeader);
        String clientIp = getClientIp(httpRequest);

        log.info("用户发起支付，用户ID: {}, 订单ID: {}, 支付方式: {}",
                userId, request.getOrderId(), request.getPaymentMethod());

        OrderResponse response = orderService.processPayment(request, clientIp);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{orderId}")
    @ApiOperation(value = "查询订单详情", notes = "根据订单ID查询订单详情")
    public ResponseEntity<OrderResponse> getOrderDetail(
            @PathVariable Integer orderId,
            @RequestHeader("Authorization") String authHeader) {

        Integer userId = getUserIdFromToken(authHeader);

        OrderResponse response = orderService.getOrderDetail(orderId, userId);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/alipay/callback")
    @ApiOperation(value = "支付宝支付回调", notes = "支付宝支付结果异步通知")
    public String alipayCallback(@RequestParam Map<String, String> params) {
        log.info("收到支付宝支付回调: {}", params);

        try {
            boolean success = orderService.handlePaymentCallback(
                    params.get("out_trade_no"),
                    "ALIPAY",
                    params.get("trade_no"),
                    "TRADE_SUCCESS".equals(params.get("trade_status"))
            );

            return success ? "success" : "failure";

        } catch (Exception e) {
            log.error("支付宝回调处理异常", e);
            return "failure";
        }
    }

    @PostMapping("/wechat/callback")
    @ApiOperation(value = "微信支付回调", notes = "微信支付结果异步通知")
    public String wechatCallback(@RequestBody String xmlData) {
        log.info("收到微信支付回调: {}", xmlData);

        try {
            // 解析XML数据
            // 这里需要实现XML解析逻辑，获取out_trade_no, transaction_id等信息
            // 简化处理，实际项目中需要使用XML解析库

            Map<String, String> params = parseWechatXml(xmlData);
            boolean success = orderService.handlePaymentCallback(
                    params.get("out_trade_no"),
                    "WECHAT",
                    params.get("transaction_id"),
                    "SUCCESS".equals(params.get("return_code")) && "SUCCESS".equals(params.get("result_code"))
            );

            return success ? "<xml><return_code><![CDATA[SUCCESS]]></return_code><return_msg><![CDATA[OK]]></return_msg></xml>"
                    : "<xml><return_code><![CDATA[FAIL]]></return_code><return_msg><![CDATA[处理失败]]></return_msg></xml>";

        } catch (Exception e) {
            log.error("微信支付回调处理异常", e);
            return "<xml><return_code><![CDATA[FAIL]]></return_code><return_msg><![CDATA[处理异常]]></return_msg></xml>";
        }
    }

    private Integer getUserIdFromToken(String token) {
        if (token != null && token.startsWith("Bearer ")) {
            try {
                String authToken = token.substring(7);
                return jwtTokenUtil.getUserIdFromToken(authToken);
            } catch (Exception e) {
                log.warn("Token解析失败: {}", e.getMessage());
                throw new BusinessException("Token无效");
            }
        }
        throw new BusinessException("未提供有效的Token");
    }

    private String getClientIp(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        return ip;
    }

    private Map<String, String> parseWechatXml(String xmlData) {
        // 实现XML解析逻辑
        // 这里可以使用DOM4J、JDOM等XML解析库
        // 返回包含out_trade_no, transaction_id等参数的Map
        return null; // 简化返回
    }
}