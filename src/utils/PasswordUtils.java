package utils;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

/**
 * Utility class for hashing and verifying passwords securely.
 * Uses SHA-256 hashing and Base64 encoding.
 * @author Sneha Manjunath (manjun12)
 * @version 2025-11-08
 */
public class PasswordUtils {

    /**
     * Hashes a plain-text password using SHA-256.
     *
     * @param password the raw password entered by the user
     * @return a Base64-encoded SHA-256 hash of the password
     */
    public static String hashPassword(String password) {
        try {
            // Create SHA-256 message digest instance
            MessageDigest md = MessageDigest.getInstance("SHA-256");

            // Compute hash of the password bytes
            byte[] hashed = md.digest(password.getBytes());

            // Encode hash bytes to Base64 string for storage
            return Base64.getEncoder().encodeToString(hashed);

        } catch (NoSuchAlgorithmException e) {
            // Should never happen — SHA-256 always exists in JVM
            throw new RuntimeException("Password hashing error", e);
        }
    }

    /**
     * Verifies a login attempt by comparing a raw password
     * to the stored hashed password.
     *
     * @param password raw password entered during login
     * @param hashedPassword stored password hash
     * @return true if password is correct, false otherwise
     */
    public static boolean verify(String password, String hashedPassword) {
        return hashPassword(password).equals(hashedPassword);
    }
}
