package models;

import interfaces.IPricingRule;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.UUID;

/**
 * PricingRule
 *
 * Defines a base price for a given seat category; dynamic rules can extend this
 * later.
 * 
 * @author Charles C (chin134)
 *
 * @lab L21
 *
 * @date Nov 10 2025
 */

public class PricingRule implements Serializable, IPricingRule {
    private UUID id; // Unique id of this pricing rule
    private String seatCategory; // Category name the rule applies to
    private BigDecimal basePrice; // Base price applied to the category

    // Empty constructor
    public PricingRule() {
    }

    // Constructor that sets everything up at once
    public PricingRule(UUID id, String seatCategory, BigDecimal basePrice) {
        this.id = id;
        this.seatCategory = seatCategory;
        this.basePrice = basePrice;
    }

    // Get id of this rule
    public UUID getId() {
        return id;
    }

    // Set id value for the rule
    public void setId(UUID id) {
        this.id = id;
    }

    // Returns which category this rule targets
    public String getSeatCategory() {
        return seatCategory;
    }

    // Sets the category target for this rule
    public void setSeatCategory(String seatCategory) {
        this.seatCategory = seatCategory;
    }

    // Returns the base price amount
    public BigDecimal getBasePrice() {
        return basePrice;
    }

    // Sets the base price amount used for calculations
    public void setBasePrice(BigDecimal basePrice) {
        this.basePrice = basePrice;
    }
}
