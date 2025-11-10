package models;

public class SeatIdentifier {
    private String seatId;
    private String category;

    public SeatIdentifier(String seatId, String category) {
        this.seatId = seatId;
        this.category = category;
    }

    public String getSeatId() { return seatId; }
    public String getCategory() { return category; }
}
