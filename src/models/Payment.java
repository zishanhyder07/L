package models;

import interfaces.IPayment;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.*;

/**
 * Payment - Processes payments for reservations
 *
 * Handles payment validation and processing.
 *
 * @author Ish Balaji
 *
 * @version November 10, 2025
 */

public class Payment implements IPayment {

    private List<PaymentRecord> records = new ArrayList<>(); // Stores all completed payment records

    /**
     * Processes a payment for a reservation
     * @param info Payment information (amount, method, etc.)
     * @return PaymentResult with success status and transaction ID
     * @throws PaymentException if payment fails or info is invalid
     */
    @Override
    public PaymentResult processPayment(PaymentInfo info) throws PaymentException {
        // Validation: Check if payment info exists
        if (info == null) {
            throw new PaymentException("Payment info cannot be null");
        }

        // Validation: Check if amount is valid (positive number)
        if (info.getAmount() == null || info.getAmount().doubleValue() <= 0) {
            throw new PaymentException("Invalid payment amount");
        }

        // Validation: Check if payment method is provided
        if (info.getPaymentMethod() == null || info.getPaymentMethod().isEmpty()) {
            throw new PaymentException("Payment method is required");
        }

        // Simulate payment processing with 90% success rate
        // In production: this would call Stripe/PayPal API
        boolean success = Math.random() > 0.1;

        if (success) {
            // Create a payment record to track this transaction
            PaymentRecord record = new PaymentRecord();
            record.setId(UUID.randomUUID()); // Unique transaction ID
            record.setAmount(info.getAmount());
            record.setPaidAt(Instant.from(LocalDateTime.now())); // Timestamp
            record.setStatus("COMPLETED");
            records.add(record);

            // Return success result with transaction ID
            return new PaymentResult(true, "Payment successful", record.getId().toString());
        } else {
            // Payment failed (simulated network error, declined card, etc.)
            throw new PaymentException("Payment processing failed");
        }
    }
}
