package models;

import interfaces.IReservation;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;

/**
 * Reservation
 *
 * Represents a booking made by a user for a timeslot and specific seats.
 * 
 * @author Charles C (chin134)
 *
 * @lab L21
 *
 * @date Nov 10 2025
 */

public class Reservation implements Serializable, IReservation {

    private UUID id; // Each reservation gets its own unique ID
    private UUID userId; // Who made this reservation
    private UUID timeslotId; // Which showing/timeslot they booked
    private List<String> seatIds = new ArrayList<>(); // Which seats they grabbed
    private int partySize; // How many people are coming
    private BigDecimal priceTotal; // How much it cost
    private String status; // Like BOOKED or CANCELLED
    private Instant createdAt; // When they made the reservation

    // Empty constructor
    public Reservation() {
    }

    // Constructor that sets everything up at once
    public Reservation(UUID id, UUID userId, UUID timeslotId, List<String> seatIds, int partySize,
            BigDecimal priceTotal, String status, Instant createdAt) {
        this.id = id;
        this.userId = userId;
        this.timeslotId = timeslotId;
        if (seatIds != null) {
            this.seatIds = new ArrayList<>(seatIds);
        }
        this.partySize = partySize;
        this.priceTotal = priceTotal;
        this.status = status;
        this.createdAt = createdAt;
    }

    // Get reservation's ID
    public UUID getId() {
        return id;
    }

    // Set reservation's ID
    public void setId(UUID id) {
        this.id = id;
    }

    // Get user ID
    public UUID getUserId() {
        return userId;
    }

    // Set user ID
    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    // Get which timeslot this is for
    public UUID getTimeslotId() {
        return timeslotId;
    }

    // Set which timeslot this is for
    public void setTimeslotId(UUID timeslotId) {
        this.timeslotId = timeslotId;
    }

    // Get a copy of the seat IDs
    public List<String> getSeatIds() {
        List<String> copy = new ArrayList<>();
        copy.addAll(this.seatIds);
        return copy;
    }

    // Set which seats are in this reservation
    public void setSeatIds(List<String> seatIds) {
        if (seatIds == null) {
            this.seatIds = new ArrayList<>();
        } else {
            this.seatIds = new ArrayList<>(seatIds);
        }
    }

    // Get party size
    public int getPartySize() {
        return partySize;
    }

    // Set party size
    public void setPartySize(int partySize) {
        this.partySize = partySize;
    }

    // Get total price
    public BigDecimal getPriceTotal() {
        return priceTotal;
    }

    // Set total price
    public void setPriceTotal(BigDecimal priceTotal) {
        this.priceTotal = priceTotal;
    }

    // Get current status
    public String getStatus() {
        return status;
    }

    // Set status
    public void setStatus(String status) {
        this.status = status;
    }

    // Get when this was created
    public Instant getCreatedAt() {
        return createdAt;
    }

    // Set when this was created
    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
