package com.footballmanager.util;

import org.mindrot.jbcrypt.BCrypt;

/**
 * Enterprise Password Hashing and Verification Utility using BCrypt.
 */
public class PasswordUtil {

    private static final int WORK_FACTOR = 10;

    /**
     * Hash a plain-text password using BCrypt with salt.
     */
    public static String hashPassword(String plainPassword) {
        if (plainPassword == null || plainPassword.isEmpty()) {
            throw new IllegalArgumentException("Password cannot be empty");
        }
        return BCrypt.hashpw(plainPassword, BCrypt.gensalt(WORK_FACTOR));
    }

    /**
     * Verify a plain-text password against a stored BCrypt hash.
     */
    public static boolean checkPassword(String plainPassword, String hashedPassword) {
        if (plainPassword == null || hashedPassword == null || hashedPassword.isEmpty()) {
            return false;
        }
        try {
            return BCrypt.checkpw(plainPassword, hashedPassword);
        } catch (Exception e) {
            return false;
        }
    }
}
