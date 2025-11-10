package interfaces;

import models.*;

/**
 * Interface for simulating or processing payments.
 *
 * @author Zishan Hyder, L21
 * @version November 10, 2025
 */
public interface IPayment {

    /**
     * Processes a payment for a reservation.
     */
    PaymentResult processPayment(PaymentInfo info) throws PaymentException;

}
