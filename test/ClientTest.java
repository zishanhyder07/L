import client.Client;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Test suite for Client class
 *
 * @author Ish Balaji
 * @version November 23, 2025
 */

class ClientTest {

    /**
     * Tests that connect throws exception with invalid port
     */
    @Test
    void testConnectToInvalidPort() {
        Client client = new Client();

        assertThrows(Exception.class, () -> {
            client.connect("localhost", 99999);
        });
    }

    /**
     * Tests that connect throws exception with invalid host
     */
    @Test
    void testConnectToInvalidHost() {
        Client client = new Client();

        assertThrows(Exception.class, () -> {
            client.connect("invalid.host.that.does.not.exist", 8080);
        });
    }

    /**
     * Tests that connect throws exception with negative port
     */
    @Test
    void testConnectToNegativePort() {
        Client client = new Client();

        assertThrows(Exception.class, () -> {
            client.connect("localhost", -1);
        });
    }

    /**
     * Tests that connect throws exception with zero port
     */
    @Test
    void testConnectToZeroPort() {
        Client client = new Client();

        assertThrows(Exception.class, () -> {
            client.connect("localhost", 0);
        });
    }

    /**
     * Tests that send throws exception when not connected
     */
    @Test
    void testSendWithoutConnection() {
        Client client = new Client();

        assertThrows(Exception.class, () -> {
            client.send("Hello");
        });
    }

    /**
     * Tests that receive throws exception when not connected
     */
    @Test
    void testReceiveWithoutConnection() {
        Client client = new Client();

        assertThrows(Exception.class, () -> {
            client.receive();
        });
    }

    /**
     * Tests that close does not throw exception even if never connected
     */
    @Test
    void testCloseWithoutConnection() {
        Client client = new Client();

        assertDoesNotThrow(() -> {
            client.close();
        });
    }

    /**
     * Tests that multiple close calls do not cause errors
     */
    @Test
    void testMultipleCloseCalls() {
        Client client = new Client();

        assertDoesNotThrow(() -> {
            client.close();
            client.close();
            client.close();
        });
    }

    /**
     * Tests that client can be created successfully
     */
    @Test
    void testClientCreation() {
        assertDoesNotThrow(() -> {
            Client client = new Client();
        });
    }

    /**
     * Tests that send with null message throws exception when not connected
     */
    @Test
    void testSendNullMessage() {
        Client client = new Client();

        assertThrows(Exception.class, () -> {
            client.send(null);
        });
    }

    /**
     * Tests that send with empty message throws exception when not connected
     */
    @Test
    void testSendEmptyMessage() {
        Client client = new Client();

        assertThrows(Exception.class, () -> {
            client.send("");
        });
    }
}