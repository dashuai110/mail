package com.citc.reporting.service;

import com.citc.reporting.util.BusinessException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.PostConstruct;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Service
@Slf4j
public class FileStorageService {

    private final String uploadDir;
    private final String baseUrl;
    private final Path fileStorageLocation;

    public FileStorageService(
            @Value("${file.upload-dir:uploads}") String uploadDir,
            @Value("${file.base-url:http://172.245.148.125:8080}") String baseUrl) {
        this.uploadDir = uploadDir;
        this.baseUrl = baseUrl;
        this.fileStorageLocation = Paths.get(uploadDir).toAbsolutePath().normalize();
        try {
            Files.createDirectories(this.fileStorageLocation);
            log.info("文件上传目录创建成功: {}", this.fileStorageLocation);
        } catch (Exception ex) {
            throw new RuntimeException("无法创建文件上传目录", ex);
        }
    }

    /**
     * 存储文件
     */
    public String storeFile(MultipartFile file) {
        try {
            // 验证文件名
            String fileName = StringUtils.cleanPath(file.getOriginalFilename());
            if (fileName.contains("..")) {
                throw new BusinessException("文件名包含非法路径序列: " + fileName);
            }

            // 生成新的文件名（避免重名）
            String fileExtension = getFileExtension(fileName);
            String newFileName = generateFileName(fileExtension);

            // 复制文件到目标位置
            Path targetLocation = this.fileStorageLocation.resolve(newFileName);
            Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);

            log.info("文件保存成功: {}", targetLocation.toString());
            return newFileName;

        } catch (IOException ex) {
            throw new BusinessException("无法存储文件: " + file.getOriginalFilename(), ex);
        }
    }

    /**
     * 生成文件访问URL
     */
    public String generateFileUrl(String fileName) {
        return baseUrl + "/api/files/download/" + fileName;
    }

    /**
     * 加载文件
     */
    public Resource loadFileAsResource(String fileName) {
        try {
            Path filePath = this.fileStorageLocation.resolve(fileName).normalize();
            Resource resource = new UrlResource(filePath.toUri());
            if (resource.exists()) {
                return resource;
            } else {
                throw new BusinessException("文件未找到: " + fileName);
            }
        } catch (MalformedURLException ex) {
            throw new BusinessException("文件未找到: " + fileName, ex);
        }
    }

    /**
     * 获取文件扩展名
     */
    private String getFileExtension(String fileName) {
        if (fileName.lastIndexOf(".") != -1 && fileName.lastIndexOf(".") != 0) {
            return fileName.substring(fileName.lastIndexOf(".") + 1);
        }
        return "";
    }

    /**
     * 生成唯一文件名
     */
    private String generateFileName(String fileExtension) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String random = UUID.randomUUID().toString().substring(0, 8);
        if (!StringUtils.isEmpty(fileExtension)) {
            return timestamp + "_" + random + "." + fileExtension.toLowerCase();
        }
        return timestamp + "_" + random;
    }

    /**
     * 获取文件存储目录
     */
    public String getUploadDir() {
        return uploadDir;
    }
}
