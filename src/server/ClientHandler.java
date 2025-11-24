package server;

import database.Database;
import interfaces.IClientHandler;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

/**
 * ClientHandler
 * Handles one client connection.
 * Works in tandem with database class. 
 * List of supported commands:
 * GET_AVAILABLE <timeslotId>
 * BOOK <userId> <timeslotId> <seat1,seat2,...>
 * CANCEL <reservationId>
 * EXIT
 *
 * 
 * @author Srishti Shenoy (shenoy21)
 * @version 2025-11-22
 */

public class ClientHandler implements IClientHandler, Runnable {

    private Database database;
    private final Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
            out.println("CONNECTED");

            String line;
            while ((line = in.readLine()) != null) {
                String response = handleCommand(line.trim()); //calls handling function defined below to evaulate input command from client
                out.println(response);
            }

        } catch (Exception e) {
            System.out.println("[SERVER] Client disconnected.");
        }
    }

    // Parses and handles client text commands
    @Override
    private String handleCommand(String msg) {
        try {
            String[] parts = msg.split(" ");
            String command = parts[0].toUpperCase();

            switch (command) {

                case "GET_AVAILABLE": {
                    if (parts.length < 2) return "ERROR: Missing timeslot ID";
                    UUID timeslotId = UUID.fromString(parts[1]);

                    List<?> seats = database.getAvailableSeats(timeslotId);
                    return "AVAILABLE " + seats.size();
                }

                case "BOOK": {
                    if (parts.length < 4) return "ERROR: Missing parameters";
                    UUID userId = UUID.fromString(parts[1]);
                    UUID timeslotId = UUID.fromString(parts[2]);
                    List<String> seatIds = Arrays.asList(parts[3].split(","));
                    var reservation = database.bookSeats(userId, timeslotId, seatIds);
                    if (reservation == null) return "ERROR: Could not book seats";
                    database.save(); // persisting in file i/o
                    return "BOOKED " + reservation.getId();
                }

                case "CANCEL": {
                    if (parts.length < 2) return "ERROR: Missing reservationId";
                    UUID reservationId = UUID.fromString(parts[1]);

                    boolean ok = database.cancelReservation(reservationId);
                    if (!ok) return "ERROR: Cannot cancel";

                    database.save();
                    return "CANCELLED";
                }

                case "EXIT":
                    return "Thank you. Bye!";
            }

            return "ERROR: Unknown command";

        } catch (Exception e) {
            e.printStackTrace();
            return "ERROR " + e.getMessage();
        }
    }
}
