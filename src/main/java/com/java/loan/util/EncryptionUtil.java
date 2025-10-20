package com.java.loan.util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.Base64;

@Component
public class EncryptionUtil {

    private static final String TRANSFORMATION = "AES/GCM/NoPadding";
    private static final String ALGORITHM = "AES";
    private static final int AES_KEY_SIZE = 16; // 16 bytes for AES-128
    private static final int GCM_IV_SIZE = 12; // 12 bytes recommended for GCM
    private static final int GCM_TAG_LENGTH = 128; // in bits

    private final SecretKeySpec secretKey;
    private final SecureRandom secureRandom = new SecureRandom();

    public EncryptionUtil(@Value("${encryption.secret-key}") String key) {
        byte[] keyBytes = key.getBytes(StandardCharsets.UTF_8);
        if (keyBytes.length != AES_KEY_SIZE) {
            throw new IllegalArgumentException("Encryption key must be exactly " + AES_KEY_SIZE + " bytes (characters) for AES-128.");
        }
        this.secretKey = new SecretKeySpec(keyBytes, ALGORITHM);
    }

    public String encrypt(String strToEncrypt) throws GeneralSecurityException {
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        byte[] iv = new byte[GCM_IV_SIZE];
        secureRandom.nextBytes(iv);
        GCMParameterSpec parameterSpec = new GCMParameterSpec(GCM_TAG_LENGTH, iv);

        cipher.init(Cipher.ENCRYPT_MODE, secretKey, parameterSpec);
        byte[] encryptedBytes = cipher.doFinal(strToEncrypt.getBytes(StandardCharsets.UTF_8));

        // Prepend IV to the encrypted bytes
        byte[] ivAndEncrypted = new byte[GCM_IV_SIZE + encryptedBytes.length];
        System.arraycopy(iv, 0, ivAndEncrypted, 0, GCM_IV_SIZE);
        System.arraycopy(encryptedBytes, 0, ivAndEncrypted, GCM_IV_SIZE, encryptedBytes.length);

        return Base64.getEncoder().encodeToString(ivAndEncrypted);
    }

    public String decrypt(String strToDecrypt) throws GeneralSecurityException {
        byte[] ivAndEncrypted = Base64.getDecoder().decode(strToDecrypt);

        // Extract IV and encrypted message
        byte[] iv = new byte[GCM_IV_SIZE];
        byte[] encryptedBytes = new byte[ivAndEncrypted.length - GCM_IV_SIZE];
        System.arraycopy(ivAndEncrypted, 0, iv, 0, GCM_IV_SIZE);
        System.arraycopy(ivAndEncrypted, GCM_IV_SIZE, encryptedBytes, 0, encryptedBytes.length);

        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        GCMParameterSpec parameterSpec = new GCMParameterSpec(GCM_TAG_LENGTH, iv);

        cipher.init(Cipher.DECRYPT_MODE, secretKey, parameterSpec);
        byte[] decryptedBytes = cipher.doFinal(encryptedBytes);

        return new String(decryptedBytes, StandardCharsets.UTF_8);
    }
}
