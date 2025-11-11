import models.User;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link models.User} class.
 * Ensures user creation, equality, and hash behavior function as expected.
 * @author Sneha Manjunath (manjun12)
 * @version 2025-11-09
 */

class UserTest {

    @Test
    void testUserCreation() {
        UUID id = UUID.randomUUID();
        User user = new User(id, "sneha", "hashedPass");

        assertEquals(id, user.getId());
        assertEquals("sneha", user.getUsername());
        assertEquals("hashedPass", user.getHashedPassword());
    }

    @Test
    void testUserEquality() {
        UUID id = UUID.randomUUID();
        User user1 = new User(id, "user1", "pass1");
        User user2 = new User(id, "user2", "pass2"); // same ID → equal

        assertEquals(user1, user2);
    }

    @Test
    void testUserNotEqual() {
        User user1 = new User(UUID.randomUUID(), "a", "x");
        User user2 = new User(UUID.randomUUID(), "b", "y");

        assertNotEquals(user1, user2);
    }
}

