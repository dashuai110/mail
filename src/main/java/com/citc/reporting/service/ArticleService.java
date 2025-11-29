package com.citc.reporting.service;

// ArticleService.java


import com.citc.reporting.Request.CreateArticleRequest;
import com.citc.reporting.Request.UpdateArticleRequest;
import com.citc.reporting.Response.ArticleResponse;
import com.citc.reporting.dao.entity.Article;
import com.citc.reporting.dao.entity.User;
import com.citc.reporting.dao.mapper.ArticleRepository;
import com.citc.reporting.dao.mapper.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class ArticleService {

    @Autowired
    private ArticleRepository articleRepository;

    @Autowired
    private UserRepository userRepository;

    /**
     * 创建文章（只有zsm用户可以创建）
     */
    @Transactional
    public ArticleResponse createArticle(CreateArticleRequest request, Integer authorId) {
        // 验证用户是否为zsm
        User author = userRepository.findById(authorId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));

        if (!"zsm".equals(author.getUsername())) {
            throw new RuntimeException("只有zsm用户可以创建文章");
        }

        Article article = new Article();
        article.setTitle(request.getTitle());
        article.setContent(request.getContent());
        article.setAuthor(author);

        Article savedArticle = articleRepository.save(article);
        log.info("文章创建成功，ID: {}, 标题: {}", savedArticle.getArticleId(), savedArticle.getTitle());

        return convertToResponse(savedArticle);
    }

    /**
     * 更新文章（只有zsm用户可以更新）
     */
    @Transactional
    public ArticleResponse updateArticle(Integer articleId, UpdateArticleRequest request, Integer authorId) {
        // 验证用户是否为zsm
        User author = userRepository.findById(authorId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));

        if (!"zsm".equals(author.getUsername())) {
            throw new RuntimeException("只有zsm用户可以更新文章");
        }

        Article article = articleRepository.findByArticleIdAndAuthorUserId(articleId, authorId)
                .orElseThrow(() -> new RuntimeException("文章不存在或无权修改"));

        article.setTitle(request.getTitle());
        article.setContent(request.getContent());

        Article updatedArticle = articleRepository.save(article);
        log.info("文章更新成功，ID: {}, 标题: {}", updatedArticle.getArticleId(), updatedArticle.getTitle());

        return convertToResponse(updatedArticle);
    }

    /**
     * 删除文章（只有zsm用户可以删除）
     */
    @Transactional
    public void deleteArticle(Integer articleId, Integer authorId) {
        // 验证用户是否为zsm
        User author = userRepository.findById(authorId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));

        if (!"zsm".equals(author.getUsername())) {
            throw new RuntimeException("只有zsm用户可以删除文章");
        }

        Article article = articleRepository.findByArticleIdAndAuthorUserId(articleId, authorId)
                .orElseThrow(() -> new RuntimeException("文章不存在或无权删除"));

        articleRepository.delete(article);
        log.info("文章删除成功，ID: {}", articleId);
    }

    /**
     * 获取所有文章（所有用户都可以查看）
     */
    public Page<ArticleResponse> getAllArticles(Pageable pageable) {
        return articleRepository.findAllByOrderByCreatedAtDesc(pageable)
                .map(this::convertToResponse);
    }

    /**
     * 根据ID获取文章（所有用户都可以查看）
     */
    public ArticleResponse getArticleById(Integer articleId) {
        Article article = articleRepository.findById(articleId)
                .orElseThrow(() -> new RuntimeException("文章不存在"));
        return convertToResponse(article);
    }

    /**
     * 搜索文章（所有用户都可以搜索）
     */
    public Page<ArticleResponse> searchArticles(String keyword, Pageable pageable) {
        return articleRepository.searchArticles(keyword, pageable)
                .map(this::convertToResponse);
    }

    /**
     * 获取zsm用户的文章
     */
    public List<ArticleResponse> getZsmArticles() {
        User zsmUser = userRepository.findByUsername("zsm")
                .orElseThrow(() -> new RuntimeException("zsm用户不存在"));

        return articleRepository.findByAuthorUserIdOrderByCreatedAtDesc(zsmUser.getUserId())
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    /**
     * 检查用户是否为zsm
     */
    public boolean isZsmUser(Integer userId) {
        try {
            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("用户不存在"));
            return "zsm".equals(user.getUsername());
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * 转换实体为响应对象
     */
    private ArticleResponse convertToResponse(Article article) {
        ArticleResponse response = new ArticleResponse();
        response.setArticleId(article.getArticleId());
        response.setTitle(article.getTitle());
        response.setContent(article.getContent());
        response.setAuthorId(article.getAuthor().getUserId());
        response.setAuthorName(article.getAuthor().getUsername());
        response.setCreatedAt(article.getCreatedAt());
        response.setUpdatedAt(article.getUpdatedAt());
        return response;
    }
}