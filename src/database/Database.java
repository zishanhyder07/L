package database;

import interfaces.IDatabase;
import models.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.*;

/**
 * Database - The core data storage system for the theater booking system
 * 
 * This class manages ALL the data that the theater booking system needs:
 * - Events (shows/performances)
 * - Timeslots (specific date/time for each showing)
 * - Seating Charts (the layout of the theater - where all seats are)
 * - Reservations (bookings made by customers)
 * 
 * Data is stored in memory (ArrayLists) and saved to disk when needed,
 * so the data persists even when the program restarts.
 * 
 * @author Charles C, Srishti Shenoy (shenoy21), L21
 *
 *
 * @version Nov 10 2025
 */

public class Database implements IDatabase {

    private ArrayList<Event> events = new ArrayList<>(); //All shows/performances
    private ArrayList<Timeslot> timeslots = new ArrayList<>(); //All date/times for showings
    private ArrayList<SeatingChart> charts = new ArrayList<>(); //All theater layouts
    private ArrayList<Reservation> reservations = new ArrayList<>(); //All customer bookings

    //This handles saving/loading data from a file on disk
    private FilePersistence persistence;

    //Constructor - sets up the database
    //dataFilePath: where to save/load our data ("database.dat")
    public Database(String dataFilePath) {
        this.persistence = new FilePersistence(dataFilePath);
    }

    //Save data to file - SYNCHRONIZED for thread safety
    public synchronized void save() throws IOException {
        persistence.events = events;
        persistence.timeslots = timeslots;
        persistence.charts = charts;
        persistence.reservations = reservations;
        persistence.save();
    }

    //Load data from file - SYNCHRONIZED for thread safety
    public synchronized void load() throws IOException, ClassNotFoundException {
        FilePersistence loadedPersistence = FilePersistence.load(persistence.getFilePath());
        
        events = (ArrayList<Event>) loadedPersistence.getEvents();
        timeslots = (ArrayList<Timeslot>) loadedPersistence.getTimeslots();
        charts = (ArrayList<SeatingChart>) loadedPersistence.getCharts();
        reservations = (ArrayList<Reservation>) loadedPersistence.getReservations();

        persistence = loadedPersistence;
    }

    //getter method for all available shows. 
    public ArrayList<Event> getAllEvents() {
        return events; 
    }

    //Finds an Event by its ID
    //Returns null if not found
    private Event findEventById(UUID id) {
        for (Event e : events) {
            if (e.getId().equals(id))
                return e;
        }
        return null;
    }

    //Finds a Timeslot by its ID
    //Returns null if not found
    private Timeslot findTimeslotById(UUID id) {
        for (Timeslot t : timeslots) {
            if (t.getId().equals(id))
                return t;
        }
        return null;
    }

    //Finds a SeatingChart by its ID
    //Returns null if not found
    private SeatingChart findChartById(UUID id) {
        for (SeatingChart c : charts) {
            if (c.getId().equals(id))
                return c;
        }
        return null;
    }

    //Finds a Reservation by its ID
    //Returns null if not found
    private Reservation findReservationById(UUID id) {
        for (Reservation r : reservations) {
            if (r.getId().equals(id))
                return r;
        }
        return null;
    }

    //getAvailableSeats() - Returns all the seats that can be booked for a specific timeslot
    //Takes a timeslot ID (like a specific Friday 7pm showing)
    //Returns a list of all Seat objects that have status "AVAILABLE"
    //SYNCHRONIZED for thread safety - ensures consistent view of seat availability
    public synchronized List<Seat> getAvailableSeats(UUID timeslotId) {
        Timeslot timeslot = findTimeslotById(timeslotId);
        if (timeslot == null) {
            return new ArrayList<>(); //Return empty list if timeslot not found
        }
        SeatingChart chart = findChartById(timeslot.getSeatingChartId());
        if (chart == null) {
            return new ArrayList<>(); //Return empty list if chart not found
        }
        return chart.getAvailableSeats();
    }

