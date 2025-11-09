package interfaces;

import models.*;

/**
 * Interface for simulating or processing payments.
 */
public interface IPayment {

    /**
     * Processes a payment for a reservation.
     */
    PaymentResult processPayment(PaymentInfo info) throws PaymentException;

}
