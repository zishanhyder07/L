import models.User;
import models.AuthToken;
import org.junit.jupiter.api.Test;
import services.UserService;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link services.UserService} class.
 * Validates user registration, login, and credential checking behavior.
 * @author Sneha Manjunath (manjun12)
 * @version 2025-11-09
 */

class UserServiceTest {

    @Test
    void testUserRegistration() {
        UserService service = new UserService();
        User user = service.register("sneha", "pass123");

        assertEquals("sneha", user.getUsername());
        assertNotNull(service.getUser(user.getId()));
    }

    @Test
    void testDuplicateRegistrationThrows() {
        UserService service = new UserService();
        service.register("sneha", "pass123");

        assertThrows(IllegalArgumentException.class, () ->
                service.register("sneha", "newpass"));
    }

    @Test
    void testSuccessfulLogin() {
        UserService service = new UserService();
        service.register("sneha", "pass123");

        AuthToken token = service.login("sneha", "pass123");

        assertTrue(service.validateToken(token.getToken()));
    }

    @Test
    void testLoginInvalidCredentials() {
        UserService service = new UserService();
        service.register("sneha", "pass123");

        assertThrows(IllegalArgumentException.class, () ->
                service.login("sneha", "wrongpass"));
    }

    @Test
    void testValidateExpiredToken() {
        UserService service = new UserService();
        service.register("sneha", "pass123");

        AuthToken token = service.login("sneha", "pass123");


        assertFalse(service.validateToken(token.getToken()));
    }
}

