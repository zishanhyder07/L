package interfaces;
import models.*;
import java.io.IOException;
import java.util.List;
import java.util.UUID;
import models.*;
import java.util.*;
import java.io.IOException;

/**
 * IDatabase Interface
 *
 * Defines the core database operations for the theater booking system.
 * Includes methods for saving/loading data, seat management, and
 * event/timeslot/chart CRUD.
 *
 * @author Charles C (chin134), Srishti Shenoy (shenoy21)
 *
 * @lab L21
 *
 * @date Nov 10 2025
 */

public interface IDatabase {

    //Save all data to file
    void save() throws IOException;

    //Load all data from file
    void load() throws IOException, ClassNotFoundException;

    //Get available seats for a timeslot
    List<Seat> getAvailableSeats(UUID timeslotId);

    //Book seats for a user
    Reservation bookSeats(UUID userId, UUID timeslotId, List<String> seatIds);

    //Cancel a reservation
    boolean cancelReservation(UUID reservationId);

    //Add or update an event
    UUID upsertEvent(Event e);

    // Add or update a seating chart
    UUID upsertSeatingChart(SeatingChart chart);

    // Add or update a timeslot
    UUID upsertTimeslot(Timeslot timeslot);
}
