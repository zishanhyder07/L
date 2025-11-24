package models;

import interfaces.IPricing;
import java.util.*;

/**
 * Pricing - Calculates ticket prices based on seat categories
 *
 * Handles pricing logic for different seat types and custom pricing schemes
 * per show. Supports variable pricing where different shows can have
 * different prices for the same seat categories.
 *
 * @author Ish Balaji
 *
 * @version November 10, 2025
 */

public class Pricing implements IPricing {

    // Store pricing schemes per show
    // Maps show ID to custom pricing scheme for that show
    private Map<Integer, PricingScheme> schemes = new HashMap<>();

    /**
     * Calculates the total price for a set of seats at a show
     * @param showId The show's unique identifier
     * @param seats List of seats being purchased
     * @return Total price in dollars (0.0 if no seats)
     */
    public double calculateTotalPrice(int showId, List<SeatIdentifier> seats) {
        // Handle empty/null input
        if (seats == null || seats.isEmpty()) {
            return 0.0;
        }

        // Get custom pricing scheme for this show (if it exists)
        PricingScheme scheme = schemes.get(showId);
        double total = 0.0;

        // Calculate price for each seat
        for (SeatIdentifier seat : seats) {
            // Default base price
            double price = 10.0;

            // Apply pricing based on seat category
            if (scheme != null) {
                String category = seat.getCategory();
                if ("PREMIUM".equals(category)) {
                    price = 15.0; // Premium seats cost more
                } else if ("BALCONY".equals(category)) {
                    price = 12.0; // Balcony middle price
                } else if ("ACCESSIBLE".equals(category)) {
                    price = 10.0; // Accessible seats standard price
                } else {
                    price = 10.0; // STANDARD seats
                }
            }

            total += price;
        }

        return total;
    }

    /**
     * Updates the pricing scheme for a specific show
     * Allows setting custom prices per show (e.g., premium shows cost more)
     * @param showId The show to update pricing for
     * @param scheme The new pricing scheme
     */
    @Override
    public void updatePricingScheme(int showId, PricingScheme scheme) {
        if (scheme != null) {
            schemes.put(Integer.valueOf(showId), scheme);
        }
    }

    /**
     * Retrieves the current pricing scheme for a show
     * @param showId The show's unique identifier
     * @return The pricing scheme, or null if using default prices
     */
    @Override
    public PricingScheme getPricingScheme(int showId) {
        return schemes.get(showId);
    }
}