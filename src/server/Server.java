package server;

import database.Database;
import interfaces.IServer;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Multi-client server for the show booking system, which
 * handles client commands and interacts with the shared Database.
 * @author Srishti Shenoy (shenoy21)
 * @version 2025-11-22
 */

public class Server implements IServer, Runnable {

    private final Database database;
    private ServerSocket serverSocket;
    private volatile boolean running = false;

    // Handles multiple clients efficiently
    private final ExecutorService clientPool = Executors.newCachedThreadPool();

    public Server(Database database) {
        this.database = database;
    }

    /**
     * Start the server
     */
    @Override
    public void start(int port) throws Exception {
        serverSocket = new ServerSocket(port);
        running = true;
        new Thread(this).start();
        System.out.println("[SERVER] Started on port " + port);
    }

    /**
     * Stop the server
     */
    @Override
    public void stop() throws Exception {
        running = false;
        if (serverSocket != null && !serverSocket.isClosed()) {
            serverSocket.close();
        }
        clientPool.shutdownNow();
        System.out.println("[SERVER] Stopped.");
    }

    /**
     * Main server loop, accepts clients
     */
    @Override
    public void run() {
        try {
            database.load(); // Load persistent data
            System.out.println("[SERVER] Database loaded.");

            while (running) {
                Socket clientSocket = serverSocket.accept();
                clientPool.submit(new ClientHandler(clientSocket));
                System.out.println("[SERVER] Client connected.");
            }
        } catch (Exception e) {
            if (running) e.printStackTrace();
        }
    }
}