import org.junit.jupiter.api.Test;
import utils.PasswordUtils;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link utils.PasswordUtils}.
 * Ensures secure hashing and validation behavior.
 * @author Sneha Manjunath (manjun12)
 * @version 2025-11-08
 */

class PasswordUtilsTest {

    @Test
    void testHashNotPlainText() {
        String hash = PasswordUtils.hashPassword("test123");
        assertNotEquals("test123", hash);
    }

    @Test
    void testVerifyCorrectPassword() {
        String password = "password!";
        String hashed = PasswordUtils.hashPassword(password);

        assertTrue(PasswordUtils.verify(password, hashed));
    }

    @Test
    void testVerifyWrongPassword() {
        String hashed = PasswordUtils.hashPassword("secret");
        assertFalse(PasswordUtils.verify("wrong", hashed));
    }
}

