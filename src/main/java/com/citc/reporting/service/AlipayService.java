package com.citc.reporting.service;


import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.request.AlipayTradePagePayRequest;
import com.alipay.api.response.AlipayTradePagePayResponse;
import com.citc.reporting.dao.entity.Payment;
import com.citc.reporting.dao.entity.VipPayment;
import com.citc.reporting.service.inter.PaymentService;
import com.citc.reporting.util.BusinessException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service("alipayService")
public class AlipayService implements PaymentService {

    @Value("${alipay.appId:}")
    private String appId;

    @Value("${alipay.privateKey:}")
    private String privateKey;

    @Value("${alipay.publicKey:}")
    private String publicKey;

    @Value("${alipay.gateway:https://openapi.alipay.com/gateway.do}")
    private String gateway;

    @Value("${alipay.notifyUrl:}")
    private String notifyUrl;

    @Value("${alipay.returnUrl:}")
    private String returnUrl;

    @Override
    public Map<String, Object> createPayment(Payment payment, String clientIp) {
        try {
            AlipayClient alipayClient = new DefaultAlipayClient(gateway, appId, privateKey, "json", "UTF-8", publicKey, "RSA2");

            AlipayTradePagePayRequest request = new AlipayTradePagePayRequest();
            request.setReturnUrl(returnUrl);
            request.setNotifyUrl(notifyUrl);

            // 构建业务参数
            String bizContent = String.format(
                    "{" +
                            "\"out_trade_no\":\"%s\"," +
                            "\"total_amount\":%.2f," +
                            "\"subject\":\"订单支付\"," +
                            "\"body\":\"商品订单支付\"," +
                            "\"product_code\":\"FAST_INSTANT_TRADE_PAY\"" +
                            "}",
                    payment.getOutTradeNo(),
                    payment.getPaymentAmount().doubleValue()
            );

            request.setBizContent(bizContent);

            AlipayTradePagePayResponse response = alipayClient.pageExecute(request);

            if (response.isSuccess()) {
                Map<String, Object> result = new HashMap<>();
                result.put("qrCodeUrl", response.getBody());
                result.put("outTradeNo", payment.getOutTradeNo());
                return result;
            } else {
                throw new BusinessException("支付宝支付创建失败: " + response.getSubMsg());
            }

        } catch (AlipayApiException e) {
            log.error("支付宝支付创建异常", e);
            throw new BusinessException("支付宝支付创建异常: " + e.getMessage());
        }
    }

    @Override
    public boolean handlePaymentCallback(Map<String, String> params) {
        // 这里需要实现支付宝回调验证逻辑
        // 实际项目中需要验证签名和交易状态
        log.info("支付宝回调参数: {}", params);

        String tradeStatus = params.get("trade_status");
        String outTradeNo = params.get("out_trade_no");
        String transactionId = params.get("trade_no");

        if ("TRADE_SUCCESS".equals(tradeStatus)) {
            // 更新支付状态为成功
            // 这里调用OrderService更新状态
            return true;
        }

        return false;
    }

    @Override
    public Map<String, Object> queryPaymentStatus(String outTradeNo) {
        Map<String, Object> result = new HashMap<>();
        // 实现查询逻辑
        result.put("status", "UNKNOWN");
        return result;
    }

    @Override
    public boolean refundPayment(String paymentIntentId, String reason) {
        return false;
    }

    @Override
    public Map<String, Object> createVipPayment(VipPayment payment, String clientIp) {
        return Collections.emptyMap();
    }
}