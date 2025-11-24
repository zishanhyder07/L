package models;

/**
 * Exception thrown when an operation is attempted without proper authorization.
 *
 * @author Ish Balajil
 *
 * @version November 10, 2025
 */

public class AuthorizedException extends Exception {
    public AuthorizedException(String message) {
        super(message);
    }
}