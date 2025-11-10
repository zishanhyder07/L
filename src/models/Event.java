package models;

import interfaces.IEvent;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

/**
 * Event
 *
 * Lets you set scheduled events over date ranges
 * 
 * @author Charles C (chin134)
 *
 * @lab L21
 *
 * @date Nov 10 2025
 */

public class Event implements Serializable, IEvent {
    private UUID id; // Unique ID for this event
    private String name; // Event name (shown to users)
    private String description; // Short description for listings
    private LocalDate startDate; // Start date
    private LocalDate endDate; // End date

    // Empty constructor
    public Event() {
    }

    // Constructor that sets everything at once
    public Event(UUID id, String name, String description, LocalDate startDate, LocalDate endDate) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    // Get event ID
    public UUID getId() {
        return id;
    }

    // Set event ID
    public void setId(UUID id) {
        this.id = id;
    }

    // Get event name
    public String getName() {
        return name;
    }

    // Set event name
    public void setName(String name) {
        this.name = name;
    }

    // Get description
    public String getDescription() {
        return description;
    }

    // Set description
    public void setDescription(String description) {
        this.description = description;
    }

    // Get start date
    public LocalDate getStartDate() {
        return startDate;
    }

    // Set start date
    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    // Get end date
    public LocalDate getEndDate() {
        return endDate;
    }

    // Set end date
    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    // Checks equal by id so maps and sets don't get confused with eachother
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Event)) {
            return false;
        }
        Event event = (Event) o;
        return Objects.equals(id, event.id);
    }
}
