package models;

import interfaces.IServerSide;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

/**
 * ServerSide - Administrative management functions
 *
 * Provides admin/server-side operations for managing the theater system such as:
 * - Creating shows
 * - Configuring seating arrangements
 * - Locking sections for special events
 * - Setting variable pricing rules
 *
 * @author Ish Balaji
 */

public class ServerSide implements IServerSide {

    private Events events; // Reference to Events service for show management
    private Pricing pricing; // Reference to Pricing service for price management

    /**
     * Constructor - requires Events and Pricing services
     * @param events The Events service instance
     * @param pricing The Pricing service instance
     */
    public ServerSide(Events events, Pricing pricing) {
        this.events = events;
        this.pricing = pricing;
    }

    /**
     * Creates a new show in the system
     * @param name Show name (e.g., "Hamilton")
     * @param date Date of the show
     * @param time Time of the show
     * @param seatingChartId ID of seating chart to use (currently not used)
     */
    @Override
    public void createShow(String name, LocalDate date, LocalTime time, int seatingChartId) {
        // Delegates to Events service to create the show
        // Note: seatingChartId parameter is currently ignored
        events.createShow(name, date, time, null);
    }

    /**
     * Sets the seating arrangement for a show
     * @param showId The show to configure
     * @param chart The seating chart to assign
     */
    @Override
    public void setSeatingArrangement(int showId, SeatingChart chart) {
        Show show = events.getShow(showId);
        if (show != null && chart != null) {
            // Associates the seating chart with this show's event
            // Note: This sets the Event's ID to the chart's ID (might need review)
            show.getEvent().setId(chart.getId());
        }
    }

    /**
     * Locks out a section for a specific show
     * Used for VIP events, reserved sections, maintenance, etc.
     * @param showId The show to lock the section for
     * @param sectionId The section identifier to lock
     */
    @Override
    public void lockOutSection(int showId, String sectionId) {
        // Delegates to Events service
        events.lockSection(showId, sectionId);
    }

    /**
     * Sets variable pricing rules for a show
     * Allows shows to have custom pricing (e.g., opening night costs more)
     * @param showId The show to set pricing for
     * @param rules Map of pricing rules (category -> price)
     */
    @Override
    public void setVariablePricingRules(int showId, Map<String, Object> rules) {
        // Validate input
        if (rules == null) {
            return;
        }

        // Create new pricing scheme and apply rules
        PricingScheme scheme = new PricingScheme();
        // TODO: Apply rules from the map to the scheme

        // Update the pricing for this show
        pricing.updatePricingScheme(showId, scheme);
    }
}