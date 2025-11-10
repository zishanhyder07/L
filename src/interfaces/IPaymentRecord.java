package interfaces;

import java.math.*;
import java.time.*;
import java.util.*;

/**
 * IPaymentRecord Interface
 *
 * Represents a payment transaction linked to a reservation.
 * Tracks payment method, status, and amount.
 *
 * @author Charles C (chin134)
 *
 * @lab L21
 *
 * @date Nov 10 2025
 */

public interface IPaymentRecord {

    UUID getId();

    void setId(UUID id);

    UUID getReservationId();

    void setReservationId(UUID reservationId);

    BigDecimal getAmount();

    void setAmount(BigDecimal amount);

    String getMethod();

    void setMethod(String method);

    String getStatus();

    void setStatus(String status);

    Instant getPaidAt();

    void setPaidAt(Instant paidAt);
}
