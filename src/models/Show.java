package models;

import java.time.LocalDate;
import java.time.LocalTime;

public class Show {
    private final Event event;

    public Show(Event event) {
        this.event = event;
    }

    public int getId() {
        return event.getId();
    }

    public LocalDate getDate() {
        return event.getDate();
    }

    public LocalTime getTime() {
        return event.getTime();
    }

    public String getName() {
        return event.getName();
    }

    public SeatingChart getSeatingChart() {
        return event.getSeatingChart();
    }

    public Event getEvent() {
        return event;
    }
}
