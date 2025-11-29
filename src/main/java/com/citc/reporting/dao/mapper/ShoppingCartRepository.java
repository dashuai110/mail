package com.citc.reporting.dao.mapper;

// ShoppingCartRepository.java

import com.citc.reporting.dao.entity.ShoppingCart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface ShoppingCartRepository extends JpaRepository<ShoppingCart, Integer> {

    // 根据用户ID查找购物车列表
    @Query("SELECT sc FROM ShoppingCart sc WHERE sc.userId = :userId ORDER BY sc.createdAt DESC")
    List<ShoppingCart> findByUserId(@Param("userId") Integer userId);

    // 检查购物车中是否已有该商品
    Optional<ShoppingCart> findByUserIdAndProductId(Integer userId, Integer productId);

    // 根据用户ID和产品ID删除购物车商品
    @Transactional
    @Modifying
    @Query("DELETE FROM ShoppingCart sc WHERE sc.userId = :userId AND sc.productId = :productId")
    void deleteByUserIdAndProductId(@Param("userId") Integer userId, @Param("productId") Integer productId);

    // 清空用户购物车
    @Transactional
    @Modifying
    @Query("DELETE FROM ShoppingCart sc WHERE sc.userId = :userId")
    void deleteByUserId(@Param("userId") Integer userId);

    // 统计用户购物车商品数量
    @Query("SELECT COUNT(sc) FROM ShoppingCart sc WHERE sc.userId = :userId")
    int countByUserId(@Param("userId") Integer userId);

    // 统计用户购物车总金额
    @Query("SELECT COALESCE(SUM(sc.totalPrice), 0) FROM ShoppingCart sc WHERE sc.userId = :userId")
    BigDecimal getTotalAmountByUserId(@Param("userId") Integer userId);
}