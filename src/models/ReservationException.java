package models;

/**
 * Exception thrown when an error occurs during the reservation process.
 *
 * @author Ish Balajil
 *
 * @version November 10, 2025
 */

public class ReservationException extends Exception {
    public ReservationException(String message) {
        super(message);
    }
}