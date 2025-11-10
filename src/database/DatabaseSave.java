package database;

import interfaces.IDatabaseSave;
import java.io.Serializable;
import java.util.*;
import models.*;

/**
 * DatabaseSave
 *
 * Saves a copy of all the database data so we can write it to a file
 * and load it back later when the program restarts.
 * 
 * @author Charles C
 *
 * @lab L21
 *
 * @date Nov 10 2025
 */

public class DatabaseSave implements Serializable, IDatabaseSave {

	// Lists to store reservation-related data
	public ArrayList<Event> events = new ArrayList<>();
	public ArrayList<Timeslot> timeslots = new ArrayList<>();
	public ArrayList<SeatingChart> charts = new ArrayList<>();
	public ArrayList<Reservation> reservations = new ArrayList<>();

	// Returns the events list
	public List<Event> getEvents() {
		return events;
	}

	// Returns the timeslots list
	public List<Timeslot> getTimeslots() {
		return timeslots;
	}

	// Returns the seating charts list
	public List<SeatingChart> getCharts() {
		return charts;
	}

	// Returns the reservations list
	public List<Reservation> getReservations() {
		return reservations;
	}

	// Creates an empty save file
	public static DatabaseSave empty() {
		return new DatabaseSave();
	}
}
