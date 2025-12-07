package client.gui;

import models.SeatingChart;
import models.Seat;

import javax.swing.*;
import java.awt.*;
import java.util.*;

/**
 * SeatingChartPanel - Visual representation of the seating chart
 *
 * Displays seats in a grid layout with color-coding for status and category.
 * Handles seat selection/deselection with click events.
 *
 * @author Charles C (chin134), L21
 * @version December 5, 2025
 */
public class SeatingChartPanel extends JPanel {
    private SeatingChart seatingChart;
    private JButton[][] seatButtons;
    private boolean[][] selectedSeats;
    private SeatSelectionListener selectionListener;
    
    // Pricing map: category -> price
    private Map<String, Double> categoryPrices = new HashMap<>();
    
    // Seat button size
    private static final int SEAT_BUTTON_SIZE = 30;
    private static final int SEAT_BUTTON_WIDTH_ACCESSIBLE = 45; // 1.5x wider
    private static final int PADDING = 5;
    private static final int ROW_LABEL_WIDTH = 40;
    private static final int COLUMN_HEADER_HEIGHT = 30;
    
    /**
     * Interface for seat selection callbacks
     */
    public interface SeatSelectionListener {
        void onSeatSelected(String seatId);
        void onSeatDeselected(String seatId);
    }
    
    /**
     * Constructor - Initialize with a seating chart
     */
    public SeatingChartPanel(SeatingChart seatingChart) {
        this.seatingChart = seatingChart;
        
        // Initialize 2D arrays based on seating chart dimensions
        if (seatingChart != null) {
            this.seatButtons = new JButton[seatingChart.getRows()][seatingChart.getCols()];
            this.selectedSeats = new boolean[seatingChart.getRows()][seatingChart.getCols()];
        }
        
        // Initialize default pricing
        initializePricing();
        
        // Set layout and background
        setLayout(null); // Use absolute positioning
        setBackground(new Color(240, 240, 240));
        
        // Create the seat buttons
        if (seatingChart != null) {
            createSeatButtons();
        }
        
        // Calculate preferred size
        updatePreferredSize();
    }
    
    /**
     * Initialize pricing for different seat categories
     */
    private void initializePricing() {
        categoryPrices.put("STANDARD", 10.0);
        categoryPrices.put("PREMIUM", 15.0);
        categoryPrices.put("BALCONY", 12.0);
        categoryPrices.put("ACCESSIBLE", 10.0);
    }
    
    /**
     * Create buttons for all seats in the seating chart
     */
    private void createSeatButtons() {
        int x = ROW_LABEL_WIDTH + PADDING;
        int y = COLUMN_HEADER_HEIGHT + PADDING;
        
        for (int row = 0; row < seatingChart.getRows(); row++) {
            int rowY = y + (row * (SEAT_BUTTON_SIZE + PADDING));
            int columnX = PADDING;
            
            for (int col = 0; col < seatingChart.getCols(); col++) {
                Seat seat = seatingChart.getSeat(row, col);
                
                // Skip null seats (aisles)
                if (seat == null) {
                    columnX += SEAT_BUTTON_SIZE + PADDING;
                    continue;
                }
                
                // Create button for this seat
                JButton seatButton = createSeatButton(seat, row, col, columnX + ROW_LABEL_WIDTH, rowY);
                seatButtons[row][col] = seatButton;
                add(seatButton);
                
                // Advance column position - accessible seats are wider
                int seatWidth = "ACCESSIBLE".equals(seat.getCategory()) ? SEAT_BUTTON_WIDTH_ACCESSIBLE : SEAT_BUTTON_SIZE;
                columnX += seatWidth + PADDING;
            }
        }
    }
    
