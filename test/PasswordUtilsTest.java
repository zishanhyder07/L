package tests;

import org.junit.jupiter.api.Test;
import utils.PasswordUtils;

import static org.junit.jupiter.api.Assertions.*;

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

