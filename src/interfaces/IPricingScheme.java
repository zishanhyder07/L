package interfaces;

import java.math.BigDecimal;

/**
 * Defines a pricing scheme where each category has an associated price.
 * Useful for tiered or category-based pricing models (e.g., seat classes).
 *
 * @author Ish Balaji
 *
 * @version November 10, 2025
 */


public interface IPricingScheme {

    /**
     * Sets the price for a specific category.
     *
     * @param category the category name (e.g., "VIP", "Standard")
     * @param price the price associated with the category
     */
    void setCategoryPrice(String category, BigDecimal price);

    /**
     * Retrieves the price for a given category.
     *
     * @param category the category name (e.g., "VIP", "Standard")
     * @return the price for the category, or null if not defined
     */
    BigDecimal getPriceForCategory(String category);
}