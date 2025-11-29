package com.citc.reporting.service;

import com.citc.reporting.Response.FileUploadResponse;
import com.citc.reporting.util.BusinessException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;

@Service
@Slf4j
public class FileUploadService {

    @Autowired
    private FileStorageService fileStorageService;

    /**
     * 上传文件
     */
    public FileUploadResponse uploadFile(MultipartFile file, String fileType) {
        log.info("开始上传文件: {}, 类型: {}, 大小: {} bytes",
                file.getOriginalFilename(), fileType, file.getSize());

        // 验证文件类型
        validateFileType(file, fileType);

        // 存储文件
        String fileName = fileStorageService.storeFile(file);

        // 生成文件访问URL
        String fileUrl = fileStorageService.generateFileUrl(fileName);

        // 构建响应
        FileUploadResponse response = new FileUploadResponse();
        response.setFileName(fileName);
        response.setFileUrl(fileUrl);
        response.setFileSize(file.getSize());
        response.setFileType(getContentType(file));
        response.setUploadTime(LocalDateTime.now());
        response.setMessage("文件上传成功");

        log.info("文件上传完成: {}, URL: {}", fileName, fileUrl);
        return response;
    }

    /**
     * 验证文件类型
     */
    private void validateFileType(MultipartFile file, String expectedFileType) {
        String contentType = file.getContentType();
        String originalFilename = file.getOriginalFilename();

        log.info("文件类型验证 - 原始文件名: {}, 内容类型: {}, 期望类型: {}",
                originalFilename, contentType, expectedFileType);

        // 检查文件是否为空
        if (file.isEmpty()) {
            throw new BusinessException("文件为空: " + originalFilename);
        }

        // 检查文件大小（最大50MB）
        if (file.getSize() > 50 * 1024 * 1024) {
            throw new BusinessException("文件大小超过限制: " + originalFilename);
        }

        // 验证文件类型
        if ("pdf".equalsIgnoreCase(expectedFileType)) {
            if (!"application/pdf".equalsIgnoreCase(contentType) &&
                    !originalFilename.toLowerCase().endsWith(".pdf")) {
                throw new BusinessException("只允许上传PDF文件: " + originalFilename);
            }
        } else if ("image".equalsIgnoreCase(expectedFileType)) {
            if (contentType == null || !contentType.startsWith("image/")) {
                throw new BusinessException("只允许上传图片文件: " + originalFilename);
            }
        }
        // 其他文件类型验证可以根据需要添加
    }

    /**
     * 获取文件内容类型
     */
    private String getContentType(MultipartFile file) {
        String contentType = file.getContentType();
        if (contentType == null) {
            String filename = file.getOriginalFilename();
            if (filename != null) {
                if (filename.toLowerCase().endsWith(".pdf")) {
                    return "application/pdf";
                } else if (filename.toLowerCase().endsWith(".jpg") ||
                        filename.toLowerCase().endsWith(".jpeg")) {
                    return "image/jpeg";
                } else if (filename.toLowerCase().endsWith(".png")) {
                    return "image/png";
                }
            }
        }
        return contentType;
    }
}
