import org.junit.jupiter.api.Test;
import server.ClientHandler;
import database.Database;
import models.ServerSide;
import services.UserService;
import models.AuthToken;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test suite for ClientHandler
 * Tests the handleCommand method logic directly
 *
 * @author Ish Balaji
 *
 * @version November 23, 2025
 */
class ClientHandlerTest {

    /**
     * Create a test ClientHandler with mock dependencies
     */
    private ClientHandler createTestHandler() {
        Database mockDb = new Database("test.dat");
        ServerSide mockServerSide = new ServerSide();
        UserService mockUserService = new UserService();
        AuthToken mockToken = new AuthToken(java.util.UUID.randomUUID(), false);
        
        return new ClientHandler(null, mockDb, mockServerSide, mockUserService, mockToken);
    }

    /**
     * Test helper - uses reflection to call private handleCommand method
     */
    private String callHandleCommand(ClientHandler handler, String command) {
        try {
            java.lang.reflect.Method method = ClientHandler.class.getDeclaredMethod("handleCommand", String.class);
            method.setAccessible(true);
            return (String) method.invoke(handler, command);
        } catch (Exception e) {
            fail("Could not call handleCommand: " + e.getMessage());
            return null;
        }
    }

    @Test
    void testExitCommand() {
        ClientHandler handler = createTestHandler();
        String response = callHandleCommand(handler, "EXIT");
        assertEquals("Thank you. Bye!", response);
    }

    @Test
    void testExitCommandLowercase() {
        ClientHandler handler = createTestHandler();
        String response = callHandleCommand(handler, "exit");
        assertEquals("Thank you. Bye!", response);
    }

    @Test
    void testUnknownCommand() {
        ClientHandler handler = createTestHandler();
        String response = callHandleCommand(handler, "INVALID");
        assertEquals("ERROR: Unknown command", response);
    }

    @Test
    void testGetAvailableMissingParameter() {
        ClientHandler handler = createTestHandler();
        String response = callHandleCommand(handler, "GET_AVAILABLE");
        assertEquals("ERROR: Missing timeslot ID", response);
    }

    @Test
    void testGetAvailableInvalidUUID() {
        ClientHandler handler = createTestHandler();
        String response = callHandleCommand(handler, "GET_AVAILABLE not-a-uuid");
        assertTrue(response.startsWith("ERROR"));
    }

    @Test
    void testBookMissingParameters() {
        ClientHandler handler = createTestHandler();
        String response = callHandleCommand(handler, "BOOK");
        assertEquals("ERROR: Missing parameters", response);
    }

    @Test
    void testBookPartialParameters() {
        ClientHandler handler = createTestHandler();
        String response = callHandleCommand(handler, "BOOK 123");
        assertEquals("ERROR: Missing parameters", response);
    }

    @Test
    void testCancelMissingParameter() {
        ClientHandler handler = createTestHandler();
        String response = callHandleCommand(handler, "CANCEL");
        assertEquals("ERROR: Missing reservationId", response);
    }

    @Test
    void testCancelInvalidUUID() {
        ClientHandler handler = createTestHandler();
        String response = callHandleCommand(handler, "CANCEL invalid-uuid");
        assertTrue(response.startsWith("ERROR"));
    }

    @Test
    void testCommandIsCaseInsensitive() {
        ClientHandler handler = createTestHandler();

        String response1 = callHandleCommand(handler, "EXIT");
        String response2 = callHandleCommand(handler, "exit");
        String response3 = callHandleCommand(handler, "ExIt");

        assertEquals(response1, response2);
        assertEquals(response1, response3);
    }

    @Test
    void testEmptyCommand() {
        ClientHandler handler = createTestHandler();
        String response = callHandleCommand(handler, "");
        assertEquals("ERROR: Unknown command", response);
    }

    @Test
    void testWhitespaceCommand() {
        ClientHandler handler = createTestHandler();
        String response = callHandleCommand(handler, "   ");
        assertEquals("ERROR: Unknown command", response);
    }
}