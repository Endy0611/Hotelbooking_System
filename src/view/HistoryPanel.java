package view;

import controller.BookingController;
import model.BookingHistory;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;

public class HistoryPanel extends JPanel {
    private BookingController controller;
    private JTable historyTable;
    private DefaultTableModel tableModel;
    private JButton refreshButton;
    private JComboBox<String> filterComboBox;
    private JLabel statsLabel;

    // Modern colors
    private static final Color PRIMARY_COLOR = new Color(52, 152, 219);
    private static final Color SECONDARY_COLOR = new Color(52, 73, 94);
    private static final Color DANGER_COLOR = new Color(231, 76, 60);
    private static final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private static final Color CARD_BG = Color.WHITE;
    private static final Color TABLE_HEADER_BG = new Color(100, 181, 246); // Light blue background
    private static final Color TABLE_HEADER_TEXT = new Color(33, 33, 33); // Dark text

    public HistoryPanel(BookingController controller) {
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

        // Main content card
        JPanel cardPanel = new JPanel(new BorderLayout(0, 15));
        cardPanel.setBackground(CARD_BG);
        cardPanel.setBorder(createCardBorder());

        // Filter Panel
        JPanel filterPanel = createFilterPanel();
        cardPanel.add(filterPanel, BorderLayout.NORTH);

        // Table Panel
        JPanel tablePanel = createTablePanel();
        cardPanel.add(tablePanel, BorderLayout.CENTER);

        // Stats Panel
        JPanel statsPanel = createStatsPanel();
        cardPanel.add(statsPanel, BorderLayout.SOUTH);

        add(cardPanel, BorderLayout.CENTER);

        // Load initial data
        refreshHistory();
    }

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(236, 240, 241));

        JLabel titleLabel = new JLabel("📜 Booking History");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(SECONDARY_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Complete log of all booking activities");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(127, 140, 141));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(subtitleLabel);

        return panel;
    }

    private JPanel createFilterPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        panel.setBackground(CARD_BG);

        JLabel filterLabel = new JLabel("Filter by:");
        filterLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        filterLabel.setForeground(SECONDARY_COLOR);
        panel.add(filterLabel);

        String[] filters = {"All", "Check-In", "Check-Out", "Reboot"};
        filterComboBox = new JComboBox<>(filters);
        filterComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        filterComboBox.setBackground(Color.WHITE);
        filterComboBox.setCursor(new Cursor(Cursor.HAND_CURSOR));
        filterComboBox.setPreferredSize(new Dimension(150, 35));
        filterComboBox.addActionListener(e -> refreshHistory());
        panel.add(filterComboBox);

        panel.add(Box.createHorizontalStrut(10));

        refreshButton = createModernButton("🔄 Refresh", PRIMARY_COLOR);
        refreshButton.addActionListener(e -> refreshHistory());
        panel.add(refreshButton);

        JButton clearButton = createModernButton("🗑️ Clear History", DANGER_COLOR);
        clearButton.addActionListener(e -> clearHistory());
        panel.add(clearButton);

        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(CARD_BG);

        // Table
        String[] columnNames = {"#", "Action", "Guest Name", "Guest ID", "Room", "Session", "Time", "Description"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        historyTable = new JTable(tableModel);
        styleModernTable(historyTable);

        JScrollPane scrollPane = new JScrollPane(historyTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 1));
        scrollPane.getViewport().setBackground(Color.WHITE);

        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createStatsPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        panel.setBackground(new Color(236, 240, 241));
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(189, 195, 199)),
                BorderFactory.createEmptyBorder(10, 0, 0, 0)
        ));

        statsLabel = new JLabel("Total Records: 0");
        statsLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        statsLabel.setForeground(SECONDARY_COLOR);
        panel.add(statsLabel);

        return panel;
    }

    private void styleModernTable(JTable table) {
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(40);
        table.setShowGrid(true);
        table.setGridColor(new Color(220, 220, 220));
        table.setIntercellSpacing(new Dimension(1, 1));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setSelectionBackground(new Color(52, 152, 219, 30));
        table.setSelectionForeground(SECONDARY_COLOR);

        // Header styling - Make it VERY visible
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(TABLE_HEADER_BG);
        header.setForeground(TABLE_HEADER_TEXT);
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 48));
        header.setOpaque(true);
        header.setReorderingAllowed(false);

        // Custom header renderer to ensure colors show
        DefaultTableCellRenderer headerRenderer = (DefaultTableCellRenderer) header.getDefaultRenderer();
        headerRenderer.setBackground(TABLE_HEADER_BG);
        headerRenderer.setForeground(TABLE_HEADER_TEXT);
        headerRenderer.setHorizontalAlignment(JLabel.CENTER);
        headerRenderer.setOpaque(true);

        // Center align specific columns
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        table.getColumnModel().getColumn(0).setCellRenderer(centerRenderer); // #
        table.getColumnModel().getColumn(1).setCellRenderer(new ActionCellRenderer()); // Action (colored)
        table.getColumnModel().getColumn(3).setCellRenderer(centerRenderer); // Guest ID
        table.getColumnModel().getColumn(4).setCellRenderer(centerRenderer); // Room
        table.getColumnModel().getColumn(5).setCellRenderer(centerRenderer); // Session

        // Set column widths
        table.getColumnModel().getColumn(0).setPreferredWidth(50);
        table.getColumnModel().getColumn(1).setPreferredWidth(110);
        table.getColumnModel().getColumn(2).setPreferredWidth(180);
        table.getColumnModel().getColumn(3).setPreferredWidth(110);
        table.getColumnModel().getColumn(4).setPreferredWidth(90);
        table.getColumnModel().getColumn(5).setPreferredWidth(110);
        table.getColumnModel().getColumn(6).setPreferredWidth(150);
        table.getColumnModel().getColumn(7).setPreferredWidth(300);

        // Alternating row colors with better styling
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setFont(new Font("Segoe UI", Font.PLAIN, 13));
                setBorder(BorderFactory.createEmptyBorder(5, 8, 5, 8));

                if (column == 0 || column == 3 || column == 4 || column == 5) {
                    setHorizontalAlignment(JLabel.CENTER);
                } else {
                    setHorizontalAlignment(JLabel.LEFT);
                }

                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(245, 247, 250));
                    c.setForeground(SECONDARY_COLOR);
                }
                return c;
            }
        });
    }

    // Custom renderer for Action column with colors
    private class ActionCellRenderer extends DefaultTableCellRenderer {
        public ActionCellRenderer() {
            setHorizontalAlignment(CENTER);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus, int row, int column) {
            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

            setBorder(BorderFactory.createEmptyBorder(5, 8, 5, 8));

            if (value != null && !isSelected) {
                String action = value.toString();
                if (action.equals("Check-In")) {
                    setForeground(SUCCESS_COLOR);
                    setFont(getFont().deriveFont(Font.BOLD));
                } else if (action.equals("Check-Out")) {
                    setForeground(DANGER_COLOR);
                    setFont(getFont().deriveFont(Font.BOLD));
                } else if (action.equals("Reboot")) {
                    setForeground(new Color(243, 156, 18));
                    setFont(getFont().deriveFont(Font.BOLD));
                } else {
                    setForeground(SECONDARY_COLOR);
                    setFont(new Font("Segoe UI", Font.PLAIN, 13));
                }

                if (row % 2 == 0) {
                    setBackground(Color.WHITE);
                } else {
                    setBackground(new Color(245, 247, 250));
                }
            }

            return c;
        }
    }

    private Border createCardBorder() {
        return BorderFactory.createCompoundBorder(
                new LineBorder(new Color(189, 195, 199), 1, true),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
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
        button.setPreferredSize(new Dimension(140, 35));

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

    public void refreshHistory() {
        tableModel.setRowCount(0);

        String selectedFilter = (String) filterComboBox.getSelectedItem();
        List<BookingHistory> historyList = controller.getAllHistory();

        int count = 0;
        for (BookingHistory history : historyList) {
            // Apply filter
            if (!selectedFilter.equals("All") && !history.getActionType().equals(selectedFilter)) {
                continue;
            }

            count++;
            Object[] row = {
                    count,
                    history.getActionType(),
                    history.getGuestName() != null ? history.getGuestName() : "-",
                    history.getGuestId() != null ? history.getGuestId() : "-",
                    history.getRoomInfo() != null ? history.getRoomInfo() : "-",
                    history.getSession() != null ? history.getSession() : "-",
                    history.getActionTime(),
                    history.getDescription()
            };
            tableModel.addRow(row);
        }

        // Update stats
        statsLabel.setText("Total Records: " + count);
    }

    private void clearHistory() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "⚠️ Are you sure you want to clear all history?\nThis action cannot be undone!",
                "Confirm Clear History",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(this,
                    "Clear history functionality needs to be implemented in the controller.",
                    "Info",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }
}