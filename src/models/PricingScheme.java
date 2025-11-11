package models;

import interfaces.IPricingScheme;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class PricingScheme implements IPricingScheme {
    private Map<String, BigDecimal> categoryPrices = new HashMap<>();

    public void setCategoryPrice(String category, BigDecimal price) {
        categoryPrices.put(category, price);
    }

    public BigDecimal getPriceForCategory(String category) {
        return categoryPrices.get(category);
    }
}