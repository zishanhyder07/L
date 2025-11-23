import database.Database;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import server.Server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test suite for Server class
 * @author Srishti Shenoy (shenoy21)
 * @version 2025-11-23
 */
class ServerTest {

    private Server server;
    private FakeDatabase fakeDatabase;
    private static final int TEST_PORT = 8888;

    @BeforeEach
    void setUp() {
        fakeDatabase = new FakeDatabase();
        server = new Server(fakeDatabase);
    }

    @AfterEach
    void tearDown() {
        try {
            if (server != null) {
                server.stop();
            }
        } catch (Exception e) {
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
            new Socket("localhost", TEST_PORT);
        });
    }

    /**
     * Tests that database.load() is called on startup
     */
    @Test
    void testServerLoadsDatabase() throws Exception {
        server.start(TEST_PORT);
        Thread.sleep(100);

        assertTrue(fakeDatabase.wasLoadCalled());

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

    /**
     * Fake Database implementation for testing
     * Tracks method calls without performing file I/O
     */
    private static class FakeDatabase extends Database {
        private boolean loadCalled = false;
        private boolean saveCalled = false;

        public FakeDatabase() {
            super("test-database.dat");
        }

        @Override
        public void load() throws IOException, ClassNotFoundException {
            loadCalled = true;
        }

        @Override
        public void save() throws IOException {
            saveCalled = true;
        }

        public boolean wasLoadCalled() {
            return loadCalled;
        }

        public boolean wasSaveCalled() {
            return saveCalled;
        }
    }
}