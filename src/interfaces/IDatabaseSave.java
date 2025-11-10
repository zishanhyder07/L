package interfaces;

import models.*;
import java.util.*;

/**
 * IDatabaseSave Interface
 *
 * Provides accessors for database save-state objects (events, timeslots,
 * charts, reservations).
 * Used for persistence and serialization of the database state.
 *
 * @author Charles C
 *
 * @lab L21
 *
 * @date Nov 10 2025
 */

public interface IDatabaseSave {

    // Returns the events list
    List<Event> getEvents();

    // Returns the timeslots list
    List<Timeslot> getTimeslots();

    // Returns the seating charts list
    List<SeatingChart> getCharts();

    // Returns the reservations list
    List<Reservation> getReservations();

    // Creates an empty save
    static IDatabaseSave empty() {
        return null;
    }
}
