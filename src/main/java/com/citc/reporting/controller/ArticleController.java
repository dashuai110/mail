package com.citc.reporting.controller;

// ArticleController.jav
import com.citc.reporting.Request.CreateArticleRequest;
import com.citc.reporting.Request.UpdateArticleRequest;
import com.citc.reporting.Response.ArticleResponse;
import com.citc.reporting.service.ArticleService;
import com.citc.reporting.util.JwtTokenUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/articles")
@Slf4j
@Api(tags = "文章管理", description = "文章相关操作接口")
public class ArticleController {

    @Autowired
    private ArticleService articleService;

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @PostMapping
    @ApiOperation(value = "创建文章", notes = "只有zsm用户可以创建文章")
    public ResponseEntity<ArticleResponse> createArticle(
            @Valid @RequestBody CreateArticleRequest request,
            @RequestHeader(value = "Authorization") String token) {

        Integer userId = getUserIdFromToken(token);
        log.info("创建文章请求，用户ID: {}, 标题: {}", userId, request.getTitle());

        ArticleResponse response = articleService.createArticle(request, userId);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{articleId}")
    @ApiOperation(value = "更新文章", notes = "只有zsm用户可以更新文章")
    public ResponseEntity<ArticleResponse> updateArticle(
            @PathVariable Integer articleId,
            @Valid @RequestBody UpdateArticleRequest request,
            @RequestHeader(value = "Authorization") String token) {

        Integer userId = getUserIdFromToken(token);
        log.info("更新文章请求，文章ID: {}, 用户ID: {}", articleId, userId);

        ArticleResponse response = articleService.updateArticle(articleId, request, userId);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{articleId}")
    @ApiOperation(value = "删除文章", notes = "只有zsm用户可以删除文章")
    public ResponseEntity<Map<String, Object>> deleteArticle(
            @PathVariable Integer articleId,
            @RequestHeader(value = "Authorization") String token) {

        Integer userId = getUserIdFromToken(token);
        log.info("删除文章请求，文章ID: {}, 用户ID: {}", articleId, userId);

        articleService.deleteArticle(articleId, userId);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "文章删除成功");
        return ResponseEntity.ok(response);
    }

    @GetMapping
    @ApiOperation(value = "获取文章列表", notes = "所有用户都可以查看文章列表")
    public ResponseEntity<Page<ArticleResponse>> getAllArticles(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<ArticleResponse> articles = articleService.getAllArticles(pageable);
        return ResponseEntity.ok(articles);
    }

    @GetMapping("/{articleId}")
    @ApiOperation(value = "获取文章详情", notes = "所有用户都可以查看文章详情")
    public ResponseEntity<ArticleResponse> getArticleById(@PathVariable Integer articleId) {
        ArticleResponse article = articleService.getArticleById(articleId);
        return ResponseEntity.ok(article);
    }

    @GetMapping("/search")
    @ApiOperation(value = "搜索文章", notes = "所有用户都可以搜索文章")
    public ResponseEntity<Page<ArticleResponse>> searchArticles(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<ArticleResponse> articles = articleService.searchArticles(keyword, pageable);
        return ResponseEntity.ok(articles);
    }

    @GetMapping("/zsm")
    @ApiOperation(value = "获取zsm用户的文章", notes = "获取zsm用户的所有文章")
    public ResponseEntity<List<ArticleResponse>> getZsmArticles() {
        List<ArticleResponse> articles = articleService.getZsmArticles();
        return ResponseEntity.ok(articles);
    }

    @GetMapping("/check-zsm")
    @ApiOperation(value = "检查当前用户是否为zsm", notes = "检查当前登录用户是否有zsm权限")
    public ResponseEntity<Map<String, Object>> checkZsmPermission(
            @RequestHeader(value = "Authorization") String token) {

        Integer userId = getUserIdFromToken(token);
        boolean isZsm = articleService.isZsmUser(userId);

        Map<String, Object> response = new HashMap<>();
        response.put("isZsm", isZsm);
        response.put("message", isZsm ? "当前用户是zsm" : "当前用户不是zsm");
        return ResponseEntity.ok(response);
    }

    /**
     * 从token中获取用户ID
     */
    private Integer getUserIdFromToken(String token) {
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
