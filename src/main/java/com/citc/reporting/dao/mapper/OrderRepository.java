package com.citc.reporting.dao.mapper;


import com.citc.reporting.dao.entity.Order;
import com.github.pagehelper.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {

    /**
     * 根据用户ID查询订单 - 通过关联的user对象的userId查询
     */
    List<Order> findByUserUserId(Integer userId);


    /**
     * 根据用户ID和订单ID查询订单 - 通过关联的user对象的userId查询
     */
    Optional<Order> findByOrderIdAndUserUserId(Integer orderId, Integer userId);



    /**
     * 更新订单状态
     */
    @Modifying
    @Transactional
    @Query("UPDATE Order o SET o.orderStatus = :orderStatus WHERE o.orderId = :orderId")
    int updateOrderStatus(@Param("orderId") Integer orderId, @Param("orderStatus") String orderStatus);

    Page<Order> findByUserUserId(Integer userId, Pageable pageable);
}
