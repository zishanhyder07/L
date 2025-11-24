package interfaces;

import java.math.BigDecimal;

/**
 * Represents basic information about a payment, including
 * the amount and the method used to process it.
 *
 * @author Ish Balaji
 *
 * @version November 10, 2025
 */
public interface IPaymentInfo {

    /**
     * Gets the payment amount.
     *
     * @return the amount to be paid
     */
    BigDecimal getAmount();

    /**
     * Sets the payment amount.
     *
     * @param amount the amount to set
     */
    void setAmount(BigDecimal amount);

    /**
     * Gets the payment method (e.g., "Credit Card", "PayPal", etc.).
     *
     * @return the payment method
     */
    String getPaymentMethod();

    /**
     * Sets the payment method (e.g., "Credit Card", "PayPal", etc.).
     *
     * @param paymentMethod the payment method to set
     */
    void setPaymentMethod(String paymentMethod);
}