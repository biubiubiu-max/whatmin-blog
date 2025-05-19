package com.whatmin.tools.commons.utils;

import org.bouncycastle.crypto.digests.SM3Digest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;


@Component
public class SM3PasswordEncoder {

    private static final SecureRandom secureRandom = new SecureRandom();
    private static final Logger log = LoggerFactory.getLogger(SM3PasswordEncoder.class);

    // 编码密码，返回哈希值
    public String encode(String rawPassword, byte[] salt) {
        byte[] hash = sm3(rawPassword, salt);  // 使用盐和密码生成哈希值
        return Base64.getEncoder().encodeToString(hash);
    }

    // 验证密码是否匹配
    public boolean matches(String rawPassword, String storedHash, byte[] salt) {
        byte[] hashToCompare = sm3(rawPassword, salt);
        return MessageDigest.isEqual(Base64.getDecoder().decode(storedHash), hashToCompare);
    }

    // 生成随机盐
    public byte[] generateSalt() {
        // 随机的盐存到服务器
        // 盐的长度
        int SALT_LENGTH = 16;
        byte[] salt = new byte[SALT_LENGTH];
        secureRandom.nextBytes(salt);
        return salt;
    }

    /**
     * 返回固定盐的byte
     *
     * @return byte[]
     */
    public byte[] generateSaltWithFixedPrefix(String fixedSaltPrefix) {
        // 将固定盐前缀转换为字节
        // 返回一个数组，其中第一个元素是固定盐前缀的字节
        return fixedSaltPrefix.getBytes(StandardCharsets.UTF_8);
    }

    public String bytesToHex(byte[] bytes) {
        StringBuilder hexString = new StringBuilder();
        for (byte b : bytes) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) {
                hexString.append('0');
            }
            hexString.append(hex);
        }
        return hexString.toString();
    }

    public byte[] mergeSalts(byte[]... salts) {
        // 计算所有盐值数组的总长度以确定合并后字节数组的大小
        int totalLength = 0;
        for (byte[] salt : salts) {
            if (salt != null) {
                totalLength += salt.length;
            }
        }

        // 创建一个新的字节数组用于存放合并后的结果
        byte[] combinedSalt = new byte[totalLength];

        // 初始化一个指针，用于追踪combinedSalt中当前写入的位置
        int currentPosition = 0;

        // 遍历每个盐值数组，并将其内容复制到combinedSalt中
        for (byte[] salt : salts) {
            if (salt != null) {
                for (Byte b : salt) {
                    combinedSalt[currentPosition++] = b;
                }
            }
        }

        return combinedSalt;
    }

    // 使用SM3算法生成哈希值
    private byte[] sm3(String data, byte[] salt) {
        SM3Digest digest = new SM3Digest();
        digest.update(salt, 0, salt.length);  // 更新盐
        byte[] inputBytes = data.getBytes(StandardCharsets.UTF_8);
        digest.update(inputBytes, 0, inputBytes.length);  // 更新密码
        byte[] hash = new byte[digest.getDigestSize()];
        digest.doFinal(hash, 0);  // 完成哈希计算
        return hash;
    }
}

