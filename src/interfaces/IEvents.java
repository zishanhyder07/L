package interfaces;

import models.*;
import java.time.LocalDate;
import java.time.LocalTime;
/**
 * Interface for managing shows/events and seating arrangements.
 * @author Zishan Hyder, L21
 * @version November 10, 2025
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
