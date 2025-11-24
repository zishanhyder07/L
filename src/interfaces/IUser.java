package interfaces;

import java.util.UUID;

/**
 * IUser Interface
 *
 * Defines the contract for user objects in the system.
 * Provides access to user identity and authentication information.
 *
 * @author Charles C (chin134), L21
 *
 * @version Nov 24 2025
 */

public interface IUser {

    // Returns the unique identifier for this user
    UUID getId();

    // Returns the username
    String getUsername();

    // Returns the hashed password
    String getHashedPassword();
}
