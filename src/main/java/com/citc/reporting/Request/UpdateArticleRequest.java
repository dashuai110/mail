package com.citc.reporting.Request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel(description = "更新文章请求")
public class UpdateArticleRequest {

    @NotBlank(message = "标题不能为空")
    @ApiModelProperty(value = "文章标题", required = true, example = "更新后的文章标题")
    private String title;

    @NotBlank(message = "内容不能为空")
    @ApiModelProperty(value = "文章内容", required = true, example = "更新后的文章内容...")
    private String content;
}