    /**
     * Create a single seat button
     */
    private JButton createSeatButton(Seat seat, int row, int col, int x, int y) {
        JButton button = new JButton();
        
        // Make accessible seats 1.25x wider
        int buttonWidth = "ACCESSIBLE".equals(seat.getCategory()) ? SEAT_BUTTON_WIDTH_ACCESSIBLE : SEAT_BUTTON_SIZE;
        button.setBounds(x, y, buttonWidth, SEAT_BUTTON_SIZE);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.PLAIN, 8));
        button.setText(seat.getId());
        
        // Set initial colors based on status
        updateSeatButtonAppearance(button, seat, row, col);
        
        // Add click listener with row/col coordinates
        final int seatRow = row;
        final int seatCol = col;
        button.addActionListener(e -> toggleSeatSelection(seatRow, seatCol));
        
        // Add tooltip with seat info
        button.setToolTipText(String.format("%s - %s (%s)", 
            seat.getId(), 
            seat.getCategory(),
            String.format("$%.2f", categoryPrices.getOrDefault(seat.getCategory(), 10.0))));
        
        return button;
    }
    
    /**
     * Update button appearance based on seat status
     */
    private void updateSeatButtonAppearance(JButton button, Seat seat, int row, int col) {
        Color bgColor;
        Color fgColor;
        
        if (selectedSeats[row][col]) {
            // Selected seats
            bgColor = new Color(50, 150, 50); // Green
            fgColor = Color.WHITE;
        } else if ("AVAILABLE".equals(seat.getStatus())) {
            // Available seats
            bgColor = new Color(200, 200, 200); // Light gray
            fgColor = Color.BLACK;
        } else if ("BOOKED".equals(seat.getStatus())) {
            // Booked seats
            bgColor = new Color(150, 150, 150); // Dark gray
            fgColor = Color.WHITE;
        } else if ("LOCKED".equals(seat.getStatus())) {
            // Locked/blocked seats
            bgColor = new Color(200, 50, 50); // Red
            fgColor = Color.WHITE;
        } else {
            // Default
            bgColor = Color.LIGHT_GRAY;
            fgColor = Color.BLACK;
        }
        
        button.setBackground(bgColor);
        button.setForeground(fgColor);
        button.setOpaque(true);
        button.setEnabled("AVAILABLE".equals(seat.getStatus()));
    }
    
    /**
     * Toggle seat selection on/off
     */
    private void toggleSeatSelection(int row, int col) {
        Seat seat = seatingChart.getSeat(row, col);
        if (seat == null || !"AVAILABLE".equals(seat.getStatus())) {
            return;
        }
        
        JButton button = seatButtons[row][col];
        if (button == null) {
            return;
        }
        
        if (selectedSeats[row][col]) {
            // Deselect
            selectedSeats[row][col] = false;
            if (selectionListener != null) {
                selectionListener.onSeatDeselected(seat.getId());
            }
        } else {
            // Select
            selectedSeats[row][col] = true;
            if (selectionListener != null) {
                selectionListener.onSeatSelected(seat.getId());
            }
        }
        
        updateSeatButtonAppearance(button, seat, row, col);
    }
    
    /**
     * Get all currently selected seats
     */
    public Set<String> getSelectedSeats() {
        Set<String> selectedSeatIds = new HashSet<>();
        for (int row = 0; row < selectedSeats.length; row++) {
            for (int col = 0; col < selectedSeats[row].length; col++) {
                if (selectedSeats[row][col]) {
                    Seat seat = seatingChart.getSeat(row, col);
                    if (seat != null) {
                        selectedSeatIds.add(seat.getId());
                    }
                }
            }
        }
        return selectedSeatIds;
    }
    
    /**
     * Clear all selections
     */
    public void clearSelection() {
        // Iterate through all seats and update button appearance if selected
        for (int row = 0; row < selectedSeats.length; row++) {
            for (int col = 0; col < selectedSeats[row].length; col++) {
                if (selectedSeats[row][col]) {
                    // Mark as deselected first
                    selectedSeats[row][col] = false;
                    
                    // Then update appearance
                    Seat seat = seatingChart.getSeat(row, col);
                    JButton button = seatButtons[row][col];
                    if (seat != null && button != null) {
                        updateSeatButtonAppearance(button, seat, row, col);
                    }
                }
            }
        }
    }
    
    /**
     * Get total price for selected seats
     */
    public double getSelectedSeatsTotalPrice() {
        double total = 0.0;
        for (int row = 0; row < selectedSeats.length; row++) {
            for (int col = 0; col < selectedSeats[row].length; col++) {
                if (selectedSeats[row][col]) {
                    Seat seat = seatingChart.getSeat(row, col);
                    if (seat != null) {
                        total += categoryPrices.getOrDefault(seat.getCategory(), 10.0);
                    }
                }
            }
        }
        return total;
    }
    
    /**
     * Set the selection listener
     */
    public void setSelectionListener(SeatSelectionListener listener) {
        this.selectionListener = listener;
    }
    
    /**
     * Update preferred size based on seating chart dimensions
     */
    private void updatePreferredSize() {
        if (seatingChart == null) {
            setPreferredSize(new Dimension(800, 600));
            return;
        }
        
        int width = ROW_LABEL_WIDTH + (seatingChart.getCols() * (SEAT_BUTTON_SIZE + PADDING)) + PADDING * 2;
        int height = COLUMN_HEADER_HEIGHT + (seatingChart.getRows() * (SEAT_BUTTON_SIZE + PADDING)) + PADDING * 2;
        
        setPreferredSize(new Dimension(width, height));
    }
    
    /**
     * Set a new seating chart and refresh display
     */
    public void setSeatingChart(SeatingChart newChart) {
        this.seatingChart = newChart;
        
        // Reinitialize 2D arrays
        if (newChart != null) {
            this.seatButtons = new JButton[newChart.getRows()][newChart.getCols()];
            this.selectedSeats = new boolean[newChart.getRows()][newChart.getCols()];
        }
        
        removeAll();
        
        if (newChart != null) {
            createSeatButtons();
        }
        
        updatePreferredSize();
        revalidate();
        repaint();
    }
    
    /**
     * Set pricing for a seat category
     */
    public void setPrice(String category, double price) {
        categoryPrices.put(category, price);
    }
    
    /**
     * Update seat status and refresh button appearance
     */
    public void updateSeatStatus(int row, int col, String newStatus) {
        Seat seat = seatingChart.getSeat(row, col);
        if (seat != null) {
            seat.setStatus(newStatus);
            JButton button = seatButtons[row][col];
            if (button != null) {
                updateSeatButtonAppearance(button, seat, row, col);
            }
        }
    }
}