    //bookSeats() - Creates a reservation for a customer
    //What happens:
    //1. Check that the timeslot exists
    //2. Check that the seating chart exists
    //3. Make sure all the requested seats are actually available
    //4. Mark those seats as "RESERVED" so nobody else can book them
    //5. Create a Reservation object with all the booking details
    //6. Calculate price (for now i set it to standard=$10, premium=$15)
    //7. Save the reservation to our list
    //8. Return the reservation
    //Returns null if something went wrong (missing timeslot, unavailable seat, etc.)
    //SYNCHRONIZED for thread safety - prevents double-booking and ensures atomic operation
    public synchronized Reservation bookSeats(UUID userId, UUID timeslotId, List<String> seatIds) {
        if (userId == null || timeslotId == null || seatIds == null) {
            return null; //Return null if any parameter is null
        }

        Timeslot timeslot = findTimeslotById(timeslotId);
        if (timeslot == null) {
            return null; //Return null if timeslot not found
        }

        SeatingChart chart = findChartById(timeslot.getSeatingChartId());
        if (chart == null) {
            return null; //Return null if chart not found
        }

        //Check if seats are available - don't book if ANY seat is taken
        for (String seatId : seatIds) {
            Seat seat = chart.findSeatById(seatId);
            if (seat == null || !"AVAILABLE".equals(seat.getStatus())) {
                return null; //Return null if any seat is not available
            }
        }

        //Mark seats as reserved - now they can't be booked by anyone else
        for (String seatId : seatIds) {
            Seat seat = chart.findSeatById(seatId);
            seat.setStatus("RESERVED");
        }

        //Create the reservation
        Reservation reservation = new Reservation();
        reservation.setId(UUID.randomUUID());
        reservation.setUserId(userId);
        reservation.setTimeslotId(timeslotId);
        reservation.setSeatIds(seatIds);
        reservation.setStatus("BOOKED");

        //Calculate price: Standard seats are $10, Premium seats are $15
        BigDecimal total = BigDecimal.ZERO;
        for (String seatId : seatIds) {
            Seat seat = chart.findSeatById(seatId);
            BigDecimal price = "PREMIUM".equals(seat.getCategory()) ? new BigDecimal("15.00") : new BigDecimal("10.00");
            total = total.add(price);
        }

        reservation.setPartySize(seatIds.size());
        reservation.setPriceTotal(total);

        reservations.add(reservation);
        return reservation;
    }

    //cancelReservation() - Cancels an existing reservation
    //What happens:
    //1. Find the reservation in our list
    //2. Find the seating chart for that reservation
    //3. Change all the reserved seats back to "AVAILABLE"
    //4. Mark the reservation status as "CANCELLED"
    //5. Return true if successful, false if reservation not found
    //This lets the seats be booked again by someone else
    //SYNCHRONIZED for thread safety - ensures seats are released atomically
    public synchronized boolean cancelReservation(UUID reservationId) {
        if (reservationId == null) {
            return false;
        }

        Reservation reservation = findReservationById(reservationId);
        if (reservation == null) {
            return false;
        }

        //Find the seating chart
        Timeslot timeslot = findTimeslotById(reservation.getTimeslotId());
        if (timeslot == null) {
            return false;
        }

        SeatingChart chart = findChartById(timeslot.getSeatingChartId());
        if (chart == null) {
            return false;
        }

        //Make seats available again
        for (String seatId : reservation.getSeatIds()) {
            Seat seat = chart.findSeatById(seatId);
            if (seat != null) {
                seat.setStatus("AVAILABLE");
            }
        }

        reservation.setStatus("CANCELLED");
        return true;
    }

    //upsertEvent() - Adds a new event or updates an existing one
    //"upsert" = update if exists, insert if doesn't
    //What happens:
    //1. If the event doesn't have an ID yet, give it one
    //2. Remove the old version if we already have it (to avoid duplicates)
    //3. Add the new version to our list
    //4. Return the event ID (so the caller knows it was saved)
    //Returns the event ID, or null if event parameter is null
    //SYNCHRONIZED for thread safety - prevents lost updates
    public synchronized UUID upsertEvent(Event event) {
        if (event == null) {
            return null;
        }

        if (event.getId() == null) {
            event.setId(UUID.randomUUID());
        }

        //Remove old version if it exists
        events.removeIf(e -> e.getId().equals(event.getId()));
        events.add(event);
        return event.getId();
    }

    //upsertSeatingChart() - Adds a new seating chart or updates an existing one
    //Returns the chart ID, or null if chart parameter is null
    //SYNCHRONIZED for thread safety - prevents concurrent chart modifications
    public synchronized UUID upsertSeatingChart(SeatingChart chart) {
        if (chart == null) {
            return null;
        }

        if (chart.getId() == null) {
            chart.setId(UUID.randomUUID());
        }

        charts.removeIf(c -> c.getId().equals(chart.getId()));
        charts.add(chart);
        return chart.getId();
    }

    //upsertTimeslot() - Adds a new timeslot or updates an existing one
    //Returns the timeslot ID, or null if timeslot parameter is null
    //SYNCHRONIZED for thread safety - prevents concurrent timeslot modifications
    public synchronized UUID upsertTimeslot(Timeslot timeslot) {
        if (timeslot == null) {
            return null;
        }

        if (timeslot.getId() == null) {
            timeslot.setId(UUID.randomUUID());
        }

        timeslots.removeIf(t -> t.getId().equals(timeslot.getId()));
        timeslots.add(timeslot);
        return timeslot.getId();
    }
}
