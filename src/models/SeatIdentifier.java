package models;

import interfaces.ISeatIdentifier;

/**
 * SeatIdentifier
 *
 * Represents a unique seat in a theater along with its category.
 * Implements the ISeatIdentifier interface.
 *
 * Example usage:
 * <pre>
 *     SeatIdentifier seat = new SeatIdentifier("A12", "STANDARD");
 *     String id = seat.getSeatId();       // "A12"
 *     String category = seat.getCategory(); // "STANDARD"

 * @author Ish Balaji
 * @version Nov 10 2025
 */
public class SeatIdentifier implements ISeatIdentifier {

    private String seatId; //unique seat identifier (number + letter, ex A12)
    private String category; //category of seat (eg. premium, standard)

    /**
     * Constructs a SeatIdentifier with the specified seat ID and category.
     *
     * @param seatId   unique seat identifier
     * @param category seat category
     */
    public SeatIdentifier(String seatId, String category) {
        this.seatId = seatId;
        this.category = category;
    }

    /**
     * Returns the seat ID.
     *
     * @return seat identifier string
     */
    public String getSeatId() {
        return seatId;
    }

    /**
     * Returns the category of the seat.
     *
     * @return seat category string
     */
    public String getCategory() {
        return category;
    }
}