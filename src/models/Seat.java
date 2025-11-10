package models;

import interfaces.ISeat;
import java.io.Serializable;

/**
 * Seat
 *
 * Represents a single seat in a seating chart with category and status.
 * 
 * @author Charles C (chin134)
 *
 * @lab L21
 *
 * @date Nov 10 2025
 */

public class Seat implements Serializable, ISeat {

    private String id; // Unique ID for this seat (e.g., "A10")
    private String label; // Label shown in the UI
    private String category; // Category (e.g., STANDARD, PREMIUM)
    private int row; // Row index
    private int col; // Column index
    private String status; // Current seat state (AVAILABLE, RESERVED, etc.)

    // Empty constructor
    public Seat() {
    }

    // Constructor that sets everything up at once
    public Seat(String id, String label, String category, int row, int col, String status) {
        this.id = id;
        this.label = label;
        this.category = category;
        this.row = row;
        this.col = col;
        this.status = status;
    }

    // Get seat ID
    public String getId() {
        return id;
    }

    // Set seat ID
    public void setId(String id) {
        this.id = id;
    }

    // Get label to display in the UI
    public String getLabel() {
        return label;
    }

    // Set label for UI rendering
    public void setLabel(String label) {
        this.label = label;
    }

    // Get seat category for pricing/rules
    public String getCategory() {
        return category;
    }

    // Set seat category (affects price/availability rules)
    public void setCategory(String category) {
        this.category = category;
    }

    // Get row index for grid layouts
    public int getRow() {
        return row;
    }

    // Set row index to position the seat
    public void setRow(int row) {
        this.row = row;
    }

    // Get column index for grid layouts
    public int getCol() {
        return col;
    }

    // Set column index to position the seat
    public void setCol(int col) {
        this.col = col;
    }

    // Get current seat status
    public String getStatus() {
        return status;
    }

    // Set current seat status (booking/cancel updates this)
    public void setStatus(String status) {
        this.status = status;
    }
}
