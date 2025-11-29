package com.citc.reporting.Request;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel(description = "创建文章请求")
public class CreateArticleRequest {

    @NotBlank(message = "标题不能为空")
    @ApiModelProperty(value = "文章标题", required = true, example = "我的第一篇文章")
    private String title;

    @NotBlank(message = "内容不能为空")
    @ApiModelProperty(value = "文章内容", required = true, example = "这是文章的内容...")
    private String content;
}