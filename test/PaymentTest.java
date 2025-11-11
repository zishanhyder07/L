import models.Payment;
import models.PaymentException;
import models.PaymentInfo;
import models.PaymentResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link Payment} class.
 * Tests cover:
 * - Validation checks (null info, negative amount, missing payment method)
 * - Payment processing success
 * - Payment processing failure (simulated randomness)
 *
 * @author Ish Balaji
 * @version Nov 10 2025
 */

class PaymentTest {

    private Payment payment;

    @BeforeEach
    void setUp() {
        // Initialize a fresh Payment instance before each test
        payment = new Payment();
    }

    @Test
    void testProcessPaymentWithNullInfo() {
        // Expect a PaymentException when passing null info
        Exception exception = assertThrows(PaymentException.class, () -> payment.processPayment(null));
        assertEquals("Payment info cannot be null", exception.getMessage());
    }

    @Test
    void testProcessPaymentWithInvalidAmount() {
        // PaymentInfo with negative amount should throw PaymentException
        PaymentInfo info = new PaymentInfo();
        info.setAmount(BigDecimal.valueOf(-5));
        info.setPaymentMethod("CARD");

        Exception exception = assertThrows(PaymentException.class, () -> payment.processPayment(info));
        assertEquals("Invalid payment amount", exception.getMessage());
    }

    @Test
    void testProcessPaymentWithMissingMethod() {
        // PaymentInfo with empty method should throw PaymentException
        PaymentInfo info = new PaymentInfo();
        info.setAmount(BigDecimal.valueOf(50));
        info.setPaymentMethod("");

        Exception exception = assertThrows(PaymentException.class, () -> payment.processPayment(info));
        assertEquals("Payment method is required", exception.getMessage());
    }

    @Test
    void testProcessPaymentSuccess() {
        // Attempt to process a valid payment
        PaymentInfo info = new PaymentInfo();
        info.setAmount(BigDecimal.valueOf(100));
        info.setPaymentMethod("CARD");

        PaymentResult result = null;
        boolean successOccurred = false;

        // Retry multiple times due to 90% random success
        for (int i = 0; i < 10; i++) {
            try {
                result = payment.processPayment(info);
                successOccurred = true;
                break;
            } catch (PaymentException e) {
                // ignored
            }
        }

        assertTrue(successOccurred, "Payment should succeed at least once in multiple attempts");
        assertNotNull(result);
        assertTrue(result.isSuccess());
        assertEquals("Payment successful", result.getMessage());
        assertNotNull(result.getTransactionId());
    }

    @Test
    void testProcessPaymentFailure() {
        // Ensure failure occurs at least once due to randomness
        PaymentInfo info = new PaymentInfo();
        info.setAmount(BigDecimal.valueOf(100));
        info.setPaymentMethod("CARD");

        boolean failureOccurred = false;
        for (int i = 0; i < 100; i++) {
            try {
                payment.processPayment(info);
            } catch (PaymentException e) {
                if ("Payment processing failed".equals(e.getMessage())) {
                    failureOccurred = true;
                    break;
                }
            }
        }

        assertTrue(failureOccurred, "Payment should fail at least once in multiple attempts");
    }
}