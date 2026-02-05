package view;

import controller.BookingController;
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private BookingController controller;
    private JTabbedPane tabbedPane;

    // Modern color scheme
    private static final Color PRIMARY_COLOR = new Color(41, 128, 185);
    private static final Color SECONDARY_COLOR = new Color(52, 73, 94);
    private static final Color ACCENT_COLOR = new Color(46, 204, 113);
    private static final Color DANGER_COLOR = new Color(231, 76, 60);
    private static final Color BACKGROUND_COLOR = new Color(236, 240, 241);

    public MainFrame() {
        controller = new BookingController();
        initializeUI();
        setModernLookAndFeel();
    }

    private void initializeUI() {
        setTitle("🏨 Hotel Booking System - Modern Edition");
        setSize(1400, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Set background color
        getContentPane().setBackground(BACKGROUND_COLOR);

        // Create menu bar
        createMenuBar();

        // Create modern tabbed pane
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 14));
        tabbedPane.setBackground(Color.WHITE);
        tabbedPane.setForeground(SECONDARY_COLOR);
        tabbedPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Add panels with icons
        tabbedPane.addTab("  🏠 Dashboard  ", new DisplayHallPanel(controller));
        tabbedPane.addTab("  ✅ Check In  ", new CheckInPanel(controller, this));
        tabbedPane.addTab("  ❌ Check Out  ", new CheckOutPanel(controller, this));
        tabbedPane.addTab("  📜 History  ", new HistoryPanel(controller));

        add(tabbedPane);
    }

    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(SECONDARY_COLOR);
        menuBar.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        // File Menu
        JMenu fileMenu = createStyledMenu("File");
        JMenuItem refreshItem = createStyledMenuItem("🔄 Refresh All");
        refreshItem.addActionListener(e -> refreshAllPanels());
        JMenuItem exitItem = createStyledMenuItem("🚪 Exit");
        exitItem.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to exit?",
                    "Confirm Exit",
                    JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
        fileMenu.add(refreshItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        // Tools Menu
        JMenu toolsMenu = createStyledMenu("Tools");
        JMenuItem rebootItem = createStyledMenuItem("🔄 Reboot Session");
        rebootItem.addActionListener(e -> showRebootDialog());
        toolsMenu.add(rebootItem);

        // Help Menu
        JMenu helpMenu = createStyledMenu("Help");
        JMenuItem aboutItem = createStyledMenuItem("ℹ️ About");
        aboutItem.addActionListener(e -> showAboutDialog());
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(toolsMenu);
        menuBar.add(Box.createHorizontalGlue());
        menuBar.add(helpMenu);

        setJMenuBar(menuBar);
    }

    private JMenu createStyledMenu(String text) {
        JMenu menu = new JMenu(text);
        menu.setForeground(Color.WHITE);
        menu.setFont(new Font("Segoe UI", Font.BOLD, 13));
        return menu;
    }

    private JMenuItem createStyledMenuItem(String text) {
        JMenuItem item = new JMenuItem(text);
        item.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        item.setBackground(Color.WHITE);
        item.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        return item;
    }

    private void showRebootDialog() {
        JDialog dialog = new JDialog(this, "Reboot Session", true);
        dialog.setLayout(new BorderLayout(15, 15));
        dialog.setSize(450, 300);
        dialog.setLocationRelativeTo(this);

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JLabel headerLabel = new JLabel("⚡ Reboot Session");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel);

        // Content
        JPanel contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;

        JLabel label = new JLabel("Select session to reboot:");
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        contentPanel.add(label, gbc);

        gbc.gridy = 1;
        String[] sessions = {"Morning", "Afternoon", "Evening"};
        JComboBox<String> sessionCombo = new JComboBox<>(sessions);
        sessionCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        contentPanel.add(sessionCombo, gbc);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(Color.WHITE);

        JButton rebootBtn = createModernButton("Reboot", DANGER_COLOR);
        rebootBtn.addActionListener(e -> {
            String session = (String) sessionCombo.getSelectedItem();
            int confirm = JOptionPane.showConfirmDialog(dialog,
                    "⚠️ Are you sure you want to reboot '" + session + "' session?\nAll bookings will be cancelled!",
                    "Confirm Reboot",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);

            if (confirm == JOptionPane.YES_OPTION) {
                String result = controller.rebootSession(session);
                JOptionPane.showMessageDialog(dialog, result);
                refreshAllPanels();
                dialog.dispose();
            }
        });

        JButton cancelBtn = createModernButton("Cancel", new Color(149, 165, 166));
        cancelBtn.addActionListener(e -> dialog.dispose());

        buttonPanel.add(rebootBtn);
        buttonPanel.add(cancelBtn);

        dialog.add(headerPanel, BorderLayout.NORTH);
        dialog.add(contentPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    private void showAboutDialog() {
        JDialog dialog = new JDialog(this, "About", true);
        dialog.setLayout(new BorderLayout());
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel("🏨 Hotel Booking System");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel versionLabel = new JLabel("Version 2.0 - Modern Edition");
        versionLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        versionLabel.setForeground(new Color(236, 240, 241));
        versionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        headerPanel.add(titleLabel);
        headerPanel.add(Box.createVerticalStrut(10));
        headerPanel.add(versionLabel);

        // Content
        JPanel contentPanel = new JPanel();
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));

        String[] features = {
                "✨ Modern & Intuitive UI",
                "💾 PostgreSQL Database",
                "🏗️ MVC Architecture",
                "📊 Real-time Dashboard",
                "📝 Complete Booking History"
        };

        for (String feature : features) {
            JLabel featureLabel = new JLabel(feature);
            featureLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            featureLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            featureLabel.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
            contentPanel.add(featureLabel);
        }

        contentPanel.add(Box.createVerticalStrut(20));
        JLabel copyrightLabel = new JLabel("© 2026 All Rights Reserved");
        copyrightLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        copyrightLabel.setForeground(new Color(127, 140, 141));
        copyrightLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        contentPanel.add(copyrightLabel);

        // Close button
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);
        JButton closeBtn = createModernButton("Close", PRIMARY_COLOR);
        closeBtn.addActionListener(e -> dialog.dispose());
        buttonPanel.add(closeBtn);

        dialog.add(headerPanel, BorderLayout.NORTH);
        dialog.add(contentPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    private JButton createModernButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(120, 40));

        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });

        return button;
    }

    private void setModernLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());

            // Modern UI defaults
            UIManager.put("TabbedPane.contentBorderInsets", new Insets(0, 0, 0, 0));
            UIManager.put("TabbedPane.tabsOverlapBorder", true);

            SwingUtilities.updateComponentTreeUI(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void refreshAllPanels() {
        Component[] components = tabbedPane.getComponents();
        for (Component comp : components) {
            if (comp instanceof JPanel) {
                if (comp instanceof DisplayHallPanel) {
                    ((DisplayHallPanel) comp).refreshDisplay();
                } else if (comp instanceof HistoryPanel) {
                    ((HistoryPanel) comp).refreshHistory();
                }
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}