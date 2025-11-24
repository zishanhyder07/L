package models;

import interfaces.ISeatingChart;
import java.io.Serializable;
import java.util.*;

/**
 * SeatingChart
 *
 * Represents a collection of seats in a 2D grid layout.
 * 
 * @author Charles C (chin134), L21
 *
 *
 * @version Nov 10 2025
 */

public class SeatingChart implements Serializable, ISeatingChart {
    private UUID id; // Unique ID for this seating chart
    private String layoutType; // Layout style (e.g., GRID, TABLES)
    private Seat[][] seats; // 2D array of seats (null = no seat/aisle)
    private String name; // Display name
    private int rows; // Number of rows
    private int cols; // Number of columns per row

    // Empty constructor
    public SeatingChart() {
        this.seats = new Seat[0][0];
        this.rows = 0;
        this.cols = 0;
    }

    // Constructor that sets up a seating chart with given dimensions
    public SeatingChart(UUID id, String layoutType, int rows, int cols, String name) {
        this.id = id;
        this.layoutType = layoutType;
        this.rows = rows;
        this.cols = cols;
        this.seats = new Seat[rows][cols];
        this.name = name;
    }

    //Set a seat at a specific row/column
    public static SeatingChart createLoebPlayhouse() {
        SeatingChart chart = new SeatingChart(UUID.randomUUID(), "LOEB_PLAYHOUSE", 26, 31, "Loeb Playhouse Main Floor");
        String[] rowLabels =
                { "A", "B", "C", "D", "E", "F", "G", "H", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S",
                 "T", "U", "V", "W", "X", "Y", "Z" };

        for (int row = 0; row < rowLabels.length; row++) {
            String rowLabel = rowLabels[row];
            List<String> seatNumbers = getLoebRowConfiguration(rowLabel);

            for (int col = 0; col < seatNumbers.size(); col++) {
                String seatNum = seatNumbers.get(col);
                if (!seatNum.equals("AISLE2") && !seatNum.equals("AISLE3")) {
                    Seat seat = new Seat();
                    seat.setId(rowLabel + seatNum);
                    seat.setStatus("AVAILABLE");
                    seat.setCategory(seatNum.startsWith("accessibility") ? "ACCESSIBLE" : "STANDARD");
                    chart.setSeat(row, col, seat);
                }
            }
        }

        return chart;
    }

    // Same thing as above but for balcony
    public static SeatingChart createLoebPlayhouseBalcony() {
        SeatingChart chart = new SeatingChart(UUID.randomUUID(), "LOEB_PLAYHOUSE_BALCONY", 13, 43,
                "Loeb Playhouse Balcony");
        String[] rowLabels = { "AA", "BB", "CC", "DD", "EE", "FF", "GG", "HH", "JJ", "KK", "LL", "MM", "NN" };

        for (int row = 0; row < rowLabels.length; row++) {
            String rowLabel = rowLabels[row];
            List<String> seatNumbers = getLoebBalconyRowConfiguration(rowLabel);

            for (int col = 0; col < seatNumbers.size(); col++) {
                String seatNum = seatNumbers.get(col);
                if (!seatNum.equals("AISLE2") && !seatNum.equals("AISLE3")) {
                    Seat seat = new Seat();
                    seat.setId(rowLabel + seatNum);
                    seat.setStatus("AVAILABLE");
                    seat.setCategory("BALCONY"); //All balcony seats marked as BALCONY category
                    chart.setSeat(row, col, seat);
                }
            }
        }

        return chart;
    }

