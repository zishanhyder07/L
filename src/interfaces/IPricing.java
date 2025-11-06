package interfaces;

public interface IPricing {
    double calculateTotalPrice(int showId, List<SeatIdentifier> seats);

    void updatePricingScheme(int showId, PricingScheme scheme);

    PricingScheme getPricingScheme(int showId);





}
