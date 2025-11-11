import models.Pricing;
import models.PricingScheme;
import models.SeatIdentifier;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Unit tests for {@link Pricing}.
 * Verifies:
 * - Price calculation for seats based on category
 * - Updating and retrieving pricing schemes per show
 * Tests both default pricing and custom PricingScheme application.
 *
 * @author Ish Balaji
 * @version Nov 10 2025
 */
class PricingTest {

    private Pricing pricing;

    @BeforeEach
    void setUp() {
        pricing = new Pricing();
    }

    @Test
    void testCalculateTotalPriceWithNoSeats() {
        List<SeatIdentifier> seats = new ArrayList<>();
        assertEquals(0.0, pricing.calculateTotalPrice(1, seats), "Total price should be 0 for empty seat list");
    }

    @Test
    void testCalculateTotalPriceWithDefaultPrices() {
        List<SeatIdentifier> seats = new ArrayList<>();
        seats.add(new SeatIdentifier("A1", "STANDARD"));
        seats.add(new SeatIdentifier("A2", "PREMIUM"));
        double total = pricing.calculateTotalPrice(1, seats);

        // Default prices: STANDARD=10, PREMIUM=15 (applies in code)
        assertEquals(25.0, total, "Total price should be sum of individual seat prices");
    }

    @Test
    void testUpdateAndGetPricingScheme() {
        PricingScheme scheme = new PricingScheme();
        scheme.setCategoryPrice("STANDARD", BigDecimal.valueOf(20));
        pricing.updatePricingScheme(1, scheme);

        PricingScheme retrieved = pricing.getPricingScheme(1);
        assertNotNull(retrieved, "Retrieved scheme should not be null");
        assertEquals(BigDecimal.valueOf(20), retrieved.getPriceForCategory("STANDARD"));
    }
}