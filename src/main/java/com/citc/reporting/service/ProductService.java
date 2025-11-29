package com.citc.reporting.service;

import com.citc.reporting.Request.ProductPageRequest;
import com.citc.reporting.Request.ProductQueryRequest;
import com.citc.reporting.Request.ProductUploadRequest;
import com.citc.reporting.Response.*;
import com.citc.reporting.dao.entity.Product;
import com.citc.reporting.dao.mapper.OrderItemRepository;
import com.citc.reporting.dao.mapper.ProductRepository;
import com.citc.reporting.reportingenum.ProductCategoryEnum;
import com.citc.reporting.util.BusinessException;
import com.citc.reporting.util.PageUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
@Transactional(rollbackFor = Exception.class)
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    /**
     * 根据用户ID获取产品列表
     * 如果用户已登录(userId不为null)，返回其购买过的商品
     * 如果用户未登录(userId为null)，返回最新商品
     */


    public Page<ProductResponse> getProducts(Integer userId, ProductPageRequest pageRequest) {
        Page<Product> productPage;

        // 使用工具方法创建分页请求
        PageRequest pageable = PageUtils.createPageRequest(pageRequest.getPage(), pageRequest.getSize());

        if (userId != null) {
            log.info("用户 {} 已登录，查询购买过的商品", userId);
            productPage = orderItemRepository.findPurchasedProductsByUserId(userId, pageable);
        } else {
            log.info("用户未登录，查询最新商品");
            productPage = productRepository.findByIsActiveTrueOrderByCreatedAtDesc(pageable);
        }

        List<ProductResponse> productResponses = productPage.getContent().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return new PageImpl<>(productResponses, productPage.getPageable(), productPage.getTotalElements());
    }





    /**
     * 根据商品类型查询产品（新接口）
     */
    public ProductPageResponse queryProducts(ProductQueryRequest request) {
        log.info("根据商品类型查询产品: category={}, countryCode={}", request.getCategory(), request.getCountryCode());

        // 验证参数
        request.validate();

        // 构建查询条件并执行分页查询
        Page<Product> productPage = buildAndExecuteQuery(request);

        // 转换为响应对象
        return convertToPageResponse(productPage);
    }

    /**
     * 根据商品类型查询所有产品（不分页）
     */
    public List<ProductResponseCountry> getProductsByCategory(String categoryCode) {
        log.info("根据商品类型查询产品: {}", categoryCode);

        if (!ProductCategoryEnum.isValidCode(categoryCode)) {
            throw new IllegalArgumentException("无效的商品类型: " + categoryCode);
        }

        List<Product> products = productRepository.findByCategoryAndIsActiveTrueOrderByCreatedAtDesc(categoryCode);
        return products.stream()
                .map(this::convertToResponseCountry)
                .collect(Collectors.toList());
    }

    /**
     * 获取指定商品类型下可用的国家列表
     */
    public List<String> getAvailableCountries(String categoryCode) {
        log.info("获取商品类型 {} 下的可用国家列表", categoryCode);

        if (!ProductCategoryEnum.isValidCode(categoryCode)) {
            throw new IllegalArgumentException("无效的商品类型: " + categoryCode);
        }

        ProductCategoryEnum category = ProductCategoryEnum.getByCode(categoryCode);

        // ESM接码号没有国家概念
        if (category == ProductCategoryEnum.ESM_NUMBER) {
            return null;
        }

        return productRepository.findDistinctCountryCodesByCategory(categoryCode);
    }

    /**
     * 获取所有商品类型信息
     */
    public List<CategoryInfoResponse> getAllCategories() {
        log.info("获取所有商品类型信息");

        return Arrays.stream(ProductCategoryEnum.values())
                .map(category -> {
                    CategoryInfoResponse response = new CategoryInfoResponse();
                    response.setCode(category.getCode());
                    response.setDescription(category.getDescription());
                    response.setRequiresCountry(
                            category == ProductCategoryEnum.UTILITY_BILL ||
                                    category == ProductCategoryEnum.ID_CARD
                    );
                    return response;
                })
                .collect(Collectors.toList());
    }

    /**
     * 根据代码获取商品类型信息
     */
    public CategoryInfoResponse getCategoryInfo(String categoryCode) {
        log.info("获取商品类型信息: {}", categoryCode);

        ProductCategoryEnum category = ProductCategoryEnum.getByCode(categoryCode);
        if (category == null) {
            throw new IllegalArgumentException("无效的商品类型: " + categoryCode);
        }

        CategoryInfoResponse response = new CategoryInfoResponse();
        response.setCode(category.getCode());
        response.setDescription(category.getDescription());
        response.setRequiresCountry(
                category == ProductCategoryEnum.UTILITY_BILL ||
                        category == ProductCategoryEnum.ID_CARD
        );

        return response;
    }

    /**
     * 构建并执行查询
     */
    private Page<Product> buildAndExecuteQuery(ProductQueryRequest request) {
        ProductCategoryEnum categoryEnum = request.getCategoryEnum();
        Pageable pageable = PageRequest.of(request.getPageNum() - 1, request.getPageSize());

        // 根据不同的条件组合构建查询
        if (categoryEnum == ProductCategoryEnum.ESM_NUMBER) {
            // ESM接码号不需要国家代码
            if (StringUtils.isNotBlank(request.getBrand()) && request.getFeatured() != null) {
                return productRepository.findByCategoryAndBrandAndIsFeaturedAndIsActiveTrueOrderByCreatedAtDesc(
                        request.getCategory(), request.getBrand(), request.getFeatured(), pageable);
            } else if (StringUtils.isNotBlank(request.getBrand())) {
                return productRepository.findByCategoryAndBrandAndIsFeaturedAndIsActiveTrueOrderByCreatedAtDesc(
                        request.getCategory(), request.getBrand(), null, pageable);
            } else if (request.getFeatured() != null) {
                return productRepository.findByCategoryAndBrandAndIsFeaturedAndIsActiveTrueOrderByCreatedAtDesc(
                        request.getCategory(), null, request.getFeatured(), pageable);
            } else {
                return productRepository.findByCategoryAndIsActiveTrueOrderByCreatedAtDesc(
                        request.getCategory(), pageable);
            }
        } else {
            // 水电燃气账单和驾照类需要国家代码
            if (StringUtils.isNotBlank(request.getBrand()) && request.getFeatured() != null) {
                return productRepository.findByCategoryAndCountryCodeAndBrandAndIsFeaturedAndIsActiveTrueOrderByCreatedAtDesc(
                        request.getCategory(), request.getCountryCode(), request.getBrand(), request.getFeatured(), pageable);
            } else if (StringUtils.isNotBlank(request.getBrand())) {
                return productRepository.findByCategoryAndCountryCodeAndBrandAndIsFeaturedAndIsActiveTrueOrderByCreatedAtDesc(
                        request.getCategory(), request.getCountryCode(), request.getBrand(), null, pageable);
            } else if (request.getFeatured() != null) {
                return productRepository.findByCategoryAndCountryCodeAndBrandAndIsFeaturedAndIsActiveTrueOrderByCreatedAtDesc(
                        request.getCategory(), request.getCountryCode(), null, request.getFeatured(), pageable);
            } else {
                return productRepository.findByCategoryAndCountryCodeAndIsActiveTrueOrderByCreatedAtDesc(
                        request.getCategory(), request.getCountryCode(), pageable);
            }
        }
    }

    /**
     * 转换为分页响应
     */
    private ProductPageResponse convertToPageResponse(Page<Product> productPage) {
        ProductPageResponse response = new ProductPageResponse();
        response.setTotal(productPage.getTotalElements());
        response.setPageNum(productPage.getNumber() + 1);
        response.setPageSize(productPage.getSize());
        response.setTotalPages(productPage.getTotalPages());

        List<ProductResponseCountry> productResponses = productPage.getContent()
                .stream()
                .map(this::convertToResponseCountry)
                .collect(Collectors.toList());

        response.setProducts(productResponses);
        return response;
    }

    /**
     * 转换为新的响应对象（ProductResponseCountry）
     */
    private ProductResponseCountry convertToResponseCountry(Product product) {
        ProductResponseCountry response = new ProductResponseCountry();
        BeanUtils.copyProperties(product, response);

        // 设置额外的字段
        response.setActive(product.getIsActive());
        response.setFeatured(product.getIsFeatured());

        // 设置商品类型描述
        ProductCategoryEnum categoryEnum = ProductCategoryEnum.getByCode(product.getCategory());
        if (categoryEnum != null) {
            response.setCategoryDesc(categoryEnum.getDescription());
        }

        return response;
    }


    /**
     * 将Product实体转换为ProductResponse DTO
     */
    private ProductResponse convertToResponse(Product product) {
        ProductResponse response = new ProductResponse();
        BeanUtils.copyProperties(product, response);
        return response;
    }



    @Transactional
    public ProductUploadResponse uploadProduct(ProductUploadRequest request, String merchantUsername) {
        log.info("商家 {} 上传商品: {}", merchantUsername, request.getProductName());

        // 检查商品编码是否重复
        if (StringUtils.isNotBlank(request.getProductCode())) {
            Optional<Product> existingProduct = productRepository.findByProductCode(request.getProductCode());
            if (existingProduct.isPresent()) {
                throw new BusinessException("商品编码已存在: " + request.getProductCode());
            }
        }

        // 创建商品实体
        Product product = new Product();
        product.setProductName(request.getProductName());
        product.setPdfTemplateUrl(request.getPdfTemplateUrl());
        product.setProductCode(request.getProductCode());
        product.setCategory(request.getCategory());
        product.setBrand(request.getBrand());
        product.setBasePrice(request.getBasePrice());
        product.setCurrentPrice(request.getCurrentPrice());
        product.setCostPrice(request.getCostPrice());
        product.setStockQuantity(request.getStockQuantity() != null ? request.getStockQuantity() : 0);
        product.setMinStockLevel(request.getMinStockLevel() != null ? request.getMinStockLevel() : 0);
        product.setIsFeatured(request.getIsFeatured() != null ? request.getIsFeatured() : false);
        product.setCountryCode(request.getCountryCode());
        product.setIsActive(true); // 新上传的商品默认激活

        // 保存商品
        Product savedProduct = productRepository.save(product);
        log.info("商品上传成功，商品ID: {}", savedProduct.getProductId());

        // 构建响应
        ProductUploadResponse response = new ProductUploadResponse();
        response.setProductId(savedProduct.getProductId());
        response.setProductName(savedProduct.getProductName());
        response.setProductCode(savedProduct.getProductCode());
        response.setPdfTemplateUrl(savedProduct.getPdfTemplateUrl());
        response.setCreatedAt(savedProduct.getCreatedAt());
        response.setMessage("商品上传成功");

        return response;
    }


}