    // Helper method to get row configuration for Loeb Playhouse main floor
    private static List<String> getLoebRowConfiguration(String row) {
        String[] rowLabels = { "A", "B", "C", "D", "E", "F", "G", "H", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S",
                "T", "U", "V", "W", "X", "Y", "Z" };
        String[][] rowConfigs = new String[][] {
                {
                        "111", "109", "107", "105", "103", "101", "AISLE3",
                        "7", "6", "5", "4", "3", "2", "1", "AISLE2",
                        "102", "104", "106", "108", "110", "112"
                }, // A
                {
                        "111", "109", "107", "105", "103", "101", "AISLE3",
                        "8", "7", "6", "5", "4", "3", "2", "1", "AISLE2",
                        "102", "104", "106", "108", "110", "112"
                }, //B
                {       "111", "109", "107", "105", "103", "101", "AISLE3",
                        "8", "7", "6", "5", "4", "3", "2", "1", "AISLE2",
                        "102", "104", "106", "108", "110", "112"
                }, //C
                {       "113", "111", "109", "107", "105", "103", "101", "AISLE3",
                        "8", "7", "6", "5", "4", "3", "2", "1", "AISLE2",
                        "102", "104", "106", "108", "110", "112", "114"
                }, //D
                {       "113", "111", "109", "107", "105", "103", "101", "AISLE3",
                        "9", "8", "7", "6", "5", "4", "3", "2", "1", "AISLE2",
                        "102", "104", "106", "108", "110", "112", "114"
                }, //E
                {      "113", "111", "109", "107", "105", "103", "101", "AISLE3",
                        "9", "8", "7", "6", "5", "4", "3", "2", "1", "AISLE2",
                        "102", "104", "106", "108", "110", "112", "114"
                }, //F
                {      "115", "113", "111", "109", "107", "105", "103", "101", "AISLE3",
                        "9", "8", "7", "6", "5", "4", "3", "2", "1",
                        "AISLE2", "102", "104", "106", "108", "110", "112", "114", "116"
                }, //G
                {      "115", "113", "111", "109", "107", "105", "103", "101", "AISLE3",
                        "10", "9", "8", "7", "6", "5", "4", "3", "2", "1", "AISLE2",
                        "102", "104", "106", "108", "110", "112", "114", "116"
                }, //H
                {      "115", "113", "111", "109", "107", "105", "103", "101", "AISLE3",
                        "10", "9", "8", "7", "6", "5", "4", "3", "2", "1", "AISLE2",
                        "102", "104", "106", "108", "110", "112", "114", "116"
                }, //J
                {      "115", "113", "111", "109", "107", "105", "103", "101", "AISLE3",
                        "10", "9", "8", "7", "6", "5", "4", "3", "2", "1", "AISLE2",
                        "102", "104", "106", "108", "110", "112", "114", "116"
                }, //K
                {       "117", "115", "113", "111", "109", "107", "105", "103", "101", "AISLE3",
                        "11", "10", "9", "8", "7", "6", "5", "4", "3", "2", "1", "AISLE2",
                        "102", "104", "106", "108", "110", "112", "114", "116", "118"
                }, //L
                {       "117", "115", "113", "111", "109", "107", "105", "103", "101", "AISLE3",
                        "11", "10", "9", "8", "7", "6", "5", "4", "3", "2", "1", "AISLE2",
                        "102", "104", "106", "108", "110", "112", "114", "116", "118"
                }, //M
                {       "117", "115", "113", "111", "109", "107", "105", "103", "101", "AISLE3",
                        "11", "10", "9", "8", "7", "6", "5", "4", "3", "2", "1", "AISLE2",
                        "102", "104", "106", "108", "110", "112", "114", "116", "118"
                }, //N
                {       "117", "115", "113", "111", "109", "107", "105", "103", "101", "AISLE3",
                        "11", "10", "9", "8", "7", "6", "5", "4", "3", "2", "1", "AISLE2",
                        "102", "104", "106", "108", "110", "112", "114", "116", "118"
                }, //O
                {       "119", "117", "115", "113", "111", "109", "107", "105", "103", "101", "AISLE3",
                        "12", "11", "10", "9", "8", "7", "6", "5", "4", "3", "2", "1", "AISLE2",
                        "102", "104", "106", "108", "110", "112", "114", "116", "118", "120"
                }, //P
                {       "119", "117", "115", "113", "111", "109", "107", "105", "103", "101", "AISLE3",
                        "12", "11", "10", "9", "8", "7", "6", "5", "4", "3", "2", "1", "AISLE2",
                        "102", "104", "106", "108", "110", "112", "114", "116", "118", "120"
                }, //Q
                {       "121", "119", "117", "115", "113", "111", "109", "107", "105", "103", "101", "AISLE3",
                        "12", "11", "10", "9", "8", "7", "6", "5", "4", "3", "2", "1", "AISLE2",
                        "102", "104", "106", "108", "110", "112", "114", "116", "118", "120", "122"
                }, //R
                {       "119", "117", "115", "113", "111", "109", "107", "105", "103", "101", "AISLE3",
                        "13", "12", "11", "10", "9", "8", "7", "6", "5", "4", "3", "2", "1", "AISLE2",
                        "102", "104", "106", "108", "110", "112", "114", "116", "118", "120"
                }, //S
                {       "119", "117", "115", "113", "111", "109", "107", "105", "103", "101", "AISLE3",
                        "13", "12", "11", "10", "9", "8", "7", "6", "5", "4", "3", "2", "1", "AISLE2",
                        "102", "104", "106", "108", "110", "112", "112", "114", "116", "118", "120"
                }, //T
                {       "117", "115", "113", "111", "109", "107", "105", "103", "101", "AISLE3",
                        "accessibility4", "accessibility3", "accessibility2", "accessibility1", "AISLE2",
                        "102", "104", "106", "108", "110", "112", "114", "116", "118"
                }, //U
                {       "117", "115", "113", "111", "109", "107", "105", "103", "101", "AISLE3",
                        "AISLE2", "102", "104", "106", "108", "110", "112", "114", "116", "118"
                }, //V
                {       "117", "115", "113", "111", "109", "107", "105", "103", "101", "AISLE3", "AISLE2", "102", "104",
                        "106", "108", "110", "112", "114", "116"
                }, //W
                {       "115", "113", "111", "109", "107", "105", "103", "101", "AISLE3",
                        "AISLE2", "102", "104", "106", "108", "110", "112", "114", "116" }, //X
                {       "115", "113", "111", "109", "107", "105", "103", "101", "AISLE3",
                        "AISLE2", "accessibility102", "accessibility104", "110", "112", "114", "116"
                }, //Y
                {       "115", "113", "111", "109", "107", "105", "103", "101", "AISLE3",
                        "AISLE2", "110", "112", "114", "116"
                } //Z
        };

        // Find the matching row configuration
        for (int i = 0; i < rowLabels.length; i++) {
            if (rowLabels[i].equals(row)) {
                return Arrays.asList(rowConfigs[i]);
            }
        }

        // Return empty array if row not found
        return Arrays.asList(new String[0]);
    }

