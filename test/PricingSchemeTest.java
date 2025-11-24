import models.PricingScheme;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Unit tests for {@link PricingScheme}.
 * Verifies:
 * - Setting and retrieving prices for seat categories
 * - Default behavior when no price is set for a category
 *
 * @author Ish Balaji
 * @version Nov 10 2025
 */
class PricingSchemeTest {

    private PricingScheme scheme;

    @BeforeEach
    void setUp() {
        scheme = new PricingScheme();
    }

    @Test
    void testSetAndGetCategoryPrice() {
        scheme.setCategoryPrice("STANDARD", BigDecimal.valueOf(15.50));
        assertEquals(BigDecimal.valueOf(15.50), scheme.getPriceForCategory("STANDARD"),
                "Price for STANDARD category should match the value set");
    }

    @Test
    void testGetPriceForUnsetCategory() {
        assertNull(scheme.getPriceForCategory("PREMIUM"),
                "Price should be null for a category that hasn't been set");
    }
}