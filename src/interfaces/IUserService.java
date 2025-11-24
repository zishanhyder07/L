package interfaces;
import models.*;

import javax.naming.AuthenticationException;

/**
 * Interface defining user account operations such as registration, login, and account management.
 *
 * @author Zishan Hyder
 *
 * @version November 20, 2025
 */
public interface IUserService {

    /**
     * Registers a new user in the system.
     *
     * @param username the desired username
     * @param password the chosen password (plain text, will be hashed server-side)
     * @return a unique user ID or user object
     *
     */

    User register(String username, String password);

    /**
     * Attempts to log a user in with given credentials.
     *
     * @param username the username
     * @param password the password
     * @return an authentication token if successful
     * @throws AuthenticationException if the credentials are invalid
     */

    AuthToken login(String username, String password) throws AuthenticationException;

    /**
     * Deletes a user account permanently.
     *
     * @param userID the user's ID
     */

    void deleteAccount(int userID);

    /**
     * Retrieves user details by ID.
     *
     * @param userID the user’s ID
     * @return the user object, or null if not found
     */

    User getUser(int userID);
}
