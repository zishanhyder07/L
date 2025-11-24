package services;

import interfaces.IUserService;
import models.User;
import models.AuthToken;
import utils.PasswordUtils;

import java.util.*;

/**
 * Handles all user-related operations such as
 * registration, login, and session token management.
 *
 * Acts as the authentication subsystem for the project.
 * @author Sneha Manjunath (manjun12)
 * @version 2025-11-08
 */
public class UserService implements IUserService {

    // Lookup table: username → User
    private final Map<String, User> usersByUsername = new HashMap<>();

    // Lookup table: user ID → User
    private final Map<UUID, User> usersById = new HashMap<>();

    // Active login sessions: token → AuthToken
    private final Map<String, AuthToken> activeTokens = new HashMap<>();

    /**
     * Registers a new user with a username and password.
     *
     * @param username desired username
     * @param password raw password input
     * @return created User object
     */
    @Override
    public User register(String username, String password) {
        if (usersByUsername.containsKey(username)) {
            throw new IllegalArgumentException("Username already exists.");
        }

        UUID id = UUID.randomUUID();
        String hashed = PasswordUtils.hashPassword(password);

        User user = new User(id, username, hashed);

        usersById.put(id, user);
        usersByUsername.put(username, user);

        return user;
    }

    /**
     * Logs in a user by validating credentials.
     *
     * @param username user input username
     * @param password raw password input
     * @return an authentication token for session
     */
    @Override
    public AuthToken login(String username, String password) {
        if (!usersByUsername.containsKey(username)) {
            throw new IllegalArgumentException("Invalid username or password.");
        }

        User user = usersByUsername.get(username);

        // Verify password hash
        if (!PasswordUtils.verify(password, user.getHashedPassword())) {
            throw new IllegalArgumentException("Invalid username or password.");
        }

        // Issue session token
        AuthToken token = new AuthToken(user.getId(), false);
        activeTokens.put(token.getToken(), token);

        return token;
    }

    // Original interface uses int — unsupported since we use UUID
    @Override
    public void deleteAccount(int userId) {
        throw new UnsupportedOperationException("deleteAccount(int) not supported. Expected UUID.");
    }

    @Override
    public User getUser(int userId) {
        throw new UnsupportedOperationException("getUser(int) not supported. Expected UUID.");
    }

    /** Retrieves a user by UUID */
    public User getUser(UUID id) {
        return usersById.get(id);
    }

    /**
     * Validates that a session token exists and is not expired.
     *
     * @param token session token
     * @return true if token is valid and active
     */
    public boolean validateToken(String token) {
        if (!activeTokens.containsKey(token)) return false;
        return !activeTokens.get(token).isExpired();
    }
}

