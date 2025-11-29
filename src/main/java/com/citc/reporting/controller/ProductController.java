package com.citc.reporting.controller;

import com.citc.reporting.Request.ProductPageRequest;
import com.citc.reporting.Request.ProductQueryRequest;
import com.citc.reporting.Request.ProductUploadRequest;
import com.citc.reporting.Response.*;
import com.citc.reporting.reportingenum.ProductCategoryEnum;
import com.citc.reporting.service.ArticleService;
import com.citc.reporting.service.ProductService;
import com.citc.reporting.util.BusinessException;
import com.citc.reporting.util.JwtTokenUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping("/api/products")
@Api(tags = "产品管理", description = "产品相关操作接口")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private ArticleService articleService;

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @PostMapping("/list")
    @ApiOperation(value = "获取产品列表(对应的首页用户登录购买过哪些）", notes = "根据用户登录状态返回不同的产品列表：登录用户返回购买过的商品，未登录用户返回最新商品")
    public ResponseEntity<Page<ProductResponse>> getProducts(
            @Valid @RequestBody ProductPageRequest pageRequest,
            @RequestHeader(value = "Authorization", required = false) String token,
            HttpServletRequest request) {

        log.info("获取产品列表请求，页码: {}, 每页大小: {}", pageRequest.getPage(), pageRequest.getSize());

        // 从token或请求中获取用户ID
        Integer userId = getUserIdFromToken(token);

        Page<ProductResponse> products = productService.getProducts(userId, pageRequest);
        return ResponseEntity.ok(products);
    }






    @PostMapping("/query")
    @ApiOperation(
            value = "根据商品类型查询产品",
            notes = "支持分页查询，不同商品类型有不同的国家要求<br/>" +
                    "商品类型枚举值：<br/>" +
                    "1 - 水电燃气账单（需要国家代码）<br/>" +
                    "2 - 司驾照/ID卡/护照（需要国家代码）<br/>" +
                    "3 - ESIM接码号（不需要国家代码）"
    )
    public ProductPageResponse queryProducts(@Valid @RequestBody ProductQueryRequest request) {
        return productService.queryProducts(request);
    }

    @GetMapping("/by-category/{categoryCode}")
    @ApiOperation(
            value = "根据商品类型查询所有产品（不分页）",
            notes = "商品类型枚举值：1-水电燃气账单, 2-司驾照/ID卡/护照, 3-ESIM接码号"
    )
    public List<ProductResponseCountry> getProductsByCategory(
            @ApiParam(value = "商品类型代码", required = true, example = "1", allowableValues = "1,2,3")
            @PathVariable String categoryCode) {
        return productService.getProductsByCategory(categoryCode);
    }

    @GetMapping("/countries/{categoryCode}")
    @ApiOperation(
            value = "获取指定商品类型下可用的国家列表",
            notes = "商品类型枚举值：<br/>" +
                    "1 - 水电燃气账单<br/>" +
                    "2 - 司驾照/ID卡/护照<br/>" +
                    "3 - ESIM接码号（返回空列表）<br/><br/>" +
                    "注意：只有商品类型1和2需要国家代码，商品类型3不需要国家代码"
    )
    public List<String> getAvailableCountries(
            @ApiParam(value = "商品类型代码", required = true, example = "1", allowableValues = "1,2,3")
            @PathVariable String categoryCode) {
        log.info("获取商品类型 {} 下的可用国家列表", categoryCode);

        if (!ProductCategoryEnum.isValidCode(categoryCode)) {
            throw new IllegalArgumentException("无效的商品类型: " + categoryCode +
                    "，有效值为：1-水电燃气账单, 2-司驾照/ID卡/护照, 3-ESIM接码号");
        }

        return productService.getAvailableCountries(categoryCode);
    }

    @GetMapping("/categories")
    @ApiOperation(value = "获取所有商品类型信息", notes = "返回所有可用的商品类型枚举值及其说明")
    public List<CategoryInfoResponse> getAllCategories() {
        return productService.getAllCategories();
    }

    @GetMapping("/category/{categoryCode}/info")
    @ApiOperation(
            value = "根据代码获取商品类型信息",
            notes = "商品类型枚举值：1-水电燃气账单, 2-司驾照/ID卡/护照, 3-ESIM接码号"
    )
    public CategoryInfoResponse getCategoryInfo(
            @ApiParam(value = "商品类型代码", required = true, example = "1", allowableValues = "1,2,3")
            @PathVariable String categoryCode) {
        return productService.getCategoryInfo(categoryCode);
    }

    @GetMapping("/enums/category")
    @ApiOperation(value = "获取商品类型枚举的完整信息", notes = "返回商品类型枚举的完整映射关系")
    public EnumInfoResponse getCategoryEnumInfo() {
        EnumInfoResponse response = new EnumInfoResponse();
        response.setEnumType("ProductCategory");

        List<EnumInfoResponse.EnumItem> items = Arrays.stream(ProductCategoryEnum.values())
                .map(category -> {
                    EnumInfoResponse.EnumItem item = new EnumInfoResponse.EnumItem();
                    item.setValue(category.getCode());
                    item.setLabel(category.getDescription());
                    item.setRequiresCountry(
                            category == ProductCategoryEnum.UTILITY_BILL ||
                                    category == ProductCategoryEnum.ID_CARD
                    );
                    return item;
                })
                .collect(Collectors.toList());

        response.setItems(items);
        return response;
    }

//    @GetMapping("/enums/category/mapping")
//    @ApiOperation(value = "获取商品类型枚举映射关系", notes = "返回简化的枚举映射关系字符串")
//    public String getCategoryEnumMapping() {
//        return ProductCategoryEnum.getCategoryMapping();
//    }










    /**
     * 从token中解析用户ID
     * 这里需要根据您实际的token验证机制来实现
     */
    private Integer getUserIdFromToken(String token) {
        if (token != null && token.startsWith("Bearer ")) {
            try {
                String authToken = token.substring(7);
                return jwtTokenUtil.getUserIdFromToken(authToken);
            } catch (Exception e) {
                log.warn("Token解析失败: {}", e.getMessage());
            }
        }
        return null;
    }



    @PostMapping("/upload")
    @ApiOperation(value = "商家上传商品", notes = "只有认证商家可以上传商品，PDF模板URL为必填字段")
    public ResponseEntity<ProductUploadResponse> uploadProduct(
            @Valid @RequestBody ProductUploadRequest request,
            @RequestHeader(value = "Authorization") String authHeader) {

        log.info("收到商品上传请求，商品名称: {}", request.getProductName());

        // 验证商家身份
        Integer userId = validateAndGetMerchant(authHeader);
        boolean isZsm = articleService.isZsmUser(userId);
        if (!isZsm) {
            throw new BusinessException("商家身份验证失败");
        }
        // 上传商品
        ProductUploadResponse response = productService.uploadProduct(request, String.valueOf(userId));

        return ResponseEntity.ok(response);
    }

    /**
     * 从token中获取用户ID
     */
    private Integer validateAndGetMerchant(String token) {
        if (token != null && token.startsWith("Bearer ")) {
            try {
                String authToken = token.substring(7);
                return jwtTokenUtil.getUserIdFromToken(authToken);
            } catch (Exception e) {
                log.warn("Token解析失败: {}", e.getMessage());
                throw new RuntimeException("Token无效");
            }
        }
        throw new RuntimeException("未提供有效的Token");
    }

}