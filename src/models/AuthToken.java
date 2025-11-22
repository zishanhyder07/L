package models;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Represents a temporary authentication token issued after login.
 * Used to maintain session state for a user.
 * @author Sneha Manjunath (manjun12)
 * @version 2025-11-08
 */
public class AuthToken {

    // Random token string (acts like a session secret)
    private final String token;

    // ID of the user associated with this token
    private final UUID userId;

    // Token expiration timestamp (3-hour validity)
    private final LocalDateTime expiresAt;

    // Checks for Admin Authorisation, in invoking ServerSide methods.  
    private final boolean isAdmin; 

    /**
     * Creates a token for a specific user.
     * Tokens expire after 3 hours for security.
     *
     * @param userId ID of user logging in
     */
    public AuthToken(UUID userId, boolean isAdmin) {
        this.userId = userId;
        this.token = UUID.randomUUID().toString();
        this.expiresAt = LocalDateTime.now().plusHours(3);
        this.isAdmin = isAdmin;
    }

    /** @return token string */
    public String getToken() { return token; }

    /** @return associated user ID */
    public UUID getUserId() { return userId; }

    /** @return true if this token belongs to an admin user */
    public boolean isAdmin() { return isAdmin; }

    /**
     * Checks if the token has expired.
     *
     * @return true if token is expired, false otherwise
     */
    public boolean isExpired() {
        return LocalDateTime.now().isAfter(expiresAt);
    }
}
