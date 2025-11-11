package models;

import interfaces.IPaymentInfo;

import java.math.BigDecimal;

public class PaymentInfo implements IPaymentInfo {
    private BigDecimal amount;
    private String paymentMethod;

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String method) { this.paymentMethod = method; }
}