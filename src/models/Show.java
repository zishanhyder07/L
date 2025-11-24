package models;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

/**
 * Show
 *
 * Represents a single occurrence of an Event on a specific date and time.
 *
 * @author Ish Balaji
 *
 * @version November 10, 2025
 *
 */

 public class Show {
     private final Event event; //parent event for the show
     private final LocalDate showDate; //date that this show occurs
     private final LocalTime showTime;  //time that this show occurs
     private final UUID showId; //the uniqye identifier/ID for this Show instance
     private SeatingChart seatingChart; //seating chart specific to the show

    /**
     * Constructs a new Show for a given Event, date, and time.
     * Generates a unique show ID automatically.
     *
     * @param event the Event this show belongs to
     * @param showDate the date of the show
     * @param showTime the time of the show
     */
    public Show(Event event, LocalDate showDate, LocalTime showTime) {
        this.event = event;
        this.showDate = showDate;
        this.showTime = showTime;
        this.showId = UUID.randomUUID(); // Unique ID per show instance
    }

    /**
     * Returns the unique ID of this show.
     *
     * @return UUID of the show
     */
    public UUID getShowId() {
        return showId;
    }

    /**
     * Returns the Event associated with this show.
     *
     * @return the parent Event
     */
    public Event getEvent() {
        return event;
    }

    /**
     * Returns the UUID of the parent Event.
     *
     * @return UUID of the Event
     */
    public UUID getEventId() {
        return event.getId();
    }

    /**
     * Returns the name of the Event associated with this show.
     *
     * @return Event name
     */
    public String getEventName() {
        return event.getName();
    }

    /**
     * Returns the description of the Event associated with this show.
     *
     * @return Event description
     */
    public String getEventDescription() {
        return event.getDescription();
    }

    /**
     * Returns the date of this show.
     *
     * @return show date
     */
    public LocalDate getShowDate() {
        return showDate;
    }

    /**
     * Returns the time of this show.
     *
     * @return show time
     */
    public LocalTime getShowTime() {
        return showTime;
    }

    /**
     * Returns the start date of the parent Event.
     *
     * @return Event start date
     */
    public LocalDate getEventStartDate() {
        return event.getStartDate();
    }

    /**
     * Returns the end date of the parent Event.
     *
     * @return Event end date
     */
    public LocalDate getEventEndDate() {
        return event.getEndDate();
    }

    /**
     * Returns the seating chart associated with this show.
     *
     * @return seating chart or null if none assigned
     */
    public SeatingChart getSeatingChart() {
        return seatingChart;
    }

    /**
     * Assigns a seating chart to this show.
     *
     * @param seatingChart the SeatingChart to associate with this show
     */
    public void setSeatingChart(SeatingChart seatingChart) {
        this.seatingChart = seatingChart;
    }

    /**
     * Returns a string representation of this Show, including the Event name,
     * show date, time, and show ID.
     *
     * @return string describing the show
     */
    @Override
    public String toString() {
        return "Show{" +
                "event=" + event.getName() +
                ", showDate=" + showDate +
                ", showTime=" + showTime +
                ", showId=" + showId +
                '}';
    }
}