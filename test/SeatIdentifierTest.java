import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import models.SeatIdentifier;

/**
 * Unit tests for the SeatIdentifier class.
 *
 * Confirms correct handling of:
 * - seat ID
 * - seat category
 *
 * Includes validation for null and empty string values to ensure robustness.
 *
 * @author Sneha Manjunath (manjun12)
 * @version 2025-11-10
 */


public class SeatIdentifierTest {

    @Test
    public void testConstructorAndGetters() {
        SeatIdentifier seat = new SeatIdentifier("A12", "STANDARD");

        assertEquals("A12", seat.getSeatId());
        assertEquals("STANDARD", seat.getCategory());
    }

    @Test
    public void testDifferentValues() {
        SeatIdentifier seat = new SeatIdentifier("C7", "PREMIUM");

        assertEquals("C7", seat.getSeatId());
        assertEquals("PREMIUM", seat.getCategory());
    }

    @Test
    public void testNullSeatIdAllowed() {
        SeatIdentifier seat = new SeatIdentifier(null, "STANDARD");

        assertNull(seat.getSeatId());
        assertEquals("STANDARD", seat.getCategory());
    }

    @Test
    public void testNullCategoryAllowed() {
        SeatIdentifier seat = new SeatIdentifier("B10", null);

        assertEquals("B10", seat.getSeatId());
        assertNull(seat.getCategory());
    }

    @Test
    public void testEmptyStringsAllowed() {
        SeatIdentifier seat = new SeatIdentifier("", "");

        assertEquals("", seat.getSeatId());
        assertEquals("", seat.getCategory());
    }
}

