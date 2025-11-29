package com.citc.reporting.util;

import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

// PasswordUtil.java
@Component
public class PasswordUtil {

    private static final String SALT = "000";

    public String encryptPassword(String password) {
        try {
            // 第一次MD5加密
            String firstHash = md5(password);
            // 加盐后进行第二次MD5加密
            return md5(firstHash + SALT);
        } catch (Exception e) {
            throw new RuntimeException("密码加密失败", e);
        }
    }

    public boolean verifyPassword(String inputPassword, String storedPassword) {
        String encryptedInput = encryptPassword(inputPassword);
        return encryptedInput.equals(storedPassword);
    }

    private String md5(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] messageDigest = md.digest(input.getBytes(StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();
            for (byte b : messageDigest) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
}