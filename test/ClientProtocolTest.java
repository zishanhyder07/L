import client.ClientProtocol;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Test suite for ClientProtocol class
 * @author Ish Balaji
 * @version November 23, 2025
 */
class ClientProtocolTest {

    /**
     * Tests login command format
     */
    @Test
    void testLogin() {
        String result = ClientProtocol.login("john", "password123");
        assertEquals("LOGIN john password123", result);
    }

    /**
     * Tests login with special characters
     */
    @Test
    void testLoginWithSpecialChars() {
        String result = ClientProtocol.login("user@email.com", "p@ssw0rd!");
        assertEquals("LOGIN user@email.com p@ssw0rd!", result);
    }

    /**
     * Tests login with empty username
     */
    @Test
    void testLoginEmptyUsername() {
        String result = ClientProtocol.login("", "password");
        assertEquals("LOGIN  password", result);
    }

    /**
     * Tests login with empty password
     */
    @Test
    void testLoginEmptyPassword() {
        String result = ClientProtocol.login("user", "");
        assertEquals("LOGIN user ", result);
    }

    /**
     * Tests register command format
     */
    @Test
    void testRegister() {
        String result = ClientProtocol.register("alice", "secret456");
        assertEquals("REGISTER alice secret456", result);
    }

    /**
     * Tests register with special characters
     */
    @Test
    void testRegisterWithSpecialChars() {
        String result = ClientProtocol.register("user_123", "pass-word");
        assertEquals("REGISTER user_123 pass-word", result);
    }

    /**
     * Tests register with empty fields
     */
    @Test
    void testRegisterEmpty() {
        String result = ClientProtocol.register("", "");
        assertEquals("REGISTER  ", result);
    }

    /**
     * Tests getShows command format
     */
    @Test
    void testGetShows() {
        String result = ClientProtocol.getShows();
        assertEquals("GET_SHOWS", result);
    }

    /**
     * Tests getSeats command with positive showId
     */
    @Test
    void testGetSeats() {
        String result = ClientProtocol.getSeats(42);
        assertEquals("GET_SEATS 42", result);
    }

    /**
     * Tests getSeats with showId zero
     */
    @Test
    void testGetSeatsZero() {
        String result = ClientProtocol.getSeats(0);
        assertEquals("GET_SEATS 0", result);
    }

    /**
     * Tests getSeats with negative showId
     */
    @Test
    void testGetSeatsNegative() {
        String result = ClientProtocol.getSeats(-1);
        assertEquals("GET_SEATS -1", result);
    }

    /**
     * Tests reserve command format
     */
    @Test
    void testReserve() {
        String result = ClientProtocol.reserve(10, "A5");
        assertEquals("RESERVE 10 A5", result);
    }

    /**
     * Tests reserve with different seat formats
     */
    @Test
    void testReserveDifferentSeats() {
        assertEquals("RESERVE 1 B12", ClientProtocol.reserve(1, "B12"));
        assertEquals("RESERVE 5 C1", ClientProtocol.reserve(5, "C1"));
        assertEquals("RESERVE 99 Z99", ClientProtocol.reserve(99, "Z99"));
    }

    /**
     * Tests reserve with empty seatId
     */
    @Test
    void testReserveEmptySeat() {
        String result = ClientProtocol.reserve(10, "");
        assertEquals("RESERVE 10 ", result);
    }

    /**
     * Tests adminCreateShow command format
     */
    @Test
    void testAdminCreateShow() {
        String result = ClientProtocol.adminCreateShow("Hamlet", "2025-12-25", "19:00", 1);
        assertEquals("ADMIN_CREATE_SHOW Hamlet 2025-12-25 19:00 1", result);
    }

    /**
     * Tests adminCreateShow with different show names
     */
    @Test
    void testAdminCreateShowDifferentNames() {
        String result = ClientProtocol.adminCreateShow("The Lion King", "2025-11-30", "20:00", 2);
        assertEquals("ADMIN_CREATE_SHOW The Lion King 2025-11-30 20:00 2", result);
    }

    /**
     * Tests adminCreateShow with empty name
     */
    @Test
    void testAdminCreateShowEmptyName() {
        String result = ClientProtocol.adminCreateShow("", "2025-12-01", "18:00", 3);
        assertEquals("ADMIN_CREATE_SHOW  2025-12-01 18:00 3", result);
    }

    /**
     * Tests adminCreateShow with special characters
     */
    @Test
    void testAdminCreateShowSpecialChars() {
        String result = ClientProtocol.adminCreateShow("Romeo & Juliet", "2025-12-15", "21:30", 4);
        assertEquals("ADMIN_CREATE_SHOW Romeo & Juliet 2025-12-15 21:30 4", result);
    }

    /**
     * Tests adminCreateShow with zero chartId
     */
    @Test
    void testAdminCreateShowZeroChart() {
        String result = ClientProtocol.adminCreateShow("Show", "2025-01-01", "12:00", 0);
        assertEquals("ADMIN_CREATE_SHOW Show 2025-01-01 12:00 0", result);
    }

    /**
     * Tests that all commands start with correct prefix
     */
    @Test
    void testCommandPrefixes() {
        assertTrue(ClientProtocol.login("u", "p").startsWith("LOGIN"));
        assertTrue(ClientProtocol.register("u", "p").startsWith("REGISTER"));
        assertTrue(ClientProtocol.getShows().startsWith("GET_SHOWS"));
        assertTrue(ClientProtocol.getSeats(1).startsWith("GET_SEATS"));
        assertTrue(ClientProtocol.reserve(1, "A1").startsWith("RESERVE"));
        assertTrue(ClientProtocol.adminCreateShow("n", "d", "t", 1).startsWith("ADMIN_CREATE_SHOW"));
    }
}