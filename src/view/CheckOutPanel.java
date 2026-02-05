package view;

import controller.BookingController;
import model.Booking;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;

public class CheckOutPanel extends JPanel {
    private BookingController controller;
    private MainFrame mainFrame;

    private JTextField guestIdField;
    private JButton checkOutButton;
    private JButton searchButton;
    private JButton refreshButton;
    private JTable bookingsTable;
    private DefaultTableModel tableModel;

    // Modern colors
    private static final Color PRIMARY_COLOR = new Color(231, 76, 60);
    private static final Color SECONDARY_COLOR = new Color(52, 73, 94);
    private static final Color ACCENT_COLOR = new Color(52, 152, 219);
    private static final Color CARD_BG = Color.WHITE;
    private static final Color FIELD_BG = new Color(250, 250, 250);
    private static final Color TABLE_HEADER_BG = new Color(255, 107, 107); // Coral red background
    private static final Color TABLE_HEADER_TEXT = new Color(33, 33, 33); // Dark text

    public CheckOutPanel(BookingController controller, MainFrame mainFrame) {
        this.controller = controller;
        this.mainFrame = mainFrame;
        initializeUI();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(20, 20));
        setBackground(new Color(236, 240, 241));
        setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // Header Panel
        JPanel headerPanel = createHeaderPanel();
        add(headerPanel, BorderLayout.NORTH);

        // Search Panel
        JPanel searchPanel = createSearchPanel();

        // Table Panel
        JPanel tablePanel = createTablePanel();

        // Combine search and table in main panel
        JPanel mainPanel = new JPanel(new BorderLayout(0, 20));
        mainPanel.setBackground(new Color(236, 240, 241));
        mainPanel.add(searchPanel, BorderLayout.NORTH);
        mainPanel.add(tablePanel, BorderLayout.CENTER);

        add(mainPanel, BorderLayout.CENTER);

