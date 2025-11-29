package com.citc.reporting.dao.mapper;
// FavoriteRepository.java

import com.citc.reporting.dao.entity.Favorite;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FavoriteRepository extends JpaRepository<Favorite, Integer> {

    // 根据用户ID查找收藏列表
    @Query("SELECT f FROM Favorite f WHERE f.userId = :userId ORDER BY f.createdAt DESC")
    List<Favorite> findByUserId(@Param("userId") Integer userId);

    /**
     * 根据用户ID查找收藏列表（分页）
     * @param userId 用户ID
     * @param pageable 分页参数
     * @return 分页的收藏列表
     */
    @Query("SELECT f FROM Favorite f WHERE f.userId = :userId")
    Page<Favorite> findByUserId(@Param("userId") Integer userId, Pageable pageable);

    // 检查用户是否已收藏某个产品
    Optional<Favorite> findByUserIdAndProductId(Integer userId, Integer productId);

    // 根据用户ID和产品ID删除收藏
    void deleteByUserIdAndProductId(Integer userId, Integer productId);

    // 统计用户收藏数量
    int countByUserId(Integer userId);
}
