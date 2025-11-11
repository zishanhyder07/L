import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import models.PaymentResult;

/**
 * Unit tests for the PaymentResult class.
 *
 * Verifies that payment result objects correctly store and return:
 * - success status
 * - message content
 * - transaction ID
 *
 * Ensures constructor and getters work as expected for various inputs.
 *
 * @author Sneha Manjunath (manjun12)
 * @version 2025-11-10
 */

public class PaymentResultTest {

    @Test
    public void testPaymentResultSuccess() {
        PaymentResult result = new PaymentResult(true, "Payment successful", "TXN12345");

        assertTrue(result.isSuccess());
        assertEquals("Payment successful", result.getMessage());
        assertEquals("TXN12345", result.getTransactionId());
    }

    @Test
    public void testPaymentResultFailure() {
        PaymentResult result = new PaymentResult(false, "Insufficient funds", "TXN54321");

        assertFalse(result.isSuccess());
        assertEquals("Insufficient funds", result.getMessage());
        assertEquals("TXN54321", result.getTransactionId());
    }

    @Test
    public void testPaymentResultEmptyMessage() {
        PaymentResult result = new PaymentResult(true, "", "TXN00001");

        assertTrue(result.isSuccess());
        assertEquals("", result.getMessage());
        assertEquals("TXN00001", result.getTransactionId());
    }

    @Test
    public void testPaymentResultNullMessage() {
        PaymentResult result = new PaymentResult(false, null, "TXN99999");

        assertFalse(result.isSuccess());
        assertNull(result.getMessage());
        assertEquals("TXN99999", result.getTransactionId());
    }
}

