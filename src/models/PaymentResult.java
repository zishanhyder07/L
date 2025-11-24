package models;

import interfaces.IPaymentResult;

/**
 * PaymentResult
 *
 * Represents the outcome of a payment transaction.
 * Contains information about whether the payment was successful,
 * an optional message (e.g., error or confirmation), and a transaction ID.
 * Implements the IPaymentResult interface.
 *
 * @author Ish Balaji
 *
 * @version November 10, 2025
 */

public class PaymentResult implements IPaymentResult {

    private boolean success; //indicates if the payment was successful
    private String message; //provides details about the payment
    private String transactionId; //indentifier for transaction for returns and refunds

    /**
     * Constructs a PaymentResult with the given success flag, message, and transaction ID.
     *
     * @param success       true if payment was successful, false otherwise
     * @param message       additional information about the payment
     * @param transactionId unique transaction identifier
     */
    public PaymentResult(boolean success, String message, String transactionId) {
        this.success = success;
        this.message = message;
        this.transactionId = transactionId;
    }

    /**
     * Returns whether the payment was successful.
     *
     * @return true if payment succeeded, false otherwise
     */
    public boolean isSuccess() {
        return success;
    }

    /**
     * Returns the message associated with the payment result.
     *
     * @return message describing the payment outcome
     */
    public String getMessage() {
        return message;
    }

    /**
     * Returns the transaction ID of the payment.
     *
     * @return transaction identifier
     */
    public String getTransactionId() {
        return transactionId;
    }
}