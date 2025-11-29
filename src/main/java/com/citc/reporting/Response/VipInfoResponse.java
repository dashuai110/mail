package com.citc.reporting.Response;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
@ApiModel(description = "会员信息响应")
public class VipInfoResponse {

    @ApiModelProperty(value = "用户ID", example = "1")
    private Integer userId;

    @ApiModelProperty(value = "用户名", example = "zsm")
    private String username;

    @ApiModelProperty(value = "会员等级", example = "0")
    private Integer vipLevel;

    @ApiModelProperty(value = "会员等级名称", example = "普通用户")
    private String vipLevelName;

    @ApiModelProperty(value = "今日已下载次数", example = "5")
    private Integer dailyDownloadCount;

    @ApiModelProperty(value = "今日下载限制", example = "10")
    private Integer dailyDownloadLimit;

    @ApiModelProperty(value = "总下载次数", example = "150")
    private Integer totalDownloadCount;

    @ApiModelProperty(value = "会员到期时间")
    private Date vipExpireTime;

    @ApiModelProperty(value = "是否已过期", example = "false")
    private Boolean expired;

    @ApiModelProperty(value = "剩余下载次数", example = "5")
    private Integer remainingDownloads;
}