package client;

import interfaces.IClient;

import java.io.*;
import java.net.Socket;

/**
 * Simple client implementation that connects to a server,
 * sends/receives messages, and listens on a separate thread.
 * @author Sneha Manjunath (manjun12)
 * @version 2025-11-22
 */
public class Client implements IClient, Runnable {

    private Socket socket;
    private PrintWriter out;
    private BufferedReader in;
    private volatile boolean running = true;

    /** Connect to the server at the given host/port. */
    @Override
    public void connect(String host, int port) throws Exception {
        socket = new Socket(host, port);
        out = new PrintWriter(socket.getOutputStream(), true);
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
    }

    /** Send a message to the server. */
    @Override
    public void send(String message) throws Exception {
        out.println(message);
    }

    /** Receive one line from the server. */
    @Override
    public String receive() throws Exception {
        return in.readLine();
    }

    /** Close the connection and stop the client loop. */
    @Override
    public void close() throws Exception {
        running = false;
        if (socket != null) socket.close();
    }

    /**
     * Continuously listens for messages from the server.
     * Runs on a separate thread.
     */
    @Override
    public void run() {
        try {
            while (running) {
                String response = in.readLine();
                if (response == null) break;
                System.out.println("[SERVER] " + response);
            }
        } catch (Exception e) {
            System.out.println("Connection closed.");
        }
    }
}
