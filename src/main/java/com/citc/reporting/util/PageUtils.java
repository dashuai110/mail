package com.citc.reporting.util;

import org.springframework.data.domain.PageRequest;

public class PageUtils {

    /**
     * 修正前端页码（前端从1开始，后端从0开始）
     */
    public static int correctPage(int page) {
        return Math.max(page - 1, 0);
    }

    /**
     * 创建分页请求，自动修正页码
     */
    public static PageRequest createPageRequest(int page, int size) {
        return PageRequest.of(correctPage(page), size);
    }
}
