package com.citc.reporting.dao.mapper;


import com.citc.reporting.dao.entity.Order;
import com.citc.reporting.dao.entity.OrderItem;
import com.citc.reporting.dao.entity.Payment;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface OrderMapper {

    // 插入订单
    @Insert("INSERT INTO orders (user_id, order_status, total_amount, shipping_address) " +
            "VALUES (#{userId}, #{orderStatus}, #{totalAmount}, #{shippingAddress})")
    @Options(useGeneratedKeys = true, keyProperty = "orderId")
    int insertOrder(Order order);

    // 插入订单项
    @Insert("INSERT INTO order_items (order_id, product_id, quantity, unit_price, subtotal) " +
            "VALUES (#{orderId}, #{productId}, #{quantity}, #{unitPrice}, #{subtotal})")
    int insertOrderItem(OrderItem orderItem);

    // 插入支付记录
    @Insert("INSERT INTO payments (order_id, payment_method, payment_amount, payment_status, out_trade_no) " +
            "VALUES (#{orderId}, #{paymentMethod}, #{paymentAmount}, #{paymentStatus}, #{outTradeNo})")
    @Options(useGeneratedKeys = true, keyProperty = "paymentId")
    int insertPayment(Payment payment);

    // 根据ID查询订单
    @Select("SELECT * FROM orders WHERE order_id = #{orderId}")
    Order selectOrderById(Integer orderId);

    // 查询订单项
    @Select("SELECT oi.*, p.product_name FROM order_items oi " +
            "LEFT JOIN products p ON oi.product_id = p.product_id " +
            "WHERE oi.order_id = #{orderId}")
    List<OrderItem> selectOrderItemsByOrderId(Integer orderId);

    // 查询支付记录
    @Select("SELECT * FROM payments WHERE order_id = #{orderId}")
    Payment selectPaymentByOrderId(Integer orderId);

    // 更新订单状态
    @Update("UPDATE orders SET order_status = #{orderStatus} WHERE order_id = #{orderId}")
    int updateOrderStatus(@Param("orderId") Integer orderId, @Param("orderStatus") String orderStatus);

    // 更新支付状态
    @Update("UPDATE payments SET payment_status = #{paymentStatus}, transaction_id = #{transactionId}, paid_at = NOW() " +
            "WHERE out_trade_no = #{outTradeNo}")
    int updatePaymentStatus(@Param("outTradeNo") String outTradeNo,
                            @Param("paymentStatus") String paymentStatus,
                            @Param("transactionId") String transactionId);

    // 根据商户订单号查询支付记录
    @Select("SELECT * FROM payments WHERE out_trade_no = #{outTradeNo}")
    Payment selectPaymentByOutTradeNo(String outTradeNo);
}