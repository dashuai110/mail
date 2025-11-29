package com.citc.reporting.dao.mapper;

import com.citc.reporting.dao.entity.OrderItem;
import com.citc.reporting.dao.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Integer> {

    /**
     * 根据用户ID查找购买过的商品，通过OrderItem关联到Order，再关联到User
     */
    @Query("SELECT DISTINCT oi.product FROM OrderItem oi WHERE oi.order.user.userId = :userId AND oi.product.isActive = true")
    Page<Product> findPurchasedProductsByUserId(@Param("userId") Integer userId, Pageable pageable);


//    /**
//     * 根据订单ID查询订单项
//     */
//    List<OrderItem> findByOrderId(Integer orderId);


    /**
     * 根据多个订单ID查询订单项
     */
    List<OrderItem> findByOrderOrderIdIn(List<Integer> orderIds);


    /**
     * 根据订单ID查询订单项 - 通过关联的order对象的orderId查询
     */
    List<OrderItem> findByOrderOrderId(Integer orderId);


}

