package com.citc.reporting.dao.mapper;

import com.citc.reporting.dao.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Integer> {

    /**
     * 根据订单ID查询支付记录
     */
    Optional<Payment> findByOrderId(Integer orderId);

    /**
     * 根据商户订单号查询支付记录
     */
    Optional<Payment> findByOutTradeNo(String outTradeNo);

    /**
     * 更新支付状态
     */
    @Modifying
    @Transactional
    @Query("UPDATE Payment p SET p.paymentStatus = :paymentStatus, p.transactionId = :transactionId, p.paidAt = CURRENT_TIMESTAMP WHERE p.outTradeNo = :outTradeNo")
    int updatePaymentStatus(@Param("outTradeNo") String outTradeNo,
                            @Param("paymentStatus") String paymentStatus,
                            @Param("transactionId") String transactionId);
}