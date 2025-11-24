import org.junit.jupiter.api.Test;

import models.Seat;
import models.SeatingChart;
import models.ServerSide;
import models.Show;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the ServerSide class.
 *
 * Validates administrative theater management operations including:
 * - show creation and ID sequencing
 * - seating chart assignment
 * - locking seat sections
 * - variable pricing rule handling (placeholder behavior)
 *
 * Ensures the server correctly manages show lifecycle and seat status changes.
 *
 * @author Sneha Manjunath (manjun12)
 * @version 2025-11-10
 */


public class ServerSideTest {

    @Test
    public void testCreateShowStoresShowAndAssignsId() {
        ServerSide server = new ServerSide();
        LocalDate date = LocalDate.now();
        LocalTime time = LocalTime.NOON;

        server.createShow("Hamlet", date, time, 1);
        Show show = server.getShow(1);

        assertNotNull(show);
        assertEquals(date, show.getShowDate());
        assertEquals(time, show.getShowTime());
        assertEquals("Hamlet", show.getEvent().getName());
    }

    @Test
    public void testMultipleShowIdsIncrement() {
        ServerSide server = new ServerSide();

        server.createShow("Show1", LocalDate.now(), LocalTime.NOON, 1);
        server.createShow("Show2", LocalDate.now(), LocalTime.NOON, 1);

        assertNotNull(server.getShow(1));
        assertNotNull(server.getShow(2));
        assertNull(server.getShow(3)); // only 2 created
    }

    @Test
    public void testSetSeatingArrangementAssignsChart() {
        ServerSide server = new ServerSide();
        server.createShow("Wicked", LocalDate.now(), LocalTime.NOON, 1);

        SeatingChart chart = new SeatingChart(UUID.randomUUID(), "GRID", 2, 2, "Test Chart");
        server.setSeatingArrangement(1, chart);

        assertEquals(chart, server.getShow(1).getSeatingChart());
    }

    @Test
    public void testLockOutSectionMarksSeatsBooked() {
        ServerSide server = new ServerSide();
        server.createShow("Hamilton", LocalDate.now(), LocalTime.NOON, 1);

        SeatingChart chart =
                new SeatingChart(UUID.randomUUID(), "GRID", 2, 3, "Test Chart"); // rows A & B, 3 seats each
        server.setSeatingArrangement(1, chart);

        server.lockOutSection(1, "A"); // Lock row A

        // Seats starting with "A" should now be BOOKED
        for (int c = 0; c < 3; c++) {
            Seat seat = chart.getSeat(0, c); // Row 0 = A
            assertEquals("BOOKED", seat.getStatus());
        }

        // Row B must stay untouched
        for (int c = 0; c < 3; c++) {
            Seat seat = chart.getSeat(1, c); // Row 1 = B
            assertNotEquals("BOOKED", seat.getStatus());
        }
    }

    @Test
    public void testLockOutSectionDoesNothingIfNoShow() {
        ServerSide server = new ServerSide();
        // No show created — should not crash
        server.lockOutSection(1, "A");
        assertNull(server.getShow(1)); // Still no show
    }

    @Test
    public void testSetVariablePricingRulesDoesNotCrash() {
        ServerSide server = new ServerSide();
        server.createShow("Concert", LocalDate.now(), LocalTime.NOON, 1);

        Map<String, Object> rules = new HashMap<>();
        rules.put("PREMIUM", 150);
        rules.put("STANDARD", 90);

        // Should run without throwing yet (placeholder logic)
        assertDoesNotThrow(() -> server.setVariablePricingRules(1, rules));
    }
}

