package models;

/**
 * Exception thrown to indicate an error occurred during a payment operation.
 *
 * @author Ish Balajil
 *
 * @version November 10, 2025
 */

public class PaymentException extends Exception {
    public PaymentException(String message) {
        super(message);
    }
}
