package models;

import interfaces.ITimeslot;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;
import java.util.UUID;

/**
 * Timeslot
 *
 * Represents a scheduled date and time for an event with a seating chart.
 * 
 * @author Charles C (chin134)
 *
 * @lab L21
 *
 * @date Nov 10 2025
 */

public class Timeslot implements Serializable, ITimeslot {
    private UUID id; // Unique ID for this particular showing
    private UUID eventId; // Which event this belongs to
    private LocalDate date; // What day it happens
    private LocalTime startTime; // What time it starts
    private int durationMinutes; // How long it lasts
    private UUID seatingChartId; // Which seating layout we're using

    // Empty constructor
    public Timeslot() {
    }

    // Constructor that sets everything up at once
    public Timeslot(UUID id, UUID eventId, LocalDate date, LocalTime startTime, int durationMinutes,
            UUID seatingChartId) {
        this.id = id;
        this.eventId = eventId;
        this.date = date;
        this.startTime = startTime;
        this.durationMinutes = durationMinutes;
        this.seatingChartId = seatingChartId;
    }

    // Get timeslot ID
    public UUID getId() {
        return id;
    }

    // Set timeslot ID
    public void setId(UUID id) {
        this.id = id;
    }

    // Get event ID
    public UUID getEventId() {
        return eventId;
    }

    // Set event ID
    public void setEventId(UUID eventId) {
        this.eventId = eventId;
    }

    // Get date
    public LocalDate getDate() {
        return date;
    }

    // Set date
    public void setDate(LocalDate date) {
        this.date = date;
    }

    // Get start time
    public LocalTime getStartTime() {
        return startTime;
    }

    // Set start time
    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    // Get duration (minutes)
    public int getDurationMinutes() {
        return durationMinutes;
    }

    // Set duration (minutes)
    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    // Get seating chart ID
    public UUID getSeatingChartId() {
        return seatingChartId;
    }

    // Set seating chart ID (original method name kept for compatibility)
    public void setSeatingChartId(UUID seatingChartId) {
        this.seatingChartId = seatingChartId;
    }

    // Checks equality by id for collection usage and comparisons
    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Timeslot))
            return false;
        Timeslot timeslot = (Timeslot) o;
        return Objects.equals(id, timeslot.id);
    }
}
