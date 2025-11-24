package interfaces;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * IReservation Interface
 *
 * Represents a booking record with seats, pricing, and status tracking.
 * Provides defensive access to reservation details.
 *
 * @author Charles C (chin134), L21
 *
 *
 * @version Nov 10 2025
 */

public interface IReservation {

    UUID getId();

    void setId(UUID id);

    UUID getUserId();

    void setUserId(UUID userId);

    UUID getTimeslotId();

    void setTimeslotId(UUID timeslotId);

    List<String> getSeatIds();

    void setSeatIds(List<String> seatIds);

    int getPartySize();

    void setPartySize(int partySize);

    BigDecimal getPriceTotal();

    void setPriceTotal(BigDecimal priceTotal);

    String getStatus();

    void setStatus(String status);

    Instant getCreatedAt();

    void setCreatedAt(Instant createdAt);
}
