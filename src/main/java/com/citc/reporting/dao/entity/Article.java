package com.citc.reporting.dao.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import java.sql.Timestamp;

@Entity
@Table(name = "articles")
@Data
public class Article {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @ApiModelProperty(value = "文章ID", example = "1")
    private Integer articleId;

    @NotBlank(message = "标题不能为空")
    @ApiModelProperty(value = "文章标题", required = true, example = "我的第一篇文章")
    private String title;

    @NotBlank(message = "内容不能为空")
    @Column(columnDefinition = "LONGTEXT")
    @ApiModelProperty(value = "文章内容", required = true, example = "这是文章的内容...")
    private String content;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id")
    @ApiModelProperty(value = "作者")
    private User author;

    @CreationTimestamp
    @ApiModelProperty(value = "创建时间")
    private Timestamp createdAt;

    @UpdateTimestamp
    @ApiModelProperty(value = "更新时间")
    private Timestamp updatedAt;
}
