package client;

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
    
    /**
     * Constructor - Sets up the main GUI window
     */
    public ClientGUI() {
        // Set window properties
        setTitle("Theater Booking System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null); // Center on screen
        setResizable(true);
        
        // Create main panel
        mainPanel = new JPanel();
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setLayout(new BorderLayout());
        
        // Add main panel to frame
        add(mainPanel);
        
        // Make window visible
        setVisible(true);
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
