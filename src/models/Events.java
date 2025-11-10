package models;

import interfaces.IEvents;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Events - Manages shows, seating charts, and operational hours
 *
 * This class is responsible for:
 * - Creating and storing shows (events with specific dates/times)
 * - Managing seating chart assignments for each show
 * - Setting theater hours of operation
 * - Locking out sections for special events
 *
 * @author Ish Balaji
 */

public class Events implements IEvents {

    private Map<Integer, Show> shows = new HashMap<>(); // Maps show ID to Show object, stores all shows in the system
    private Map<Integer, SeatingChart> charts = new HashMap<>();  // Maps show ID to its seating chart, each show can have different seating
    private Map<Integer, Set<String>> lockedSections = new HashMap<>(); // Maps show ID to set of locked section names (for VIP/special events)
    private LocalTime openTime = LocalTime.of(9, 0); // Theater operating hours - default 9 AM to 10 PM
    private LocalTime closeTime = LocalTime.of(22, 0); // Theater operating hours - default 9 AM to 10 PM
    private int nextShowId = 1; // Auto-incrementing ID for new shows


    /**
     * Lists all shows within a date range
     * @param from Start date (inclusive)
     * @param to End date (inclusive)
     * @return List of shows in the date range, empty list if dates are null
     */
    @Override
    public List<Show> listShows(LocalDate from, LocalDate to) {
        // Validate inputs
        if (from == null || to == null) {
            return new ArrayList<>();
        }

        // Filter shows by date range using streams
        return shows.values().stream()
                .filter(show -> !show.getDate().isBefore(from) && !show.getDate().isAfter(to))
                .collect(Collectors.toList());
    }

    /**
     * Retrieves a specific show by ID
     * @param showID The unique identifier for the show
     * @return The Show object, or null if not found
     */
    @Override
    public Show getShow(int showID) {
        return shows.get(Optional.of(showID));
    }

    /**
     * Gets the seating chart for a specific show
     * @param showID The show's unique identifier
     * @return The SeatingChart for this show, or null if not found
     */
    @Override
    public SeatingChart getSeatingChart(int showID) {
        return charts.get(Optional.of(showID));
    }

    /**
     * Sets the theater's hours of operation
     * @param open Opening time (e.g., 9:00 AM)
     * @param close Closing time (e.g., 10:00 PM)
     */
    @Override
    public void setHoursOfOperation(LocalTime open, LocalTime close) {
        // Validate: both times must exist and open must be before close
        if (open != null && close != null && open.isBefore(close)) {
            this.openTime = open;
            this.closeTime = close;
        }
    }

    /**
     * Locks a section for a specific show (e.g., VIP area, reserved for group)
     * @param showId The show to lock the section for
     * @param sectionName Name of the section to lock (e.g., "Row A", "Balcony Left")
     */
    @Override
    public void lockSection(int showId, String sectionName) {
        // If no set exists for this show, create one, then add the section name
        lockedSections.computeIfAbsent(Integer.valueOf(showId), k -> new HashSet<>()).add(sectionName);
    }

    /**
     * Helper method to create a new show
     * @param name Name of the show (e.g., "Hamilton", "The Lion King")
     * @param date Date of the show
     * @param time Time of the show
     * @param chart Seating chart to use (can be null)
     * @return The new show's ID
     */
    public int createShow(String name, LocalDate date, LocalTime time, SeatingChart chart) {
        // Generate new unique ID
        int id = nextShowId++;

        // Create an Event object (the underlying data model)
        Event event = new Event();
        event.setId(UUID.randomUUID());
        event.setName(name);
        event.setStartDate(date);
        event.setEndDate(date); // Single-day event

        // Wrap the Event in a Show (Show is a wrapper around Event)
        Show show = new Show(event);

        // Store the show and its seating chart
        shows.put(Integer.valueOf(id), show);
        if (chart != null) {
            charts.put(Integer.valueOf(id), chart);
        }
        return id;
    }
}