package com.citc.reporting.service;

import com.citc.reporting.Request.DownloadProductRequest;
import com.citc.reporting.Request.PurchaseVipRequest;
import com.citc.reporting.Response.DownloadProductResponse;
import com.citc.reporting.Response.VipConfigResponse;
import com.citc.reporting.Response.VipInfoResponse;
import com.citc.reporting.dao.entity.*;
import com.citc.reporting.dao.mapper.*;
import com.citc.reporting.util.BusinessException;
import com.citc.reporting.util.JwtTokenUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
@Transactional(rollbackFor = Exception.class)
public class VipService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private VipConfigRepository vipConfigRepository;

    @Autowired
    private DownloadRecordRepository downloadRecordRepository;

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @Autowired
    private VipPaymentRepository vipPaymentRepository;

    @Autowired
    private StripePaymentService stripePaymentService;

    /**
     * 获取用户会员信息
     */
    public VipInfoResponse getUserVipInfo(Integer userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException("用户不存在"));

        // 检查会员是否过期（年度会员）
        checkAndUpdateVipStatus(user);

        VipConfig vipConfig = vipConfigRepository.findByVipLevel(user.getVipLevel())
                .orElseThrow(() -> new BusinessException("会员配置不存在"));

        VipInfoResponse response = new VipInfoResponse();
        response.setUserId(user.getUserId());
        response.setUsername(user.getUsername());
        response.setVipLevel(user.getVipLevel());
        response.setVipLevelName(vipConfig.getVipName());
        response.setDailyDownloadCount(user.getDailyDownloadCount());
        response.setDailyDownloadLimit(vipConfig.getDailyDownloadLimit());
        response.setTotalDownloadCount(user.getTotalDownloadCount());
        response.setVipExpireTime(user.getVipExpireTime());
        response.setExpired(isVipExpired(user));
        response.setRemainingDownloads(calculateRemainingDownloads(user, vipConfig));

        return response;
    }

    /**
     * 获取所有会员配置
     */
    public List<VipConfigResponse> getAllVipConfigs() {
        List<VipConfig> configs = vipConfigRepository.findActiveVipConfigs();
        return configs.stream()
                .map(this::convertToVipConfigResponse)
                .collect(Collectors.toList());
    }

    /**
     * 购买会员（使用真实支付）
     */
    @Transactional
    public Map<String, Object> purchaseVip(Integer userId, PurchaseVipRequest request, String clientIp) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException("用户不存在"));

        VipConfig vipConfig = vipConfigRepository.findByVipLevel(request.getVipLevel())
                .orElseThrow(() -> new BusinessException("无效的会员等级"));

        if (vipConfig.getVipLevel() == 0) {
            throw new BusinessException("不能购买普通用户等级");
        }

        // 检查是否有未完成的支付
        Integer pendingPayments = vipPaymentRepository.countPendingPaymentsByUserId(userId);
        if (pendingPayments > 0) {
            throw new BusinessException("您有未完成的支付订单，请先完成或取消之前的支付");
        }

        // 创建支付记录
        VipPayment payment = new VipPayment();
        payment.setUserId(userId);
        payment.setVipLevel(vipConfig.getVipLevel());
        payment.setVipName(vipConfig.getVipName());
        payment.setAmount(vipConfig.getPrice());
        payment.setCurrency("USD");
        payment.setPaymentMethod(request.getPaymentMethod());
        payment.setPaymentStatus("PENDING");

        VipPayment savedPayment = vipPaymentRepository.save(payment);

        try {
            // 调用新的会员支付方法
            Map<String, Object> paymentResult = stripePaymentService.createVipPayment(savedPayment, clientIp);

            log.info("用户 {} 创建会员支付成功，支付ID: {}, VIP等级: {}",
                    user.getUsername(), savedPayment.getId(), vipConfig.getVipLevel());

            return paymentResult;

        } catch (Exception e) {
            // 支付创建失败，更新支付记录状态
            savedPayment.setPaymentStatus("FAILED");
            vipPaymentRepository.save(savedPayment);

            log.error("用户 {} 创建会员支付失败: {}", user.getUsername(), e.getMessage(), e);
            throw new BusinessException("支付创建失败: " + e.getMessage());
        }
    }

    /**
     * 激活用户会员（支付成功后调用）
     */
    @Transactional
    public void activateUserVip(Integer userId, Integer vipLevel) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException("用户不存在"));

        VipConfig vipConfig = vipConfigRepository.findByVipLevel(vipLevel)
                .orElseThrow(() -> new BusinessException("无效的会员等级"));

        // 更新用户会员信息
        user.setVipLevel(vipConfig.getVipLevel());

        if (vipConfig.getVipLevel() == 1) {
            // 年度会员设置到期时间
            Calendar calendar = Calendar.getInstance();
            calendar.add(Calendar.YEAR, 1);
            user.setVipExpireTime(calendar.getTime());
        } else if (vipConfig.getVipLevel() == 2) {
            // 永久会员不需要到期时间
            user.setVipExpireTime(null);
        }

        // 重置每日下载次数
        user.setDailyDownloadCount(0);
        user.setLastDownloadDate(new Date());
        user.setUpdatedAt(new Date());

        userRepository.save(user);

        log.info("用户 {} 会员激活成功，VIP等级: {}", user.getUsername(), vipConfig.getVipName());
    }

    /**
     * 查询支付状态
     */
    public Map<String, Object> queryPaymentStatus(String outTradeNo) {
        return stripePaymentService.queryPaymentStatus(outTradeNo);
    }

    /**
     * 获取用户支付记录
     */
    public List<VipPayment> getUserPaymentRecords(Integer userId) {
        return vipPaymentRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    /**
     * 处理支付回调
     */
    public boolean handlePaymentCallback(Map<String, String> params) {
        return stripePaymentService.handlePaymentCallback(params);
    }

    /**
     * 取消未支付的订单
     */
    @Transactional
    public boolean cancelPendingPayment(Integer userId, String outTradeNo) {
        Optional<VipPayment> paymentOpt = vipPaymentRepository.findByOutTradeNo(outTradeNo);
        if (paymentOpt.isPresent()) {
            VipPayment payment = paymentOpt.get();

            // 检查权限
            if (!payment.getUserId().equals(userId)) {
                throw new BusinessException("无权操作此支付订单");
            }

            // 只能取消待支付的订单
            if ("PENDING".equals(payment.getPaymentStatus())) {
                payment.setPaymentStatus("CANCELLED");
                payment.setUpdatedAt(new Date());
                vipPaymentRepository.save(payment);

                log.info("用户 {} 取消待支付订单，外部订单号: {}", userId, outTradeNo);
                return true;
            } else {
                throw new BusinessException("只能取消待支付的订单");
            }
        }
        throw new BusinessException("支付订单不存在");
    }

    /**
     * 下载产品
     */
    @Transactional
    public DownloadProductResponse downloadProduct(Integer userId, DownloadProductRequest request, HttpServletRequest httpRequest) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException("用户不存在"));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new BusinessException("产品不存在"));

        // 检查会员状态
        checkAndUpdateVipStatus(user);

        // 检查下载限制
        checkDownloadLimit(user);

        // 计算价格
        BigDecimal originalPrice = product.getCurrentPrice() != null ? product.getCurrentPrice() : BigDecimal.ZERO;
        BigDecimal paidPrice = calculatePrice(user, product);
        Integer downloadType = paidPrice.compareTo(BigDecimal.ZERO) == 0 ? 1 : 2; // 1-免费，2-付费

        // 创建下载记录
        DownloadRecord record = new DownloadRecord();
        record.setUserId(userId);
        record.setProductId(request.getProductId());
        record.setVipLevel(user.getVipLevel());
        record.setDownloadType(downloadType);
        record.setPrice(paidPrice);
        record.setOriginalPrice(originalPrice);
        record.setIpAddress(getClientIpAddress(httpRequest));
        record.setUserAgent(request.getUserAgent());
        downloadRecordRepository.save(record);

        // 更新用户下载统计
        updateUserDownloadStats(user);

        // 获取下载URL（这里需要根据实际业务逻辑生成）
        String downloadUrl = generateDownloadUrl(product);

        VipConfig vipConfig = vipConfigRepository.findByVipLevel(user.getVipLevel())
                .orElseThrow(() -> new BusinessException("会员配置不存在"));

        DownloadProductResponse response = new DownloadProductResponse();
        response.setSuccess(true);
        response.setMessage("下载成功");
        response.setDownloadType(downloadType);
        response.setPaidPrice(paidPrice);
        response.setOriginalPrice(originalPrice);
        response.setRemainingDownloads(calculateRemainingDownloads(user, vipConfig));
        response.setDownloadUrl(downloadUrl);

        log.info("用户 {} 下载产品 {}，支付价格: {}，下载类型: {}",
                user.getUsername(), product.getProductName(), paidPrice,
                downloadType == 1 ? "免费" : "付费");

        return response;
    }

    /**
     * 获取用户下载记录
     */
    public List<DownloadRecord> getUserDownloadRecords(Integer userId) {
        return downloadRecordRepository.findByUserIdOrderByDownloadTimeDesc(userId);
    }

    /**
     * 检查并更新会员状态
     */
    public void checkAndUpdateVipStatus(User user) {
        if (user.getVipLevel() == 1 && isVipExpired(user)) {
            // 年度会员已过期，降级为普通用户
            user.setVipLevel(0);
            user.setVipExpireTime(null);
            user.setDailyDownloadCount(0);
            userRepository.save(user);
            log.info("用户 {} 的年度会员已过期，已降级为普通用户", user.getUsername());
        }
    }

    /**
     * 检查会员是否过期
     */
    private boolean isVipExpired(User user) {
        if (user.getVipLevel() != 1 || user.getVipExpireTime() == null) {
            return false;
        }
        return user.getVipExpireTime().before(new Date());
    }

    /**
     * 检查下载限制
     */
    private void checkDownloadLimit(User user) {
        VipConfig vipConfig = vipConfigRepository.findByVipLevel(user.getVipLevel())
                .orElseThrow(() -> new BusinessException("会员配置不存在"));

        // 重置每日下载次数（如果最后下载日期不是今天）
        if (user.getLastDownloadDate() != null) {
            Calendar lastDownload = Calendar.getInstance();
            lastDownload.setTime(user.getLastDownloadDate());
            Calendar today = Calendar.getInstance();
            if (lastDownload.get(Calendar.YEAR) != today.get(Calendar.YEAR) ||
                    lastDownload.get(Calendar.MONTH) != today.get(Calendar.MONTH) ||
                    lastDownload.get(Calendar.DAY_OF_MONTH) != today.get(Calendar.DAY_OF_MONTH)) {
                user.setDailyDownloadCount(0);
            }
        }

        if (user.getDailyDownloadCount() >= vipConfig.getDailyDownloadLimit()) {
            throw new BusinessException("今日下载次数已用完，请升级会员或明天再试");
        }
    }

    /**
     * 计算价格
     */
    private BigDecimal calculatePrice(User user, Product product) {
        BigDecimal originalPrice = product.getCurrentPrice() != null ? product.getCurrentPrice() : BigDecimal.ZERO;

        // 普通用户：全价购买
        if (user.getVipLevel() == 0) {
            return originalPrice;
        }

        // 年度会员和永久会员：大部分免费，小部分折扣
        // 这里可以根据产品类别、价格等条件判断是否免费
        boolean isFree = shouldBeFreeForVip(user, product);

        if (isFree) {
            return BigDecimal.ZERO;
        } else {
            // 年度会员享受折扣，永久会员全免费（理论上不会走到这里）
            if (user.getVipLevel() == 1) {
                // 年度会员折扣，比如8折
                return originalPrice.multiply(new BigDecimal("0.8"));
            } else {
                return BigDecimal.ZERO;
            }
        }
    }

    /**
     * 判断VIP用户是否应该免费下载
     */
    private boolean shouldBeFreeForVip(User user, Product product) {
        // 这里可以根据业务逻辑判断，比如：
        // 1. 产品价格低于某个阈值免费
        // 2. 特定类别的产品免费
        // 3. 根据产品标签判断

        if (user.getVipLevel() == 2) {
            // 永久会员所有文档免费
            return true;
        }

        if (user.getVipLevel() == 1) {
            // 年度会员：价格低于50元的免费，高于50元的收费
            BigDecimal price = product.getCurrentPrice() != null ? product.getCurrentPrice() : BigDecimal.ZERO;
            return price.compareTo(new BigDecimal("50")) <= 0;
        }

        return false;
    }

    /**
     * 更新用户下载统计
     */
    private void updateUserDownloadStats(User user) {
        user.setDailyDownloadCount(user.getDailyDownloadCount() + 1);
        user.setTotalDownloadCount(user.getTotalDownloadCount() + 1);
        user.setLastDownloadDate(new Date());
        userRepository.save(user);
    }

    /**
     * 计算剩余下载次数
     */
    private Integer calculateRemainingDownloads(User user, VipConfig vipConfig) {
        return Math.max(0, vipConfig.getDailyDownloadLimit() - user.getDailyDownloadCount());
    }

    /**
     * 生成下载URL
     */
    private String generateDownloadUrl(Product product) {
        // 这里应该根据实际业务逻辑生成下载链接
        // 比如调用文件服务获取临时下载链接
        return product.getPdfTemplateUrl(); // 暂时返回原始URL
    }

    /**
     * 获取客户端IP地址
     */
    private String getClientIpAddress(HttpServletRequest request) {
        String xForwardedFor = request.getHeader("X-Forwarded-For");
        if (xForwardedFor != null && !xForwardedFor.isEmpty() && !"unknown".equalsIgnoreCase(xForwardedFor)) {
            return xForwardedFor.split(",")[0].trim();
        }
        return request.getRemoteAddr();
    }

    /**
     * 转换VIP配置为响应对象
     */
    private VipConfigResponse convertToVipConfigResponse(VipConfig config) {
        VipConfigResponse response = new VipConfigResponse();
        response.setVipLevel(config.getVipLevel());
        response.setVipName(config.getVipName());
        response.setPrice(config.getPrice());
        response.setDailyDownloadLimit(config.getDailyDownloadLimit());
        response.setDescription(config.getDescription());
        return response;
    }
}