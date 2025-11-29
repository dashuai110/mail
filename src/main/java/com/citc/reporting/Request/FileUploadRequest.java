package com.citc.reporting.Request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "文件上传请求")
public class FileUploadRequest {

    @ApiModelProperty(value = "文件类型（可选，如：pdf, image等）")
    private String fileType;
}
