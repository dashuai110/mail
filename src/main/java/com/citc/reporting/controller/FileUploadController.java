package com.citc.reporting.controller;

import com.citc.reporting.Response.FileUploadResponse;
import com.citc.reporting.service.ArticleService;
import com.citc.reporting.service.FileStorageService;
import com.citc.reporting.service.FileUploadService;
import com.citc.reporting.util.BusinessException;
import com.citc.reporting.util.JwtTokenUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.commons.CommonsMultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.Enumeration;
import java.util.List;

@RestController
@RequestMapping("/api/files")
@Api(tags = "文件管理", description = "文件上传下载相关接口")
@Slf4j
public class FileUploadController {

    @Autowired
    private FileUploadService fileUploadService;

    @Autowired
    private FileStorageService fileStorageService;

    @Autowired
    private ArticleService articleService;

    @Autowired
    private JwtTokenUtil jwtTokenUtil;











    @PostMapping("/upload")
    @ApiOperation(value = "上传文件", notes = "上传文件到服务器并返回访问URL")
    public ResponseEntity<FileUploadResponse> uploadFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "fileType", required = false) String fileType,
            @RequestHeader(value = "Authorization") String authHeader) {

        log.info("收到文件上传请求，文件名: {}, 文件类型: {}, 大小: {} bytes",
                file.getOriginalFilename(), fileType, file.getSize());

        // 验证商家身份
        Integer userId = getUserIdFromToken(authHeader);
        boolean isZsm = articleService.isZsmUser(userId);
        if (!isZsm) {
            throw new BusinessException("只有授权商家可以上传文件");
        }

        // 上传文件
        FileUploadResponse response = fileUploadService.uploadFile(file, fileType);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/download/{fileName:.+}")
    @ApiOperation(value = "下载文件", notes = "根据文件名下载文件")
    public ResponseEntity<Resource> downloadFile(
            @PathVariable String fileName,
            HttpServletRequest request) {

        log.info("文件下载请求: {}", fileName);

        try {
            // 加载文件
            Resource resource = fileStorageService.loadFileAsResource(fileName);

            // 确定内容类型
            String contentType = null;
            try {
                contentType = request.getServletContext().getMimeType(resource.getFile().getAbsolutePath());
            } catch (IOException ex) {
                log.info("无法确定文件类型");
            }

            if (contentType == null) {
                contentType = "application/octet-stream";
            }

            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(contentType))
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=\"" + resource.getFilename() + "\"")
                    .body(resource);

        } catch (Exception e) {
            log.error("文件下载失败: {}", fileName, e);
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * 验证商家身份（复用之前的验证逻辑）
     */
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