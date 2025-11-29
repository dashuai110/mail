package com.citc.reporting.service.inter;

import com.citc.reporting.dao.entity.Payment;
import com.citc.reporting.dao.entity.VipPayment;

import java.util.Map;

public interface PaymentService {

    /**
     * 创建支付订单
     */
    Map<String, Object> createPayment(Payment payment, String clientIp);

    /**
     * 处理支付回调
     */
    boolean handlePaymentCallback(Map<String, String> params);

    /**
     * 查询支付状态
     */
    Map<String, Object> queryPaymentStatus(String outTradeNo);

    /**
     * 处理退款
     */
    boolean refundPayment(String paymentIntentId, String reason);


    /**
     * 创建支付
     */
    Map<String, Object> createVipPayment(VipPayment payment, String clientIp);
}
