package interfaces;

/**
 * Represents the identifying details of a seat,
 * including its unique seat ID and category.
 *
 * @author Ish Balaji
 *
 * @version November 10, 2025
 */

public interface ISeatIdentifier {

    /**
     * Gets the unique identifier for the seat (e.g., "A12").
     *
     * @return the seat ID
     */
    String getSeatId();

    /**
     * Gets the category of the seat (e.g., "VIP", "Balcony").
     *
     * @return the seat category
     */
    String getCategory();
}