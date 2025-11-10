package models;

import interfaces.IPaymentRecord;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

/**
 * PaymentRecord
 *
 * Records a payment related to a reservation without external gateway details.
 * 
 * @author Charles C (chin134)
 *
 * @lab L21
 *
 * @date Nov 10 2025
 */

public class PaymentRecord implements Serializable, IPaymentRecord {
    private UUID id; // Unique id for the payment record
    private UUID reservationId; // Links the payment to a reservation
    private BigDecimal amount; // Amount that was charged or refunded
    private String method; // Placeholder payment method label
    private String status; // Indicates PAID or REFUNDED
    private Instant paidAt; // When the payment was processed

    // Empty constructor
    public PaymentRecord() {
    }

    // Constructor that sets everything up at once
    public PaymentRecord(UUID id, UUID reservationId, BigDecimal amount, String method, String status, Instant paidAt) {
        this.id = id;
        this.reservationId = reservationId;
        this.amount = amount;
        this.method = method;
        this.status = status;
        this.paidAt = paidAt;
    }

    // Returns the payment record id
    public UUID getId() {
        return id;
    }

    // Sets the payment record id value
    public void setId(UUID id) {
        this.id = id;
    }

    // Returns the reservation id linked to this payment
    public UUID getReservationId() {
        return reservationId;
    }

    // Sets the reservation id associated here
    public void setReservationId(UUID reservationId) {
        this.reservationId = reservationId;
    }

    // Returns the amount involved in the transaction
    public BigDecimal getAmount() {
        return amount;
    }

    // Sets the amount for the transaction
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    // Returns a label for the payment method used
    public String getMethod() {
        return method;
    }

    // Sets a string label describing the method
    public void setMethod(String method) {
        this.method = method;
    }

    // Returns the current status of the payment
    public String getStatus() {
        return status;
    }

    // Sets the status like PAID or REFUNDED
    public void setStatus(String status) {
        this.status = status;
    }

    // Returns when the payment happened
    public Instant getPaidAt() {
        return paidAt;
    }

    // Sets the instant of the payment
    public void setPaidAt(Instant paidAt) {
        this.paidAt = paidAt;
    }
}
