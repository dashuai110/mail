package com.citc.reporting.dao.mapper;

// ArticleRepository.java

import com.citc.reporting.dao.entity.Article;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Integer> {

    Page<Article> findAllByOrderByCreatedAtDesc(Pageable pageable);

    List<Article> findByAuthorUserIdOrderByCreatedAtDesc(Integer authorId);

    Page<Article> findByAuthorUserIdOrderByCreatedAtDesc(Integer authorId, Pageable pageable);

    Optional<Article> findByArticleIdAndAuthorUserId(Integer articleId, Integer authorId);

    @Query("SELECT a FROM Article a WHERE a.title LIKE %:keyword% OR a.content LIKE %:keyword%")
    Page<Article> searchArticles(@Param("keyword") String keyword, Pageable pageable);

    long countByAuthorUserId(Integer authorId);
}