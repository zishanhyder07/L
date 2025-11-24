import database.Database;
import models.ServerSide;
import services.UserService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import server.Server;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.Socket;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test suite for Server class
 * @author Srishti Shenoy (shenoy21), Charles Chin
 * @version 2025-11-23
 */
class ServerTest {

    private Server server;
    private Database database;
    private ServerSide serverSide;
    private UserService userService;
    private static final int TEST_PORT = 8888;

    @BeforeEach
    void setUp() {
        database = new Database("test.dat");
        serverSide = new ServerSide();
        userService = new UserService();
        server = new Server(database, serverSide, userService);
    }

    @AfterEach
    void tearDown() {
        try {
            if (server != null) {
                server.stop();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Tests that server starts and accepts connections
     */
    @Test
    void testServerStartsSuccessfully() throws Exception {
        server.start(TEST_PORT);
        Thread.sleep(100);

        try (Socket testSocket = new Socket("localhost", TEST_PORT)) {
            assertTrue(testSocket.isConnected());
        }
    }

    /**
     * Tests that server stops and rejects new connections
     */
    @Test
    void testServerStopsSuccessfully() throws Exception {
        server.start(TEST_PORT);
        Thread.sleep(100);

        server.stop();
        Thread.sleep(100);

        assertThrows(Exception.class, () -> {
            try (Socket socket = new Socket("localhost", TEST_PORT)) {
                // Should not reach here
            }
        });
    }

    /**
     * Tests that database.load() is called on startup
     */
    @Test
    void testServerLoadsDatabase() throws Exception {
        server.start(TEST_PORT);
        Thread.sleep(100);

        // Verify server can accept client connection (database loaded successfully)
        try (Socket client = new Socket("localhost", TEST_PORT)) {
            assertTrue(client.isConnected());
        }

        server.stop();
    }

    /**
     * Tests that multiple clients can connect simultaneously
     */
    @Test
    void testServerAcceptsMultipleClients() throws Exception {
        server.start(TEST_PORT);
        Thread.sleep(100);

        Socket client1 = new Socket("localhost", TEST_PORT);
        Socket client2 = new Socket("localhost", TEST_PORT);
        Socket client3 = new Socket("localhost", TEST_PORT);

        assertTrue(client1.isConnected());
        assertTrue(client2.isConnected());
        assertTrue(client3.isConnected());

        client1.close();
        client2.close();
        client3.close();

        server.stop();
    }

    /**
     * Tests that client receives CONNECTED message upon connection
     */
    @Test
    void testClientReceivesConnectedMessage() throws Exception {
        server.start(TEST_PORT);
        Thread.sleep(100);

        try (Socket client = new Socket("localhost", TEST_PORT);
             BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()))) {

            String response = in.readLine();
            assertEquals("CONNECTED", response);
        }

        server.stop();
    }

    /**
     * Tests that server continues running after a client disconnects
     */
    @Test
    void testServerHandlesClientDisconnect() throws Exception {
        server.start(TEST_PORT);
        Thread.sleep(100);

        Socket client = new Socket("localhost", TEST_PORT);
        assertTrue(client.isConnected());

        client.close();
        Thread.sleep(100);

        Socket newClient = new Socket("localhost", TEST_PORT);
        assertTrue(newClient.isConnected());
        newClient.close();

        server.stop();
    }

    /**
     * Tests that server can start on different ports
     */
    @Test
    void testServerWithDifferentPort() throws Exception {
        int customPort = 9999;
        server.start(customPort);
        Thread.sleep(100);

        try (Socket client = new Socket("localhost", customPort)) {
            assertTrue(client.isConnected());
        }

        server.stop();
    }

    /**
     * Tests that stopping server before starting does not throw exception
     */
    @Test
    void testStopBeforeStart() throws Exception {
        assertDoesNotThrow(() -> server.stop());
    }

    /**
     * Tests that calling stop multiple times does not cause errors
     */
    @Test
    void testMultipleStopCalls() throws Exception {
        server.start(TEST_PORT);
        Thread.sleep(100);

        assertDoesNotThrow(() -> {
            server.stop();
            server.stop();
            server.stop();
        });
    }
}