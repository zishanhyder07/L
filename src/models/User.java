package models;

import interfaces.IUser;
import java.io.Serializable;
import java.util.UUID;

/**
 * Represents a user in the system.
 * Stores a unique ID, username, and hashed password.
 * Serializable to allow persistence to disk.
 * @author Sneha Manjunath (manjun12)
 * @version 2025-11-08
 */
public class User implements IUser, Serializable {

    // Unique identifier for each user
    private final UUID id;

    // Username chosen by the user
    private final String username;

    // Securely stored password hash (never store raw passwords)
    private final String hashedPassword;

    /**
     * Constructs a new User object.
     *
     * @param id unique UUID for the user
     * @param username chosen username
     * @param hashedPassword SHA-256 hash of the password
     */
    public User(UUID id, String username, String hashedPassword) {
        this.id = id;
        this.username = username;
        this.hashedPassword = hashedPassword;
    }

    /** @return unique user ID */
    public UUID getId() {
        return id;
    }

    /** @return username */
    public String getUsername() {
        return username;
    }

    /** @return stored hashed password */
    public String getHashedPassword() {
        return hashedPassword;
    }
}

