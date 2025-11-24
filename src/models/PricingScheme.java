package models;

import interfaces.IPricingScheme;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * PricingScheme
 *
 * Represents a pricing structure for different seat categories within a show.
 * Allows setting and retrieving prices per category.
 * Implements the IPricingScheme interface.
 *
 * @author Ish Balaji
 *
 * @version Nov 10 2025
 */

public class PricingScheme implements IPricingScheme {

    //mapping seat categories to their corresponding prices
    private Map<String, BigDecimal> categoryPrices = new HashMap<>();

    /**
     * Sets the price for a specific seat category.
     *
     * @param category the category name (e.g., "STANDARD", "PREMIUM")
     * @param price    price for the category
     */
    public void setCategoryPrice(String category, BigDecimal price) {
        categoryPrices.put(category, price);
    }

    /**
     * Retrieves the price for a specific seat category.
     *
     * @param category the category name
     * @return the price as BigDecimal, or null if the category has no price set
     */
    public BigDecimal getPriceForCategory(String category) {
        return categoryPrices.get(category);
    }
}