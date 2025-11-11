import org.junit.jupiter.api.Test;

import models.Event;
import models.SeatingChart;
import models.Show;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Show class.
 *
 * Tests creation and initialization of Show instances including:
 * - event association
 * - date and time storage
 * - unique UUID assignment
 *
 * Also tests seating chart assignment and string output integrity.
 *
 * Ensures Show objects correctly wrap Event information and runtime data.
 *
 * @author Sneha Manjunath (manjun12)
 * @version 2025-11-10
 */


public class ShowTest {

    private Event createEvent() {
        return new Event(
                UUID.randomUUID(),
                "Phantom of the Opera",
                "Classic Broadway production",
                LocalDate.of(2025, 1, 1),
                LocalDate.of(2025, 12, 31)
        );
    }

    @Test
    public void testShowInitialization() {
        Event event = createEvent();
        LocalDate date = LocalDate.of(2025, 3, 15);
        LocalTime time = LocalTime.of(19, 30);

        Show show = new Show(event, date, time);

        assertEquals(event, show.getEvent());
        assertEquals(date, show.getShowDate());
        assertEquals(time, show.getShowTime());
        assertNotNull(show.getShowId());
    }

    @Test
    public void testEventFieldsAccess() {
        Event event = createEvent();
        Show show = new Show(event, LocalDate.now(), LocalTime.NOON);

        assertEquals(event.getId(), show.getEventId());
        assertEquals(event.getName(), show.getEventName());
        assertEquals(event.getDescription(), show.getEventDescription());
        assertEquals(event.getStartDate(), show.getEventStartDate());
        assertEquals(event.getEndDate(), show.getEventEndDate());
    }

    @Test
    public void testShowGeneratesUniqueIds() {
        Event event = createEvent();
        Show show1 = new Show(event, LocalDate.now(), LocalTime.NOON);
        Show show2 = new Show(event, LocalDate.now(), LocalTime.NOON);

        assertNotEquals(show1.getShowId(), show2.getShowId());
    }

    @Test
    public void testSetAndGetSeatingChart() {
        Event event = createEvent();
        Show show = new Show(event, LocalDate.now(), LocalTime.NOON);
        SeatingChart chart = new SeatingChart(UUID.randomUUID(), "GRID", 3, 3, "Test Chart");

        show.setSeatingChart(chart);

        assertEquals(chart, show.getSeatingChart());
    }

    @Test
    public void testToStringContainsKeyInfo() {
        Event event = createEvent();
        LocalDate date = LocalDate.of(2025, 3, 15);
        LocalTime time = LocalTime.of(19, 30);

        Show show = new Show(event, date, time);
        String output = show.toString();

        assertTrue(output.contains(event.getName()));
        assertTrue(output.contains(date.toString()));
        assertTrue(output.contains(time.toString()));
        assertTrue(output.contains(show.getShowId().toString()));
    }
}