        // Load initial data
        loadAllBookings();
    }

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(236, 240, 241));

        JLabel titleLabel = new JLabel("❌ Check Out Guest");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(SECONDARY_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Process guest checkout and complete their stay");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(127, 140, 141));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(subtitleLabel);

        return panel;
    }

    private JPanel createSearchPanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(CARD_BG);
        panel.setBorder(createCardBorder());

        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        inputPanel.setBackground(CARD_BG);

        JLabel label = new JLabel("Guest ID:");
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setForeground(SECONDARY_COLOR);
        inputPanel.add(label);

        guestIdField = createModernTextField(20);
        inputPanel.add(guestIdField);

        searchButton = createModernButton("🔍 Search", ACCENT_COLOR, 120, 38);
        searchButton.addActionListener(e -> searchBooking());
        inputPanel.add(searchButton);

        refreshButton = createModernButton("🔄 Refresh", new Color(149, 165, 166), 120, 38);
        refreshButton.addActionListener(e -> loadAllBookings());
        inputPanel.add(refreshButton);

        checkOutButton = createModernButton("❌ Check Out", PRIMARY_COLOR, 140, 38);
        checkOutButton.addActionListener(e -> performCheckOut());
        inputPanel.add(checkOutButton);

        panel.add(inputPanel, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 15));
        panel.setBackground(CARD_BG);
        panel.setBorder(createCardBorder());

        // Title with better styling
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(CARD_BG);

        JLabel tableTitle = new JLabel("📋 Active Bookings");
        tableTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        tableTitle.setForeground(SECONDARY_COLOR);
        titlePanel.add(tableTitle, BorderLayout.WEST);

        panel.add(titlePanel, BorderLayout.NORTH);

        // Table
        String[] columnNames = {"Booking ID", "Guest ID", "Guest Name", "Room", "Session", "Check-In", "Amount"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        bookingsTable = new JTable(tableModel);
        styleModernTable(bookingsTable);

        JScrollPane scrollPane = new JScrollPane(bookingsTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 1));
        scrollPane.getViewport().setBackground(Color.WHITE);

        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private void styleModernTable(JTable table) {
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(45);
        table.setShowGrid(true);
        table.setGridColor(new Color(220, 220, 220));
        table.setIntercellSpacing(new Dimension(1, 1));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setSelectionBackground(new Color(231, 76, 60, 30));
        table.setSelectionForeground(SECONDARY_COLOR);

        // Header styling - Make it VERY visible
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(TABLE_HEADER_BG);
        header.setForeground(TABLE_HEADER_TEXT);
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 50));
        header.setOpaque(true);
        header.setReorderingAllowed(false);

        // Custom header renderer to ensure colors show
        DefaultTableCellRenderer headerRenderer = (DefaultTableCellRenderer) header.getDefaultRenderer();
        headerRenderer.setBackground(TABLE_HEADER_BG);
        headerRenderer.setForeground(TABLE_HEADER_TEXT);
        headerRenderer.setHorizontalAlignment(JLabel.CENTER);
        headerRenderer.setOpaque(true);

        // Center align specific columns with custom renderer
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);

        table.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        table.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
        table.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
        table.getColumnModel().getColumn(4).setCellRenderer(centerRenderer);
        table.getColumnModel().getColumn(5).setCellRenderer(centerRenderer);
        table.getColumnModel().getColumn(6).setCellRenderer(centerRenderer);

        // Set column widths
        table.getColumnModel().getColumn(0).setPreferredWidth(120);
        table.getColumnModel().getColumn(1).setPreferredWidth(120);
        table.getColumnModel().getColumn(2).setPreferredWidth(200);
        table.getColumnModel().getColumn(3).setPreferredWidth(100);
        table.getColumnModel().getColumn(4).setPreferredWidth(120);
        table.getColumnModel().getColumn(5).setPreferredWidth(120);
        table.getColumnModel().getColumn(6).setPreferredWidth(100);

        // Alternating row colors with better contrast
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setHorizontalAlignment(column == 2 ? JLabel.LEFT : JLabel.CENTER);
                setFont(new Font("Segoe UI", Font.PLAIN, 14));
                setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(245, 247, 250));
                    c.setForeground(SECONDARY_COLOR);
                }
                return c;
            }
        });
    }

    private Border createCardBorder() {
        return BorderFactory.createCompoundBorder(
                new LineBorder(new Color(189, 195, 199), 1, true),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );
    }

    private JTextField createModernTextField(int columns) {
        JTextField field = new JTextField(columns);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBackground(FIELD_BG);
        field.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(189, 195, 199), 1, true),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        return field;
    }

    private JButton createModernButton(String text, Color bgColor, int width, int height) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(width, height));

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

    private void loadAllBookings() {
        tableModel.setRowCount(0);
        List<Booking> bookings = controller.getAllBookings();

        for (Booking booking : bookings) {
            Object[] row = {
                    booking.getBookingId(),
                    booking.getGuestId(),
                    booking.getGuestName(),
                    "F" + booking.getFloorNumber() + "R" + booking.getRoomNumber(),
                    booking.getSession(),
                    booking.getCheckInDate(),
                    "$" + booking.getTotalAmount()
            };
            tableModel.addRow(row);
        }
    }

    private void searchBooking() {
        String guestId = guestIdField.getText().trim().toUpperCase();

        if (guestId.isEmpty()) {
            showModernError("Please enter Guest ID!");
            return;
        }

        tableModel.setRowCount(0);
        List<Booking> bookings = controller.getAllBookings();
        boolean found = false;

        for (Booking booking : bookings) {
            if (booking.getGuestId().equalsIgnoreCase(guestId)) {
                Object[] row = {
                        booking.getBookingId(),
                        booking.getGuestId(),
                        booking.getGuestName(),
                        "F" + booking.getFloorNumber() + "R" + booking.getRoomNumber(),
                        booking.getSession(),
                        booking.getCheckInDate(),
                        "$" + booking.getTotalAmount()
                };
                tableModel.addRow(row);
                found = true;
            }
        }

        if (!found) {
            showModernWarning("No booking found for Guest ID: " + guestId);
            loadAllBookings();
        }
    }

    private void performCheckOut() {
        String guestId = guestIdField.getText().trim().toUpperCase();

        if (guestId.isEmpty()) {
            showModernError("Please enter Guest ID!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to check out Guest ID: " + guestId + "?",
                "Confirm Check-Out",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            String result = controller.checkOut(guestId);

            if (result.startsWith("✅")) {
                showModernSuccess(result);
                guestIdField.setText("");
                loadAllBookings();
                mainFrame.refreshAllPanels();
            } else {
                showModernError(result);
            }
        }
    }

    private void showModernSuccess(String message) {
        JOptionPane.showMessageDialog(this, message, "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showModernError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void showModernWarning(String message) {
        JOptionPane.showMessageDialog(this, message, "Warning", JOptionPane.WARNING_MESSAGE);
    }
}