package view;

import controller.BookingController;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class CheckInPanel extends JPanel {
    private BookingController controller;
    private MainFrame mainFrame;

    private JTextField nameField;
    private JTextField phoneField;
    private JTextField emailField;
    private JSpinner floorSpinner;
    private JSpinner roomSpinner;
    private JComboBox<String> sessionComboBox;
    private JButton checkInButton;
    private JButton clearButton;

    // Modern colors
    private static final Color PRIMARY_COLOR = new Color(46, 204, 113);
    private static final Color SECONDARY_COLOR = new Color(52, 73, 94);
    private static final Color CARD_BG = Color.WHITE;
    private static final Color FIELD_BG = new Color(250, 250, 250);

    public CheckInPanel(BookingController controller, MainFrame mainFrame) {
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

        // Main Content Card
        JPanel cardPanel = new JPanel(new GridBagLayout());
        cardPanel.setBackground(CARD_BG);
        cardPanel.setBorder(createCardBorder());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 20, 15, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        // Guest Information Section
        JLabel guestInfoLabel = new JLabel("👤 Guest Information");
        guestInfoLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        guestInfoLabel.setForeground(SECONDARY_COLOR);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        cardPanel.add(guestInfoLabel, gbc);

        // Guest Name
        gbc.gridy++; gbc.gridwidth = 1;
        cardPanel.add(createLabel("Full Name *"), gbc);
        gbc.gridx = 1;
        nameField = createModernTextField(20);
        cardPanel.add(nameField, gbc);

        // Phone Number
        gbc.gridx = 0; gbc.gridy++;
        cardPanel.add(createLabel("Phone Number *"), gbc);
        gbc.gridx = 1;
        phoneField = createModernTextField(20);
        cardPanel.add(phoneField, gbc);

        // Email
        gbc.gridx = 0; gbc.gridy++;
        cardPanel.add(createLabel("Email Address"), gbc);
        gbc.gridx = 1;
        emailField = createModernTextField(20);
        cardPanel.add(emailField, gbc);

        // Separator
        gbc.gridx = 0; gbc.gridy++; gbc.gridwidth = 2;
        cardPanel.add(Box.createVerticalStrut(20), gbc);

        // Room Details Section
        JLabel roomInfoLabel = new JLabel("🏠 Room Details");
        roomInfoLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        roomInfoLabel.setForeground(SECONDARY_COLOR);
        cardPanel.add(roomInfoLabel, gbc);

        // Floor
        gbc.gridy++; gbc.gridwidth = 1;
        cardPanel.add(createLabel("Floor Number"), gbc);
        gbc.gridx = 1;
        floorSpinner = createModernSpinner(0, 0, 10);
        cardPanel.add(floorSpinner, gbc);

        // Room
        gbc.gridx = 0; gbc.gridy++;
        cardPanel.add(createLabel("Room Number"), gbc);
        gbc.gridx = 1;
        roomSpinner = createModernSpinner(0, 0, 10);
        cardPanel.add(roomSpinner, gbc);

        // Session
        gbc.gridx = 0; gbc.gridy++;
        cardPanel.add(createLabel("Session"), gbc);
        gbc.gridx = 1;
        String[] sessions = {"Morning", "Afternoon", "Evening"};
        sessionComboBox = new JComboBox<>(sessions);
        sessionComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        sessionComboBox.setBackground(FIELD_BG);
        sessionComboBox.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cardPanel.add(sessionComboBox, gbc);

        // Center the card
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(new Color(236, 240, 241));
        centerPanel.add(cardPanel);

        add(centerPanel, BorderLayout.CENTER);

        // Button Panel
        JPanel buttonPanel = createButtonPanel();
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(236, 240, 241));

        JLabel titleLabel = new JLabel("✅ Check In Guest");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(SECONDARY_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Register a new guest and assign a room");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(127, 140, 141));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(subtitleLabel);

        return panel;
    }

    private Border createCardBorder() {
        return BorderFactory.createCompoundBorder(
                new LineBorder(new Color(189, 195, 199), 1, true),
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        label.setForeground(SECONDARY_COLOR);
        return label;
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

    private JSpinner createModernSpinner(int value, int min, int max) {
        JSpinner spinner = new JSpinner(new SpinnerNumberModel(value, min, max, 1));
        spinner.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        ((JSpinner.DefaultEditor) spinner.getEditor()).getTextField().setBackground(FIELD_BG);
        return spinner;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        panel.setBackground(new Color(236, 240, 241));

        checkInButton = createModernButton("✅ Check In", PRIMARY_COLOR, 180, 50);
        checkInButton.addActionListener(e -> performCheckIn());

        clearButton = createModernButton("🔄 Clear Form", new Color(149, 165, 166), 180, 50);
        clearButton.addActionListener(e -> clearForm());

        panel.add(checkInButton);
        panel.add(clearButton);

        return panel;
    }

    private JButton createModernButton(String text, Color bgColor, int width, int height) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(width, height));

        // Hover effect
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

    private void performCheckIn() {
        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        String email = emailField.getText().trim();
        int floor = (Integer) floorSpinner.getValue();
        int room = (Integer) roomSpinner.getValue();
        String session = (String) sessionComboBox.getSelectedItem();

        // Validation
        if (name.isEmpty()) {
            showModernError("Please enter guest name!");
            nameField.requestFocus();
            return;
        }

        if (phone.isEmpty()) {
            showModernError("Please enter phone number!");
            phoneField.requestFocus();
            return;
        }

        // Check availability
        if (!controller.isRoomAvailable(floor, room, session)) {
            showModernWarning("Room F" + floor + "R" + room + " is already booked for " + session + " session!");
            return;
        }

        // Perform check-in
        String result = controller.checkIn(name, phone, email, floor, room, session);

        if (result.startsWith("✅")) {
            showModernSuccess(result);
            clearForm();
            mainFrame.refreshAllPanels();
        } else {
            showModernError(result);
        }
    }

    private void clearForm() {
        nameField.setText("");
        phoneField.setText("");
        emailField.setText("");
        floorSpinner.setValue(0);
        roomSpinner.setValue(0);
        sessionComboBox.setSelectedIndex(0);
        nameField.requestFocus();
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