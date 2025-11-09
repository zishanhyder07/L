package models;

import java.time.LocalDateTime;
import java.util.UUID;

public class AuthToken {
    private final String token;
    private final UUID userId;
    private final LocalDateTime expiresAt;

    public AuthToken(UUID userId) {
        this.userId = userId;
        this.token = UUID.randomUUID().toString();
        this.expiresAt = LocalDateTime.now().plusHours(3);
    }

    public String getToken() { return token; }
    public UUID getUserId() { return userId; }
    public boolean isExpired() { return LocalDateTime.now().isAfter(expiresAt); }
}
