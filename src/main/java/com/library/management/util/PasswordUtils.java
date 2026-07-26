package com.library.management.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Minimal SHA-256 password hashing helper.
 * <p>
 * NOTE: In a production system this should be replaced with a salted,
 * adaptive hashing algorithm such as BCrypt (e.g. via Spring Security Crypto).
 * SHA-256 is used here to avoid pulling in the full Spring Security stack,
 * which was intentionally kept out of scope for this PetClinic-derived project.
 */
public final class PasswordUtils {

    private PasswordUtils() {
    }

    public static String hash(String rawPassword) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(rawPassword.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 algorithm not available", e);
        }
    }

    public static boolean matches(String rawPassword, String hashedPassword) {
        return hash(rawPassword).equals(hashedPassword);
    }
}
