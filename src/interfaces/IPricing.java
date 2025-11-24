package interfaces;

import models.PricingScheme;
import models.SeatIdentifier;
import java.util.List;

/**
 * Interface for computing prices and managing variable pricing schemes.
 *
 * @author zishanhyder
 *
 * @version November 10, 2025
 */
public interface IPricing {

    /**
     * Computes total price for a set of seats at a given show.
     */
    double calculateTotalPrice(int showId, List<SeatIdentifier> seats);

    /**
     * Updates the pricing scheme for a show.
     */
    void updatePricingScheme(int showId, PricingScheme scheme);

    /**
     * Retrieves the current pricing scheme for a show.
     */
    PricingScheme getPricingScheme(int showId);

}
