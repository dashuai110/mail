package com.citc.reporting.controller;

import com.citc.reporting.Request.DownloadProductRequest;
import com.citc.reporting.Request.PurchaseVipRequest;
import com.citc.reporting.Response.DownloadProductResponse;
import com.citc.reporting.Response.VipConfigResponse;
import com.citc.reporting.Response.VipInfoResponse;
import com.citc.reporting.dao.entity.DownloadRecord;
import com.citc.reporting.dao.entity.VipPayment;
import com.citc.reporting.service.VipService;
import com.citc.reporting.util.JwtTokenUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/vip")
@RequiredArgsConstructor
@Api(tags = "会员管理", description = "会员购买和下载管理接口")
public class VipController {

    private final VipService vipService;
    private final JwtTokenUtil jwtTokenUtil;

    @GetMapping("/info")
    @ApiOperation(value = "获取用户会员信息", notes = "获取当前用户的会员等级、下载次数等信息")
    public VipInfoResponse getVipInfo(HttpServletRequest request) {
        Integer userId = getUserIdFromToken(request);
        return vipService.getUserVipInfo(userId);
    }

    @GetMapping("/configs")
    @ApiOperation(value = "获取会员配置列表", notes = "获取所有可购买的会员配置信息")
    public List<VipConfigResponse> getVipConfigs() {
        return vipService.getAllVipConfigs();
    }

    @PostMapping("/purchase")
    @ApiOperation(value = "购买会员", notes = "用户购买会员套餐")
    public ResponseEntity<Map<String, Object>> purchaseVip(@Valid @RequestBody PurchaseVipRequest purchaseRequest,
                                                           HttpServletRequest request) {
        Integer userId = getUserIdFromToken(request);
        String clientIp = getClientIpAddress(request);

        try {
            Map<String, Object> paymentResult = vipService.purchaseVip(userId, purchaseRequest, clientIp);
            return ResponseEntity.ok(paymentResult);
        } catch (Exception e) {
            Map<String, Object> errorResult = new HashMap<>();
            errorResult.put("success", false);
            errorResult.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(errorResult);
        }
    }

    @PostMapping("/download")
    @ApiOperation(value = "下载产品", notes = "用户下载产品，根据会员等级计算价格")
    public DownloadProductResponse downloadProduct(@Valid @RequestBody DownloadProductRequest downloadRequest,
                                                   HttpServletRequest request) {
        Integer userId = getUserIdFromToken(request);
        return vipService.downloadProduct(userId, downloadRequest, request);
    }

    @GetMapping("/download-records")
    @ApiOperation(value = "获取下载记录", notes = "获取用户的下载历史记录")
    public List<DownloadRecord> getDownloadRecords(HttpServletRequest request) {
        Integer userId = getUserIdFromToken(request);
        return vipService.getUserDownloadRecords(userId);
    }

    @GetMapping("/payment/status/{outTradeNo}")
    @ApiOperation(value = "查询支付状态", notes = "根据外部订单号查询支付状态")
    public ResponseEntity<Map<String, Object>> getPaymentStatus(@PathVariable String outTradeNo) {
        Map<String, Object> status = vipService.queryPaymentStatus(outTradeNo);
        return ResponseEntity.ok(status);
    }

    @GetMapping("/payment/records")
    @ApiOperation(value = "获取支付记录", notes = "获取当前用户的支付历史记录")
    public ResponseEntity<List<VipPayment>> getPaymentRecords(HttpServletRequest request) {
        Integer userId = getUserIdFromToken(request);
        List<VipPayment> records = vipService.getUserPaymentRecords(userId);
        return ResponseEntity.ok(records);
    }

    @PostMapping("/payment/cancel/{outTradeNo}")
    @ApiOperation(value = "取消待支付订单", notes = "取消未支付的会员订单")
    public ResponseEntity<Map<String, Object>> cancelPendingPayment(@PathVariable String outTradeNo,
                                                                    HttpServletRequest request) {
        Integer userId = getUserIdFromToken(request);

        try {
            boolean success = vipService.cancelPendingPayment(userId, outTradeNo);
            Map<String, Object> result = new HashMap<>();
            result.put("success", success);
            result.put("message", success ? "订单取消成功" : "订单取消失败");
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            Map<String, Object> result = new HashMap<>();
            result.put("success", false);
            result.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(result);
        }
    }

    /**
     * 获取客户端IP地址
     */
    private String getClientIpAddress(HttpServletRequest request) {
        // 1. 首先检查 X-Forwarded-For（代理服务器转发）
        String xForwardedFor = request.getHeader("X-Forwarded-For");
        if (xForwardedFor != null && !xForwardedFor.isEmpty() && !"unknown".equalsIgnoreCase(xForwardedFor)) {
            // X-Forwarded-For 可能包含多个IP，第一个是原始客户端IP
            return xForwardedFor.split(",")[0].trim();
        }

        // 2. 检查 X-Real-IP
        String xRealIp = request.getHeader("X-Real-IP");
        if (xRealIp != null && !xRealIp.isEmpty() && !"unknown".equalsIgnoreCase(xRealIp)) {
            return xRealIp;
        }

        // 3. 检查 Proxy-Client-IP
        String proxyClientIp = request.getHeader("Proxy-Client-IP");
        if (proxyClientIp != null && !proxyClientIp.isEmpty() && !"unknown".equalsIgnoreCase(proxyClientIp)) {
            return proxyClientIp;
        }

        // 4. 检查 WL-Proxy-Client-IP
        String wlProxyClientIp = request.getHeader("WL-Proxy-Client-IP");
        if (wlProxyClientIp != null && !wlProxyClientIp.isEmpty() && !"unknown".equalsIgnoreCase(wlProxyClientIp)) {
            return wlProxyClientIp;
        }

        // 5. 最后使用 RemoteAddr
        return request.getRemoteAddr();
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