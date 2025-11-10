package interfaces;

import models.SeatingChart;
import models.Show;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 * Interface for managing shows/events and seating arrangements.
 */
public interface IEvents {

    /**
     * List all shows in a given timeframe
     */

    List<Show> listShows(LocalDate from, LocalDate to);

    /**
     * @param showID
     * return details about a show
     */

    Show getShow(int showID);

    /**
     *
     * @param showID
     * returns the Seating Chart for a show
     */

    SeatingChart getSeatingChart(int showID);

    /**
     *
     * @param open
     * @param close
     * Sets the hours of operation the reservation system
     */

    void setHoursOfOperation(LocalTime open, LocalTime close);

    /**
     *
     * @param showId
     * @param sectionName
     * Locks certain sections for certain special events
     */

    void lockSection(int showId, String sectionName);
}
