package models;

import interfaces.IPricing;
import java.util.*;

public class Pricing implements IPricing {

    // Store pricing schemes per show
    private Map<Integer, PricingScheme> schemes = new HashMap<>();

    @Override
    public double calculateTotalPrice(int showId, List<SeatIdentifier> seats) {
        if (seats == null || seats.isEmpty()) {
            return 0.0;
        }

        PricingScheme scheme = schemes.get(showId);
        double total = 0.0;

        for (SeatIdentifier seat : seats) {
            // Default prices if no scheme exists
            double price = 10.0; // default

            if (scheme != null) {
                String category = seat.getCategory();
                if ("PREMIUM".equals(category)) {
                    price = 15.0;
                } else if ("BALCONY".equals(category)) {
                    price = 12.0;
                } else if ("ACCESSIBLE".equals(category)) {
                    price = 10.0;
                } else {
                    price = 10.0; // STANDARD
                }
            }

            total += price;
        }

        return total;
    }

    @Override
    public void updatePricingScheme(int showId, PricingScheme scheme) {
        if (scheme != null) {
            schemes.put(showId, scheme);
        }
    }

    @Override
    public PricingScheme getPricingScheme(int showId) {
        return schemes.get(showId);
    }
}