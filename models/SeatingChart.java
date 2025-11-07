package models;

import java.io.Serializable;
import java.util.*;

/**
 * SeatingChart
 *
 * Represents a collection of seats and simple lookup helpers for availability.
 * @author Charles C
 *
 */

public class SeatingChart implements Serializable {
    private UUID id; //Unique ID for this seating chart
    private String layoutType; //Layout style (e.g., GRID, TABLES)
    private Map<String, Seat> seats = new LinkedHashMap<>(); //Seat map keyed by seat ID
    private String name; //Display name

    //Empty constructor
    public SeatingChart() {}

    //Constructor that sets everything up at once
    public SeatingChart(UUID id, String layoutType, Map<String, Seat> seats, String name) {
        this.id = id;
        this.layoutType = layoutType;
        if (seats != null) this.seats = new LinkedHashMap<>(seats);
        this.name = name;
    }

    //Get chart ID
    public UUID getId() {
        return id;
    }

    //Set chart ID
    public void setId(UUID id) {
        this.id = id;
    }

    //Get layout type
    public String getLayoutType() {
        return layoutType;
    }

    //Set layout type
    public void setLayoutType(String layoutType) {
        this.layoutType = layoutType;
    }

    //Get seat map (by seat ID)
    public Map<String, Seat> getSeats() {
        return seats;
    }

    //Set seat map
    public void setSeats(Map<String, Seat> seats) {
        this.seats = seats;
    }

    //Get display name
    public String getName() {
        return name;
    }

    //Set display name
    public void setName(String name) {
        this.name = name;
    }

    //Grab only the seats that are currently available
    public List<Seat> getAvailableSeats() {
        List<Seat> list = new ArrayList<>();
        for (Seat s : seats.values()) {
            if ("AVAILABLE".equals(s.getStatus())) list.add(s);
        }
        return list;
    }
}
