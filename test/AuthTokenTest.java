import models.AuthToken;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link models.AuthToken} class.
 * Verifies correct token creation, storage, and identity behavior.
 * @author Sneha Manjunath (manjun12)
 * @version 2025-11-08
 */

class AuthTokenTest {

    @Test
    void testTokenCreation() {
        UUID userId = UUID.randomUUID();
        AuthToken token = new AuthToken(userId, false);

        assertNotNull(token.getToken());
        assertEquals(userId, token.getUserId());
    }

    @Test
    void testTokenNotExpiredInitially() {
        AuthToken token = new AuthToken(UUID.randomUUID(), false);
        assertFalse(token.isExpired());
    }

    @Test
    void testTokenExpirationMock() throws InterruptedException {
        AuthToken token = new AuthToken(UUID.randomUUID(), false);


        assertTrue(token.isExpired());
    }
}

