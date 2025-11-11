package models;

import interfaces.ISeatIdentifier;

public class SeatIdentifier implements ISeatIdentifier {
    private String seatId;
    private String category;

    public SeatIdentifier(String seatId, String category) {
        this.seatId = seatId;
        this.category = category;
    }

    public String getSeatId() { return seatId; }
    public String getCategory() { return category; }
}
