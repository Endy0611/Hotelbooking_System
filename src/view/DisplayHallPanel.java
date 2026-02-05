package view;

import controller.BookingController;
import model.Booking;
import model.Room;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DisplayHallPanel extends JPanel {
    private BookingController controller;
    private JPanel hallPanel;
    private JComboBox<String> sessionComboBox;
    private String[] sessions = {"Morning", "Afternoon", "Evening"};
    private JLabel statsLabel;

    // Modern colors
    private static final Color AVAILABLE_COLOR = new Color(46, 204, 113);
    private static final Color BOOKED_COLOR = new Color(231, 76, 60);
    private static final Color SECONDARY_COLOR = new Color(52, 73, 94);
    private static final Color CARD_BG = Color.WHITE;

    public DisplayHallPanel(BookingController controller) {
        this.controller = controller;
        initializeUI();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(20, 20));
        setBackground(new Color(236, 240, 241));
        setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // Header Panel
        JPanel headerPanel = createHeaderPanel();
        add(headerPanel, BorderLayout.NORTH);

        // Hall display panel with card
        JPanel cardPanel = new JPanel(new BorderLayout());
        cardPanel.setBackground(CARD_BG);
        cardPanel.setBorder(createCardBorder());

        hallPanel = new JPanel();
        hallPanel.setBackground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(hallPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(Color.WHITE);

        cardPanel.add(scrollPane, BorderLayout.CENTER);

        add(cardPanel, BorderLayout.CENTER);

        refreshDisplay();
    }

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout(20, 10));
        panel.setBackground(new Color(236, 240, 241));

        // Title section
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBackground(new Color(236, 240, 241));

        JLabel titleLabel = new JLabel("🏠 Room Dashboard");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(SECONDARY_COLOR);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Real-time room availability view");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(127, 140, 141));
        subtitleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        titlePanel.add(titleLabel);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(subtitleLabel);

        // Control panel
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        controlPanel.setBackground(CARD_BG);
        controlPanel.setBorder(createCardBorder());

        JLabel sessionLabel = new JLabel("Session:");
        sessionLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        sessionLabel.setForeground(SECONDARY_COLOR);
        controlPanel.add(sessionLabel);

        sessionComboBox = new JComboBox<>(sessions);
        sessionComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        sessionComboBox.setBackground(Color.WHITE);
        sessionComboBox.setCursor(new Cursor(Cursor.HAND_CURSOR));
        sessionComboBox.setPreferredSize(new Dimension(150, 35));
        sessionComboBox.addActionListener(e -> refreshDisplay());
        controlPanel.add(sessionComboBox);

        JButton refreshButton = createModernButton("🔄 Refresh", new Color(52, 152, 219));
        refreshButton.addActionListener(e -> refreshDisplay());
        controlPanel.add(refreshButton);

        // Legend
        JPanel legendPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        legendPanel.setBackground(CARD_BG);
        legendPanel.add(createLegendItem("Available", AVAILABLE_COLOR));
        legendPanel.add(createLegendItem("Booked", BOOKED_COLOR));

        JPanel legendWrapper = new JPanel(new BorderLayout());
        legendWrapper.setBackground(CARD_BG);
        legendWrapper.add(legendPanel, BorderLayout.CENTER);
        controlPanel.add(legendWrapper);

        // Stats
        statsLabel = new JLabel();
        statsLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        statsLabel.setForeground(SECONDARY_COLOR);
        controlPanel.add(Box.createHorizontalStrut(20));
        controlPanel.add(statsLabel);

        panel.add(titlePanel, BorderLayout.WEST);
        panel.add(controlPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createLegendItem(String text, Color color) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        panel.setBackground(CARD_BG);

        JPanel colorBox = new JPanel();
        colorBox.setBackground(color);
        colorBox.setPreferredSize(new Dimension(20, 20));
        colorBox.setBorder(new LineBorder(color.darker(), 1));

        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        label.setForeground(SECONDARY_COLOR);

        panel.add(colorBox);
        panel.add(label);

        return panel;
    }

    private Border createCardBorder() {
        return BorderFactory.createCompoundBorder(
                new LineBorder(new Color(189, 195, 199), 1, true),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );
    }

    private JButton createModernButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(120, 35));

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            Color originalColor = bgColor;
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(originalColor);
            }
        });

        return button;
    }

    public void refreshDisplay() {
        hallPanel.removeAll();

        String selectedSession = (String) sessionComboBox.getSelectedItem();
        List<Room> allRooms = controller.getAllRooms();
        List<Booking> sessionBookings = controller.getBookingsBySession(selectedSession);

        // Create a map for quick lookup
        Map<String, Boolean> bookedRooms = new HashMap<>();
        for (Booking booking : sessionBookings) {
            String key = booking.getFloorNumber() + "-" + booking.getRoomNumber();
            bookedRooms.put(key, true);
        }

        // Get max floor and room numbers
        int maxFloor = 0, maxRoom = 0;
        for (Room room : allRooms) {
            maxFloor = Math.max(maxFloor, room.getFloorNumber());
            maxRoom = Math.max(maxRoom, room.getRoomNumber());
        }

        // Create grid layout
        hallPanel.setLayout(new GridLayout(maxFloor + 1, maxRoom + 1, 15, 15));
        hallPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Count statistics
        int totalRooms = 0;
        int availableRooms = 0;
        int bookedRooms_count = 0;

        // Display rooms
        for (int floor = 0; floor <= maxFloor; floor++) {
            for (int room = 0; room <= maxRoom; room++) {
                String key = floor + "-" + room;
                boolean isBooked = bookedRooms.containsKey(key);

                totalRooms++;
                if (isBooked) {
                    bookedRooms_count++;
                } else {
                    availableRooms++;
                }

                JPanel roomCard = createRoomCard(floor, room, isBooked);
                hallPanel.add(roomCard);
            }
        }

        // Update stats
        updateStats(totalRooms, availableRooms, bookedRooms_count);

        hallPanel.revalidate();
        hallPanel.repaint();
    }

    private JPanel createRoomCard(int floor, int room, boolean isBooked) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout());

        Color bgColor = isBooked ? BOOKED_COLOR : AVAILABLE_COLOR;
        card.setBackground(bgColor);
        card.setBorder(new CompoundBorder(
                new LineBorder(bgColor.darker(), 2, true),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        // Room number
        JLabel roomLabel = new JLabel("F" + floor + "R" + room);
        roomLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        roomLabel.setForeground(Color.WHITE);
        roomLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // Status
        JLabel statusLabel = new JLabel(isBooked ? "● BOOKED" : "● AVAILABLE");
        statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        statusLabel.setForeground(Color.WHITE);
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // Icon panel
        JPanel iconPanel = new JPanel();
        iconPanel.setBackground(bgColor);
        JLabel iconLabel = new JLabel(isBooked ? "🔒" : "✓");
        iconLabel.setFont(new Font("Segoe UI", Font.PLAIN, 24));
        iconPanel.add(iconLabel);

        card.add(iconPanel, BorderLayout.NORTH);
        card.add(roomLabel, BorderLayout.CENTER);
        card.add(statusLabel, BorderLayout.SOUTH);

        // Set preferred size
        card.setPreferredSize(new Dimension(150, 130));

        // Hover effect
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                card.setBackground(bgColor.brighter());
                iconPanel.setBackground(bgColor.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                card.setBackground(bgColor);
                iconPanel.setBackground(bgColor);
            }
        });

        return card;
    }

    private void updateStats(int total, int available, int booked) {
        double occupancyRate = total > 0 ? (booked * 100.0 / total) : 0;
        statsLabel.setText(String.format(
                "📊 Total: %d | Available: %d | Booked: %d | Occupancy: %.1f%%",
                total, available, booked, occupancyRate
        ));
    }
}