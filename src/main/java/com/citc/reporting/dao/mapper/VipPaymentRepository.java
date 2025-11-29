package com.citc.reporting.dao.mapper;


import com.citc.reporting.dao.entity.VipPayment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VipPaymentRepository extends JpaRepository<VipPayment, Integer> {

    Optional<VipPayment> findByOutTradeNo(String outTradeNo);

    Optional<VipPayment> findByStripePaymentIntentId(String stripePaymentIntentId);

    Optional<VipPayment> findByStripeSessionId(String stripeSessionId);

    List<VipPayment> findByUserIdOrderByCreatedAtDesc(Integer userId);

    @Query("SELECT vp FROM VipPayment vp WHERE vp.userId = :userId AND vp.paymentStatus = 'SUCCESS' ORDER BY vp.paidAt DESC")
    List<VipPayment> findSuccessfulPaymentsByUserId(@Param("userId") Integer userId);

    @Query("SELECT COUNT(vp) FROM VipPayment vp WHERE vp.userId = :userId AND vp.paymentStatus = 'PENDING' AND vp.expiresAt > CURRENT_TIMESTAMP")
    Integer countPendingPaymentsByUserId(@Param("userId") Integer userId);
}