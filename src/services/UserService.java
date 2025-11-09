package services;

import interfaces.IUserService;
import models.User;
import models.AuthToken;
import utils.PasswordUtils;

import java.util.*;

public class UserService implements IUserService {

    private final Map<String, User> usersByUsername = new HashMap<>();
    private final Map<UUID, User> usersById = new HashMap<>();
    private final Map<String, AuthToken> activeTokens = new HashMap<>();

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

    @Override
    public AuthToken login(String username, String password) {
        if (!usersByUsername.containsKey(username)) {
            throw new IllegalArgumentException("Invalid username or password.");
        }

        User user = usersByUsername.get(username);
        if (!PasswordUtils.verify(password, user.getHashedPassword())) {
            throw new IllegalArgumentException("Invalid username or password.");
        }

        AuthToken token = new AuthToken(user.getId());
        activeTokens.put(token.getToken(), token);

        return token;
    }

    @Override
    public void deleteAccount(int userId) {
        throw new UnsupportedOperationException("Expected UUID, not int.");
    }

    @Override
    public User getUser(int userId) {
        throw new UnsupportedOperationException("Expected UUID, not int.");
    }

    // Correct helpers for your role
    public User getUser(UUID id) {
        return usersById.get(id);
    }

    public boolean validateToken(String token) {
        return activeTokens.containsKey(token) && !activeTokens.get(token).isExpired();
    }
}
