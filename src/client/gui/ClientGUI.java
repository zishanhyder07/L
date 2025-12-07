package client.gui;

import models.SeatingChart;

import javax.swing.*;
import java.awt.*;

/**
 * ClientGUI - Main graphical user interface for the client application
 *
 * This is the primary user-facing interface for the theater booking system.
 * It handles all GUI components and user interactions.
 *
 * @author Charles C (chin134), L21
 * @version December 5, 2025
 */
public class ClientGUI extends JFrame {
    private JPanel mainPanel;
    private CardLayout cardLayout;
    private SeatingChartPanel mainFloorSeatingPanel;
    private SeatingChartPanel balconySeatingPanel;
    private JLabel mainFloorSelectedLabel;
    private JLabel mainFloorPriceLabel;
    private JLabel balconySelectedLabel;
    private JLabel balconyPriceLabel;
    
    /**
     * Constructor - Sets up the main GUI window
     */
    public ClientGUI() {
        // Set window properties
        setTitle("Theater Booking System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null); // Center on screen
        setResizable(true);
        
        // Create main panel with CardLayout for screen switching
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        mainPanel.setBackground(Color.WHITE);
        
        // Create home screen
        JPanel homeScreen = createHomeScreen();
        mainPanel.add(homeScreen, "HOME");
        
        // Create main floor seating screen
        JPanel mainFloorScreen = createSeatingScreen(SeatingChart.createLoebPlayhouse(), "Main Floor", "MAIN_FLOOR");
        mainPanel.add(mainFloorScreen, "MAIN_FLOOR");
        
        // Create balcony seating screen
        JPanel balconyScreen = createSeatingScreen(SeatingChart.createLoebPlayhouseBalcony(), "Balcony", "BALCONY");
        mainPanel.add(balconyScreen, "BALCONY");
        
        // Add main panel to frame
        add(mainPanel);
        
        // Show home screen first
        cardLayout.show(mainPanel, "HOME");
        
        // Make window visible
        setVisible(true);
    }
    
    /**
     * Create the home screen with buttons to select seating area
     */
    private JPanel createHomeScreen() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);
        
        // Title
        JLabel titleLabel = new JLabel("Theater Booking System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 36));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);
        
        // Subtitle
        JLabel subtitleLabel = new JLabel("Select Your Seating Area");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        gbc.gridy = 1;
        panel.add(subtitleLabel, gbc);
        
        // Main Floor Button
        JButton mainFloorButton = new JButton("Main Floor");
        mainFloorButton.setFont(new Font("Arial", Font.PLAIN, 18));
        mainFloorButton.setPreferredSize(new Dimension(200, 80));
        mainFloorButton.addActionListener(e -> cardLayout.show(mainPanel, "MAIN_FLOOR"));
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        panel.add(mainFloorButton, gbc);
        
        // Balcony Button
        JButton balconyButton = new JButton("Balcony");
        balconyButton.setFont(new Font("Arial", Font.PLAIN, 18));
        balconyButton.setPreferredSize(new Dimension(200, 80));
        balconyButton.addActionListener(e -> cardLayout.show(mainPanel, "BALCONY"));
        gbc.gridx = 1;
        gbc.gridy = 2;
        panel.add(balconyButton, gbc);
        
        return panel;
    }
    
    /**
     * Create a seating screen with back button and seating chart
     */
    private JPanel createSeatingScreen(SeatingChart seatingChart, String areaName, String screenKey) {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.setBackground(Color.WHITE);
        
        // Create top panel with title and back button
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(245, 245, 245));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel titleLabel = new JLabel(areaName + " - Select Your Seats");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        topPanel.add(titleLabel, BorderLayout.WEST);
        
        JButton backButton = new JButton("← Back");
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "HOME"));
        topPanel.add(backButton, BorderLayout.EAST);
        
        panel.add(topPanel, BorderLayout.NORTH);
        
        // Create seating chart panel
        SeatingChartPanel seatingChartPanel = new SeatingChartPanel(seatingChart);
        
        // Store reference based on screen key
        if ("MAIN_FLOOR".equals(screenKey)) {
            mainFloorSeatingPanel = seatingChartPanel;
        } else if ("BALCONY".equals(screenKey)) {
            balconySeatingPanel = seatingChartPanel;
        }
        
        JScrollPane scrollPane = new JScrollPane(seatingChartPanel);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Select Your Seats"));
        
        // Enable smooth/fluid scrolling
        scrollPane.getVerticalScrollBar().setUnitIncrement(15);
        scrollPane.getHorizontalScrollBar().setUnitIncrement(15);
        
        panel.add(scrollPane, BorderLayout.CENTER);
        
        // Create bottom panel for summary info
        JPanel bottomPanel = createBottomPanel(seatingChartPanel, screenKey);
        panel.add(bottomPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    /**
     * Create the bottom panel with pricing and selection info
     */
    private JPanel createBottomPanel(SeatingChartPanel seatingChartPanel, String screenKey) {
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10));
        panel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        panel.setBackground(new Color(245, 245, 245));
        
        // Selected seats count
        JLabel selectedLabel = new JLabel("Selected Seats: 0");
        panel.add(selectedLabel);
        
        // Total price
        JLabel priceLabel = new JLabel("Total Price: $0.00");
        panel.add(priceLabel);
        
        // Store label references for later updates
        if ("MAIN_FLOOR".equals(screenKey)) {
            mainFloorSelectedLabel = selectedLabel;
            mainFloorPriceLabel = priceLabel;
        } else if ("BALCONY".equals(screenKey)) {
            balconySelectedLabel = selectedLabel;
            balconyPriceLabel = priceLabel;
        }
        
        // Clear button
        JButton clearButton = new JButton("Clear Selection");
        clearButton.addActionListener(e -> {
            seatingChartPanel.clearSelection();
            selectedLabel.setText("Selected Seats: 0");
            priceLabel.setText("Total Price: $0.00");
        });
        panel.add(clearButton);
        
        // Add selection listener to update labels
        seatingChartPanel.setSelectionListener(new SeatingChartPanel.SeatSelectionListener() {
            @Override
            public void onSeatSelected(String seatId) {
                updateBottomPanel(selectedLabel, priceLabel, seatingChartPanel);
            }
            
            @Override
            public void onSeatDeselected(String seatId) {
                updateBottomPanel(selectedLabel, priceLabel, seatingChartPanel);
            }
        });
        
        return panel;
    }
    
    /**
     * Update the bottom panel with current selection info
     */
    private void updateBottomPanel(JLabel selectedLabel, JLabel priceLabel, SeatingChartPanel seatingChartPanel) {
        int count = seatingChartPanel.getSelectedSeats().size();
        double totalPrice = seatingChartPanel.getSelectedSeatsTotalPrice();
        
        selectedLabel.setText("Selected Seats: " + count);
        priceLabel.setText(String.format("Total Price: $%.2f", totalPrice));
    }
    
    /**
     * Main method - Entry point for the GUI application
     */
    public static void main(String[] args) {
        // Use SwingUtilities to ensure GUI runs on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            new ClientGUI();
        });
    }
}
