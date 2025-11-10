package models;

import interfaces.IServerSide;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

public class ServerSide implements IServerSide {

    private Events events;
    private Pricing pricing;

    public ServerSide(Events events, Pricing pricing) {
        this.events = events;
        this.pricing = pricing;
    }

    @Override
    public void createShow(String name, LocalDate date, LocalTime time, int seatingChartId) {
        // Create show through Events
        events.createShow(name, date, time, null);
    }

    @Override
    public void setSeatingArrangement(int showId, SeatingChart chart) {
        Show show = events.getShow(showId);
        if (show != null && chart != null) {
            show.getEvent().setSeatingChartId(chart.getId());
        }
    }

    @Override
    public void lockOutSection(int showId, String sectionId) {
        events.lockSection(showId, sectionId);
    }

    @Override
    public void setVariablePricingRules(int showId, Map<String, Object> rules) {
        if (rules == null) {
            return;
        }

        PricingScheme scheme = new PricingScheme();
        pricing.updatePricingScheme(showId, scheme);
    }
}
