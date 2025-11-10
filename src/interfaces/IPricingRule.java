package interfaces;

import java.math.*;
import java.util.*;

/**
 * IPricingRule Interface
 *
 * Defines a pricing rule for a specific seat category (e.g., STANDARD,
 * PREMIUM).
 * Enables dynamic pricing lookups by seat category.
 *
 * @author Charles C (chin134)
 *
 * @lab L21
 *
 * @date Nov 10 2025
 */

public interface IPricingRule {

    UUID getId();

    void setId(UUID id);

    String getSeatCategory();

    void setSeatCategory(String seatCategory);

    BigDecimal getBasePrice();

    void setBasePrice(BigDecimal basePrice);
}
