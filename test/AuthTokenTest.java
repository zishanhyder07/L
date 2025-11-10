package tests;

import models.AuthToken;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class AuthTokenTest {

    @Test
    void testTokenCreation() {
        UUID userId = UUID.randomUUID();
        AuthToken token = new AuthToken(userId);

        assertNotNull(token.getToken());
        assertEquals(userId, token.getUserId());
    }

    @Test
    void testTokenNotExpiredInitially() {
        AuthToken token = new AuthToken(UUID.randomUUID());
        assertFalse(token.isExpired());
    }

    @Test
    void testTokenExpirationMock() throws InterruptedException {
        AuthToken token = new AuthToken(UUID.randomUUID());

        // Simulate expiration logic: manually adjust expiry
        token.setExpiry(System.currentTimeMillis() - 1000); // expired

        assertTrue(token.isExpired());
    }
}

