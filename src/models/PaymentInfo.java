package models;

import interfaces.IPaymentInfo;
import java.math.BigDecimal;

/**
 * PaymentInfo
 *
 * Represents payment details for a transaction, including the amount and
 * the payment method used. Implements the IPaymentInfo interface.
 *
 * @author Ish Balaji
 * @version Nov 10 2025
 */

public class PaymentInfo implements IPaymentInfo {


    private BigDecimal amount; //payment amount
    private String paymentMethod; //payment method

    /**
     * Returns the amount of this payment.
     *
     * @return BigDecimal representing the payment amount
     */
    public BigDecimal getAmount() {
        return amount;
    }

    /**
     * Sets the amount for this payment.
     *
     * @param amount BigDecimal value to set
     */
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    /**
     * Returns the payment method.
     *
     * @return String representing the payment method
     */
    public String getPaymentMethod() {
        return paymentMethod;
    }

    /**
     * Sets the payment method for this transaction.
     *
     * @param method String representing the payment method
     */
    public void setPaymentMethod(String method) {
        this.paymentMethod = method;
    }
}