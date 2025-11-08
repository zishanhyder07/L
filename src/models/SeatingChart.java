package models;

import java.io.Serializable;
import java.util.*;

/**
 * SeatingChart
 *
 * Represents a collection of seats in a 2D grid layout.
 * @author Charles C
 *
 */

public class SeatingChart implements Serializable {
    private UUID id; //Unique ID for this seating chart
    private String layoutType; //Layout style (e.g., GRID, TABLES)
    private Seat[][] seats; //2D array of seats (null = no seat/aisle)
    private String name; //Display name
    private int rows; //Number of rows
    private int cols; //Number of columns per row

    //Empty constructor
    public SeatingChart() {
        this.seats = new Seat[0][0];
        this.rows = 0;
        this.cols = 0;
    }

    //Constructor that sets up a seating chart with given dimensions
    public SeatingChart(UUID id, String layoutType, int rows, int cols, String name) {
        this.id = id;
        this.layoutType = layoutType;
        this.rows = rows;
        this.cols = cols;
        this.seats = new Seat[rows][cols];
        this.name = name;
    }
    
    public static SeatingChart createLoebPlayhouse() {
        SeatingChart chart = new SeatingChart(UUID.randomUUID(), "LOEB_PLAYHOUSE", 26, 31, "Loeb Playhouse Main Floor");
        String[] rowLabels = {"A","B","C","D","E","F","G","H","J","K","L","M","N","O","P","Q","R","S","T","U","V","W","X","Y","Z"};
        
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
    
    private static List<String> getLoebRowConfiguration(String row) {
        Map<String, String[]> rowConfigs = new HashMap<>();
        
        // Row configurations from A to Z
        rowConfigs.put("A", new String[]{"111","109","107","105","103","101","AISLE3","7","6","5","4","3","2","1","AISLE2","102","104","106","108","110","112"});
        rowConfigs.put("B", new String[]{"111","109","107","105","103","101","AISLE3","8","7","6","5","4","3","2","1","AISLE2","102","104","106","108","110","112"});
        rowConfigs.put("C", new String[]{"111","109","107","105","103","101","AISLE3","8","7","6","5","4","3","2","1","AISLE2","102","104","106","108","110","112"});
        
        rowConfigs.put("D", new String[]{"113","111","109","107","105","103","101","AISLE3","8","7","6","5","4","3","2","1","AISLE2","102","104","106","108","110","112","114"});
        rowConfigs.put("E", new String[]{"113","111","109","107","105","103","101","AISLE3","9","8","7","6","5","4","3","2","1","AISLE2","102","104","106","108","110","112","114"});
        rowConfigs.put("F", new String[]{"113","111","109","107","105","103","101","AISLE3","9","8","7","6","5","4","3","2","1","AISLE2","102","104","106","108","110","112","114"});
        
        rowConfigs.put("G", new String[]{"115","113","111","109","107","105","103","101","AISLE3","9","8","7","6","5","4","3","2","1","AISLE2","102","104","106","108","110","112","114","116"});
        rowConfigs.put("H", new String[]{"115","113","111","109","107","105","103","101","AISLE3","10","9","8","7","6","5","4","3","2","1","AISLE2","102","104","106","108","110","112","114","116"});
        rowConfigs.put("J", new String[]{"115","113","111","109","107","105","103","101","AISLE3","10","9","8","7","6","5","4","3","2","1","AISLE2","102","104","106","108","110","112","114","116"});
        rowConfigs.put("K", new String[]{"115","113","111","109","107","105","103","101","AISLE3","10","9","8","7","6","5","4","3","2","1","AISLE2","102","104","106","108","110","112","114","116"});
        
        rowConfigs.put("L", new String[]{"117","115","113","111","109","107","105","103","101","AISLE3","11","10","9","8","7","6","5","4","3","2","1","AISLE2","102","104","106","108","110","112","114","116","118"});
        rowConfigs.put("M", new String[]{"117","115","113","111","109","107","105","103","101","AISLE3","11","10","9","8","7","6","5","4","3","2","1","AISLE2","102","104","106","108","110","112","114","116","118"});
        rowConfigs.put("N", new String[]{"117","115","113","111","109","107","105","103","101","AISLE3","11","10","9","8","7","6","5","4","3","2","1","AISLE2","102","104","106","108","110","112","114","116","118"});
        rowConfigs.put("O", new String[]{"117","115","113","111","109","107","105","103","101","AISLE3","11","10","9","8","7","6","5","4","3","2","1","AISLE2","102","104","106","108","110","112","114","116","118"});
        
        rowConfigs.put("P", new String[]{"119","117","115","113","111","109","107","105","103","101","AISLE3","12","11","10","9","8","7","6","5","4","3","2","1","AISLE2","102","104","106","108","110","112","114","116","118","120"});
        rowConfigs.put("Q", new String[]{"119","117","115","113","111","109","107","105","103","101","AISLE3","12","11","10","9","8","7","6","5","4","3","2","1","AISLE2","102","104","106","108","110","112","114","116","118","120"});
        
        rowConfigs.put("R", new String[]{"121","119","117","115","113","111","109","107","105","103","101","AISLE3","12","11","10","9","8","7","6","5","4","3","2","1","AISLE2","102","104","106","108","110","112","114","116","118","120","122"});
        rowConfigs.put("S", new String[]{"119","117","115","113","111","109","107","105","103","101","AISLE3","13","12","11","10","9","8","7","6","5","4","3","2","1","AISLE2","102","104","106","108","110","112","114","116","118","120"});
        rowConfigs.put("T", new String[]{"119","117","115","113","111","109","107","105","103","101","AISLE3","13","12","11","10","9","8","7","6","5","4","3","2","1","AISLE2","102","104","106","108","110","112","112","114","116","118","120"});
        
        rowConfigs.put("U", new String[]{"117","115","113","111","109","107","105","103","101","AISLE3","accessibility4","accessibility3","accessibility2","accessibility1","AISLE2","102","104","106","108","110","112","114","116","118"});
        rowConfigs.put("V", new String[]{"117","115","113","111","109","107","105","103","101","AISLE3","AISLE2","102","104","106","108","110","112","114","116","118"});
        rowConfigs.put("W", new String[]{"117","115","113","111","109","107","105","103","101","AISLE3","AISLE2","102","104","106","108","110","112","114","116"});
        rowConfigs.put("X", new String[]{"115","113","111","109","107","105","103","101","AISLE3","AISLE2","102","104","106","108","110","112","114","116"});
        
        rowConfigs.put("Y", new String[]{"115","113","111","109","107","105","103","101","AISLE3","AISLE2","accessibility102","accessibility104","110","112","114","116"});
        rowConfigs.put("Z", new String[]{"115","113","111","109","107","105","103","101","AISLE3","AISLE2","110","112","114","116"});
        
        return Arrays.asList(rowConfigs.getOrDefault(row, new String[0]));
    }

    //Get chart ID
    public UUID getId() {
        return id;
    }

    //Set chart ID
    public void setId(UUID id) {
        this.id = id;
    }

    //Get layout type
    public String getLayoutType() {
        return layoutType;
    }

    //Set layout type
    public void setLayoutType(String layoutType) {
        this.layoutType = layoutType;
    }

    //Get the 2D seat array
    public Seat[][] getSeats() {
        return seats;
    }

    //Set the 2D seat array
    public void setSeats(Seat[][] seats) {
        this.seats = seats;
        if (seats != null) {
            this.rows = seats.length;
            this.cols = seats.length > 0 ? seats[0].length : 0;
        }
    }

    //Get display name
    public String getName() {
        return name;
    }

    //Set display name
    public void setName(String name) {
        this.name = name;
    }

    //Get number of rows
    public int getRows() {
        return rows;
    }

    //Get number of columns
    public int getCols() {
        return cols;
    }

    //Add a seat at a specific position
    public void setSeat(int row, int col, Seat seat) {
        if (row >= 0 && row < rows && col >= 0 && col < cols) {
            seats[row][col] = seat;
        }
    }

    //Get a seat at a specific position (returns null if no seat or out of bounds)
    public Seat getSeat(int row, int col) {
        if (row >= 0 && row < rows && col >= 0 && col < cols) {
            return seats[row][col];
        }
        return null;
    }

    //Find a seat by its ID (like "A1")
    public Seat findSeatById(String seatId) {
        if (seatId == null) return null;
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

    //Grab only the seats that are currently available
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
