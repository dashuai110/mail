package com.citc.reporting.service;

import com.citc.reporting.dao.entity.VipPayment;
import com.citc.reporting.service.inter.PaymentService;
import com.github.wxpay.sdk.WXPay;
import com.github.wxpay.sdk.WXPayConfig;
import com.github.wxpay.sdk.WXPayConstants;
import com.citc.reporting.dao.entity.Payment;
import com.citc.reporting.util.BusinessException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service("wechatPayService")
public class WechatPayService implements PaymentService {

    @Value("${wechat.appId:}")
    private String appId;

    @Value("${wechat.mchId:}")
    private String mchId;

    @Value("${wechat.apiKey:}")
    private String apiKey;

    @Value("${wechat.notifyUrl:}")
    private String notifyUrl;

    @Override
    public Map<String, Object> createPayment(Payment payment, String clientIp) {
        try {
            // 使用自定义配置
            MyWXPayConfig config = new MyWXPayConfig(appId, mchId, apiKey);
            WXPay wxpay = new WXPay(config); // 使用无参构造函数

            Map<String, String> data = new HashMap<>();
            data.put("body", "商品订单支付");
            data.put("out_trade_no", payment.getOutTradeNo());
            data.put("total_fee", payment.getPaymentAmount()
                    .multiply(BigDecimal.valueOf(100))
                    .intValue() + ""); // 转为分
            data.put("spbill_create_ip", clientIp);
            data.put("trade_type", "NATIVE");
            data.put("product_id", payment.getOrderId().toString());
            data.put("notify_url", notifyUrl); // 设置回调地址

            Map<String, String> resp = wxpay.unifiedOrder(data);

            if ("SUCCESS".equals(resp.get("return_code")) && "SUCCESS".equals(resp.get("result_code"))) {
                Map<String, Object> result = new HashMap<>();
                result.put("qrCodeUrl", resp.get("code_url"));
                result.put("outTradeNo", payment.getOutTradeNo());
                result.put("prepayId", resp.get("prepay_id"));
                return result;
            } else {
                String errorMsg = resp.get("return_msg") != null ? resp.get("return_msg") : resp.get("err_code_des");
                throw new BusinessException("微信支付创建失败: " + errorMsg);
            }

        } catch (Exception e) {
            log.error("微信支付创建异常", e);
            throw new BusinessException("微信支付创建异常: " + e.getMessage());
        }
    }

    @Override
    public boolean handlePaymentCallback(Map<String, String> params) {
        try {
            MyWXPayConfig config = new MyWXPayConfig(appId, mchId, apiKey);
            WXPay wxpay = new WXPay(config);

            // 验证签名
            if (wxpay.isPayResultNotifySignatureValid(params)) {
                String returnCode = params.get("return_code");
                String resultCode = params.get("result_code");

                if ("SUCCESS".equals(returnCode) && "SUCCESS".equals(resultCode)) {
                    // 支付成功
                    String outTradeNo = params.get("out_trade_no");
                    String transactionId = params.get("transaction_id");
                    log.info("微信支付成功，商户订单号: {}, 微信交易号: {}", outTradeNo, transactionId);
                    return true;
                }
            }

            return false;

        } catch (Exception e) {
            log.error("微信支付回调处理异常", e);
            return false;
        }
    }

    @Override
    public Map<String, Object> queryPaymentStatus(String outTradeNo) {
        Map<String, Object> result = new HashMap<>();
        try {
            MyWXPayConfig config = new MyWXPayConfig(appId, mchId, apiKey);
            WXPay wxpay = new WXPay(config);

            Map<String, String> data = new HashMap<>();
            data.put("out_trade_no", outTradeNo);

            Map<String, String> resp = wxpay.orderQuery(data);

            if ("SUCCESS".equals(resp.get("return_code")) && "SUCCESS".equals(resp.get("result_code"))) {
                String tradeState = resp.get("trade_state");
                result.put("status", tradeState);
                result.put("transactionId", resp.get("transaction_id"));
                result.put("totalFee", resp.get("total_fee"));
                result.put("timeEnd", resp.get("time_end"));
            } else {
                result.put("status", "UNKNOWN");
                result.put("errorMsg", resp.get("return_msg"));
            }

        } catch (Exception e) {
            log.error("查询微信支付状态异常", e);
            result.put("status", "ERROR");
            result.put("errorMsg", e.getMessage());
        }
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

    /**
     * 微信支付配置类
     */
    public static class MyWXPayConfig implements WXPayConfig {
        private final String appId;
        private final String mchId;
        private final String key;

        public MyWXPayConfig(String appId, String mchId, String key) {
            this.appId = appId;
            this.mchId = mchId;
            this.key = key;
        }

        @Override
        public String getAppID() {
            return appId;
        }

        @Override
        public String getMchID() {
            return mchId;
        }

        @Override
        public String getKey() {
            return key;
        }

        @Override
        public InputStream getCertStream() {
            // 如果需要使用退款等功能，需要配置证书
            // 这里返回一个空的 InputStream
            return new ByteArrayInputStream("".getBytes());
        }

        @Override
        public int getHttpConnectTimeoutMs() {
            return 8000;
        }

        @Override
        public int getHttpReadTimeoutMs() {
            return 10000;
        }


    }
}