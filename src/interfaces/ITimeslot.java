package interfaces;

import java.time.*;
import java.util.*;

/**
 * ITimeslot Interface
 *
 * Represents a scheduled showing of an event with a specific date, time, and
 * seating chart.
 *
 * @author Charles C (chin134)
 *
 * @lab L21
 *
 * @date Nov 10 2025
 */

public interface ITimeslot {

    UUID getId();

    void setId(UUID id);

    UUID getEventId();

    void setEventId(UUID eventId);

    LocalDate getDate();

    void setDate(LocalDate date);

    LocalTime getStartTime();

    void setStartTime(LocalTime startTime);

    int getDurationMinutes();

    void setDurationMinutes(int durationMinutes);

    UUID getSeatingChartId();

    void setSeatingChartId(UUID seatingChartId);
}
