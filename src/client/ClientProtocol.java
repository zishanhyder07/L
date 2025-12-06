package client;

import java.util.List;
import java.util.UUID;

/**
 * Utility class that builds simple text commands
 * sent from the client to the server.
 * @author Sneha Manjunath (manjun12)
 * @version 2025-11-22
 */
public class ClientProtocol {

    /** Command for user login. */
    public static String login(String user, String pass) {
        return "LOGIN " + user + " " + pass;
    }

    /** Command for user registration. */
    public static String register(String user, String pass) {
        return "REGISTER " + user + " " + pass;
    }

    /** Request the list of shows. */
    public static String getShows() {
        return "GET_SHOWS ";
    }

    /** Request seat info for a specific show. */
    public static String getSeats(UUID timeslotId) {
        return "GET_SEATS " + timeslotId;
    }

    /** Attempt to reserve a seat. */
    public static String reserve(UUID userId, UUID timeslotId, List<String> seatIds) {
        String seats = String.join(",", seatIds);
        return "RESERVE " + userId + " " + timeslotId + " " + seats;
    }

    //** Cancel a booking. */
    public static String cancel(UUID reservation) {
        return "CANCEL " + reservation; 
    }

    /** Admin command to create a new show. */
    public static String adminCreateShow(String name, String date, String time, int chartId) {
        return "ADMIN_CREATE_SHOW " + name + " " + date + " " + time + " " + chartId;
    }

}

