package com.citc.reporting.Response;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.sql.Timestamp;

@Data
@ApiModel(description = "文章响应")
public class ArticleResponse {

    @ApiModelProperty(value = "文章ID", example = "1")
    private Integer articleId;

    @ApiModelProperty(value = "文章标题", example = "我的第一篇文章")
    private String title;

    @ApiModelProperty(value = "文章内容", example = "这是文章的内容...")
    private String content;

    @ApiModelProperty(value = "作者ID", example = "1")
    private Integer authorId;

    @ApiModelProperty(value = "作者用户名", example = "zsm")
    private String authorName;

    @ApiModelProperty(value = "创建时间")
    private Timestamp createdAt;

    @ApiModelProperty(value = "更新时间")
    private Timestamp updatedAt;
}