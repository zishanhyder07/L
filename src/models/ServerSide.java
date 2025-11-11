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

    private final Map<Integer, Show> shows = new HashMap<>(); //map storing thorugh integer IDs
    private int nextShowId = 1; //counter to create the unique IDs

    /**
     * Creates a new Show with the given name, date, and time.
     * Generates a new Event container for the show internally.
     * The seatingChartId parameter is currently unused.
     *
     * @param name           Name of the show/event
     * @param date           Date of the show
     * @param time           Time of the show
     * @param seatingChartId ID of the seating chart to use (not currently used)
     */
    @Override
    public void createShow(String name, LocalDate date, LocalTime time, int seatingChartId) {
        // Create a simple Event object for this show
        Event event = new Event(UUID.randomUUID(), name, "", date, date);

        // Create a Show with the event, date, and time
        Show show = new Show(event, date, time);

        // Generate a unique show ID and store it in the map
        int showId = nextShowId++;
        shows.put(showId, show);
    }

    /**
     * Assigns a seating chart to a show.
     *
     * @param showId ID of the show to assign the chart to
     * @param chart  SeatingChart object to associate with the show
     */
    @Override
    public void setSeatingArrangement(int showId, SeatingChart chart) {
        Show show = shows.get(showId);
        if (show != null) {
            show.setSeatingChart(chart); // Attach seating chart to the show
        }
    }

    /**
     * Locks out a section of seats for a specific show.
     * Updates seat statuses to "BOOKED" for all seats whose ID starts with sectionId.
     * Example: sectionId = "A" locks all seats in row A.
     *
     * @param showId    ID of the show
     * @param sectionId Section identifier to lock
     */
    @Override
    public void lockOutSection(int showId, String sectionId) {
        Show show = shows.get(showId);
        if (show == null || show.getSeatingChart() == null) return;

        SeatingChart chart = show.getSeatingChart();

        // Iterate over all seats and lock matching section
        for (int r = 0; r < chart.getRows(); r++) {
            for (int c = 0; c < chart.getCols(); c++) {
                Seat seat = chart.getSeat(r, c);
                if (seat != null && seat.getId().startsWith(sectionId)) {
                    seat.setStatus("BOOKED"); // mark seat as locked/booked
                }
            }
        }
    }

    /**
     * Sets variable pricing rules for a show.
     * Currently a placeholder; TODO: apply rules from the input map.
     *
     * @param showId ID of the show
     * @param rules  Map of pricing rules (category -> price or other)
     */
    @Override
    public void setVariablePricingRules(int showId, Map<String, Object> rules) {
        Show show = shows.get(showId);
        if (show != null) {
            PricingScheme scheme = new PricingScheme();
            // TODO: apply rules from map to scheme
            // show.setPricingScheme(scheme); // if Show had pricing support
        }
    }

    /**
     * Helper method to retrieve a Show object by its ID.
     *
     * @param showId ID of the show
     * @return the Show object, or null if not found
     */
    public Show getShow(int showId) {
        return shows.get(showId);
    }
}