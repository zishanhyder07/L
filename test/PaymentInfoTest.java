import models.PaymentInfo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Unit tests for {@link PaymentInfo}.
 * Tests verify:
 * - Getters and setters for amount and payment method
 * - Default values for a newly created instance
 *
 * @author Ish Balaji
 * @version Nov 10 2025
 */
class PaymentInfoTest {

    private PaymentInfo paymentInfo;

    @BeforeEach
    void setUp() {
        paymentInfo = new PaymentInfo();
    }

    @Test
    void testSetAndGetAmount() {
        BigDecimal amount = new BigDecimal("50.75");
        paymentInfo.setAmount(amount);
        assertEquals(amount, paymentInfo.getAmount(), "The amount should match the value set");
    }

    @Test
    void testSetAndGetPaymentMethod() {
        String method = "CREDIT_CARD";
        paymentInfo.setPaymentMethod(method);
        assertEquals(method, paymentInfo.getPaymentMethod(), "The payment method should match the value set");
    }

    @Test
    void testDefaultValues() {
        // Newly constructed PaymentInfo should have null values
        assertNull(paymentInfo.getAmount(), "Amount should be null by default");
        assertNull(paymentInfo.getPaymentMethod(), "Payment method should be null by default");
    }
}