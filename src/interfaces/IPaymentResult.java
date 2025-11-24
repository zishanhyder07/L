package interfaces;

/**
 * Represents the result of a payment transaction, including
 * its success status, message, and transaction identifier.
 *
 * @author Ish Balaji
 *
 * @version November 10, 2025
 */


public interface IPaymentResult {

    /**
     * Indicates whether the payment was successful.
     *
     * @return true if the payment succeeded; false otherwise
     */
    boolean isSuccess();

    /**
     * Gets a message describing the payment result (e.g., success or error message).
     *
     * @return the payment result message
     */
    String getMessage();

    /**
     * Gets the unique transaction ID associated with this payment.
     *
     * @return the transaction ID
     */
    String getTransactionId();
}
