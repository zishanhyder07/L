package server;

import database.Database;
import models.ServerSide;
import services.UserService;
import interfaces.IServer;
import services.UserService;
import models.ServerSide;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Multi-client server for the show booking system, which
 * accepts client connections and assigns each to a ClientHandler thread.
 * @author Srishti Shenoy (shenoy21)
 * @version 2025-11-22
 */

public class Server implements IServer, Runnable {

    private final Database database;
    private final ServerSide serverSide;
    private final UserService userService;
    private ServerSocket serverSocket;
    private volatile boolean running = false;

    // Handles multiple clients efficiently
    private final ExecutorService clientPool = Executors.newCachedThreadPool();

    public Server(Database database, ServerSide serverSide, UserService userService) {
        this.database = database;
        this.serverSide = serverSide;
        this.userService = userService;
    }

    // start the server
    @Override
    public void start(int port) throws Exception {
        serverSocket = new ServerSocket(port);
        running = true;
        new Thread(this).start();
        System.out.println("[SERVER] Started on port " + port);
    }

    // stops the server 
    @Override
    public void stop() throws Exception {
        running = false;
        if (serverSocket != null && !serverSocket.isClosed()) {
            serverSocket.close();
        }
        clientPool.shutdownNow();
        System.out.println("[SERVER] Stopped.");
    }

    // Main server loop, accepts clients
    @Override
    public void run() {
        try {
            database.load(); // Load persistent data
            System.out.println("[SERVER] Database loaded.");

            while (running) {
                Socket clientSocket = serverSocket.accept();
                clientPool.submit(new ClientHandler(clientSocket, database, serverSide, userService, null));
                System.out.println("[SERVER] Client connected.");
            }
        } catch (Exception e) {
            if (running) {
                e.printStackTrace();
            } else {
                System.out.println("[SERVER] Shutdown detected.");
            }                
        }
    }

    public static void main(String[] args) {
        try {
            Database db = new Database();
            UserService userService = new UserService();
            ServerSide serverSide = new ServerSide(db);

            Server server = new Server(db, serverSide, userService);
            server.start(5555);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
}
