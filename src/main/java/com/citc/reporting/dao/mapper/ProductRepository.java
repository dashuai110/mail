package com.citc.reporting.dao.mapper;

import com.citc.reporting.dao.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

    /**
     * 查找所有激活的商品并按创建时间降序排列
     */
    Page<Product> findByIsActiveTrueOrderByCreatedAtDesc(Pageable pageable);


    /**
     * 根据商品编码查找商品
     */
    Optional<Product> findByProductCode(String productCode);

    /**
     * 检查商品编码是否存在
     */
    boolean existsByProductCode(String productCode);




    /**
     * 根据商品类型和国家代码查询商品
     */
    Page<Product> findByCategoryAndCountryCodeAndIsActiveTrueOrderByCreatedAtDesc(
            String category, String countryCode, Pageable pageable);

    /**
     * 根据商品类型查询商品（用于ESM接码号，不需要国家代码）
     */
    Page<Product> findByCategoryAndIsActiveTrueOrderByCreatedAtDesc(
            String category, Pageable pageable);

    /**
     * 根据商品类型和国家代码查询商品（包含品牌和推荐条件）
     */
    Page<Product> findByCategoryAndCountryCodeAndBrandAndIsFeaturedAndIsActiveTrueOrderByCreatedAtDesc(
            String category, String countryCode, String brand, Boolean isFeatured, Pageable pageable);

    /**
     * 根据商品类型查询商品（包含品牌和推荐条件，用于ESM接码号）
     */
    Page<Product> findByCategoryAndBrandAndIsFeaturedAndIsActiveTrueOrderByCreatedAtDesc(
            String category, String brand, Boolean isFeatured, Pageable pageable);

    /**
     * 获取指定商品类型下的可用国家代码列表
     */
    @Query("SELECT DISTINCT p.countryCode FROM Product p WHERE p.category = :category AND p.isActive = true AND p.countryCode IS NOT NULL ORDER BY p.countryCode")
    List<String> findDistinctCountryCodesByCategory(@Param("category") String category);

    /**
     * 根据商品类型查询所有激活的商品
     */
    List<Product> findByCategoryAndIsActiveTrueOrderByCreatedAtDesc(String category);


//    /**
//     * 根据产品ID列表批量查询产品
//     * @param productIds 产品ID列表
//     * @return 产品列表
//     */
//    List<Product> findByProductIdIn(List<Integer> productIds);
//
//    /**
//     * 根据产品ID列表批量查询激活的产品
//     * @param productIds 产品ID列表
//     * @return 激活的产品列表
//     */
//    List<Product> findByProductIdInAndIsActiveTrue(List<Integer> productIds);


    /**
     * 根据产品ID列表批量查询产品
     * @param productIds 产品ID列表
     * @return 产品列表
     */
    @Query("SELECT p FROM Product p WHERE p.productId IN :productIds")
    List<Product> findByProductIdIn(@Param("productIds") List<Integer> productIds);

    /**
     * 根据产品ID列表批量查询激活的产品
     * @param productIds 产品ID列表
     * @return 激活的产品列表
     */
    @Query("SELECT p FROM Product p WHERE p.productId IN :productIds AND p.isActive = true")
    List<Product> findByProductIdInAndIsActiveTrue(@Param("productIds") List<Integer> productIds);
}