    // Helper method to get row configuration for Loeb Playhouse balcony
    private static List<String> getLoebBalconyRowConfiguration(String row) {
        String[] rowLabels = { "AA", "BB", "CC", "DD", "EE", "FF", "GG", "HH", "JJ", "KK", "LL", "MM", "NN" };
        String[][] rowConfigs = {
                { "125", "123", "121", "119", "117", "115", "113", "111", "109", "107",
                        "105", "103", "101", "AISLE3", "14", "13", "12", "11", "10", "9",
                        "8", "7", "6", "5", "4", "3", "2", "1", "AISLE2", "102", "104",
                        "106", "108", "110", "112", "114", "116", "118", "120", "122", "124",
                        "126" }, //AA
                { "125", "123", "121", "119", "117", "115", "113", "111", "109", "107",
                        "105", "103", "101", "AISLE3", "14", "13", "12", "11", "10", "9",
                        "8", "7", "6", "5", "4", "3", "2", "1", "AISLE2", "102", "104",
                        "106", "108", "110", "112", "114", "116", "118", "120", "122", "124",
                        "126" }, //BB
                { "125", "123", "121", "119", "117", "115", "113", "111", "109", "107",
                        "105", "103", "101", "AISLE3", "14", "13", "12", "11", "10", "9",
                        "8", "7", "6", "5", "4", "3", "2", "1", "AISLE2", "102", "104",
                        "106", "108", "110", "112", "114", "116", "118", "120", "122", "124",
                        "126" }, //CC
                { "125", "123", "121", "119", "117", "115", "113", "111", "109", "107",
                        "105", "103", "101", "AISLE3", "14", "13", "12", "11", "10", "9",
                        "8", "7", "6", "5", "4", "3", "2", "1", "AISLE2", "102", "104",
                        "106", "108", "110", "112", "114", "116", "118", "120", "122", "124",
                        "126" }, //DD
                { "123", "121", "119", "117", "115", "113", "111", "109", "107", "105",
                        "103", "101", "AISLE3", "13", "12", "11", "10", "9", "8", "7", "6",
                        "5", "4", "3", "2", "1", "AISLE2", "102", "104", "106", "108", "110",
                        "112", "114", "116", "118", "120", "122", "124" }, //EE
                { "123", "121", "119", "117", "115", "113", "111", "109", "107", "105",
                        "103", "101", "AISLE3", "13", "12", "11", "10", "9", "8", "7", "6",
                        "5", "4", "3", "2", "1", "AISLE2", "102", "104", "106", "108", "110",
                        "112", "114" }, //FF
                { "111", "109", "107", "105", "103", "AISLE3", "11", "10", "9", "8", "7",
                        "6", "5", "4", "3", "2", "1", "AISLE2", "102", "104", "106", "108", "110" }, //GG
                { "111", "109", "107", "105", "103", "AISLE3", "11", "10", "9", "8", "7",
                        "6", "5", "4", "3", "2", "1", "AISLE2", "102", "104", "106", "108", "110" }, //HH
                { "111", "109", "107", "105", "103", "AISLE3", "12", "11", "10", "9", "8",
                        "7", "6", "5", "4", "3", "2", "1", "AISLE2", "102", "104", "106", "108" }, //JJ
                { "111", "109", "107", "105", "103", "AISLE3", "11", "10", "9", "8", "7",
                        "6", "5", "4", "3", "2", "1", "AISLE2", "102", "104", "106", "108" }, //KK
                { "111", "109", "107", "105", "103", "AISLE3", "12", "11", "10", "9", "8",
                        "7", "6", "5", "4", "3", "2", "1", "AISLE2", "102", "104", "106" }, //LL
                { "113", "111", "109", "107", "105", "103", "101", "AISLE3", "10", "9", "8",
                        "7", "6", "5", "4", "3", "2", "1", "AISLE2", "102", "104", "106", "108",
                        "110", "112", "114" }, //MM
                { "113", "111", "109", "107", "105", "103", "AISLE3", "14", "12", "11", "10",
                        "9", "8", "7", "6", "5", "4", "3", "2", "1", "AISLE2", "102", "104",
                        "106", "108", "110", "112", "114" } //NN
        };


        // Find the matching row configuration
        for (int i = 0; i < rowLabels.length; i++) {
            if (rowLabels[i].equals(row)) {
                return Arrays.asList(rowConfigs[i]);
            }
        }

        // Return empty array if row not found
        return Arrays.asList(new String[0]);
    }

