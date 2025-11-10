package models;

public class AuthorizedException extends Exception {
    public AuthorizedException(String message) {
        super(message);
    }
}