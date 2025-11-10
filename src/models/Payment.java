package models;

import interfaces.IPayment;
import java.time.LocalDateTime;
import java.util.*;

public class Payment implements IPayment {

    private List<PaymentRecord> records = new ArrayList<>();

    @Override
    public PaymentResult processPayment(PaymentInfo info) throws PaymentException {
        if (info == null) {
            throw new PaymentException("Payment info cannot be null");
        }

        if (info.getAmount() == null || info.getAmount().doubleValue() <= 0) {
            throw new PaymentException("Invalid payment amount");
        }

        if (info.getPaymentMethod() == null || info.getPaymentMethod().isEmpty()) {
            throw new PaymentException("Payment method is required");
        }

        // Simulate payment processing (90% success rate)
        boolean success = Math.random() > 0.1;

        if (success) {
            PaymentRecord record = new PaymentRecord();
            record.setId(UUID.randomUUID());
            record.setAmount(info.getAmount());
            record.setTimestamp(LocalDateTime.now());
            record.setStatus("COMPLETED");
            records.add(record);

            return new PaymentResult(true, "Payment successful", record.getId().toString());
        } else {
            throw new PaymentException("Payment processing failed");
        }
    }
}