    // Get chart ID
    public UUID getId() {
        return id;
    }

    // Set chart ID
    public void setId(UUID id) {
        this.id = id;
    }

    // Get layout type
    public String getLayoutType() {
        return layoutType;
    }

    // Set layout type
    public void setLayoutType(String layoutType) {
        this.layoutType = layoutType;
    }

    // Get the 2D seat array
    public Seat[][] getSeats() {
        return seats;
    }

    // Set the 2D seat array
    public void setSeats(Seat[][] seats) {
        this.seats = seats;
        if (seats != null) {
            this.rows = seats.length;
            this.cols = seats.length > 0 ? seats[0].length : 0;
        }
    }

    // Get display name
    public String getName() {
        return name;
    }

    // Set display name
    public void setName(String name) {
        this.name = name;
    }

    // Get number of rows
    public int getRows() {
        return rows;
    }

    // Get number of columns
    public int getCols() {
        return cols;
    }

    // Add a seat at a specific position
    public void setSeat(int row, int col, Seat seat) {
        if (row >= 0 && row < rows && col >= 0 && col < cols) {
            seats[row][col] = seat;
        }
    }

    // Get a seat at a specific position (returns null if no seat or out of bounds)
    public Seat getSeat(int row, int col) {
        if (row >= 0 && row < rows && col >= 0 && col < cols) {
            return seats[row][col];
        }
        return null;
    }

    // Find a seat by its ID (like "A1")
    public Seat findSeatById(String seatId) {
        if (seatId == null)
            return null;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                Seat seat = seats[r][c];
                if (seat != null && seatId.equals(seat.getId())) {
                    return seat;
                }
            }
        }
        return null;
    }

    // Grab only the seats that are currently available
    public List<Seat> getAvailableSeats() {
        List<Seat> list = new ArrayList<>();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                Seat seat = seats[r][c];
                if (seat != null && "AVAILABLE".equals(seat.getStatus())) {
                    list.add(seat);
                }
            }
        }
        return list;
    }
}
