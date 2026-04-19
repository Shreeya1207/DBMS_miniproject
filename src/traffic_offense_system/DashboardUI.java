package traffic_offense_system;

import javax.swing.*;
import java.awt.*;

public class DashboardUI {

    public DashboardUI() {

        JFrame frame = new JFrame("Traffic Offense System");
        frame.setSize(900, 650);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        // 🎨 BACKGROUND (#F9F8F6)
        frame.getContentPane().setBackground(new Color(249, 248, 246));
        frame.setLayout(new BorderLayout());

        // 🔷 HEADER (#EFE9E3)
        JPanel header = new JPanel();
        header.setBackground(new Color(239, 233, 227));
        header.setPreferredSize(new Dimension(900, 80));

        JLabel title = new JLabel("Traffic Offense Management System");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.BLACK);

        header.add(title);
        frame.add(header, BorderLayout.NORTH);

        // 🔷 CENTER
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(new Color(249, 248, 246));

        // 🔲 CARD (#D9CFC7)
        JPanel card = new JPanel();
        card.setBackground(new Color(217, 207, 199));
        card.setLayout(new GridLayout(4, 2, 30, 30));
        card.setPreferredSize(new Dimension(600, 420));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 1),
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        ));

        Font btnFont = new Font("Segoe UI", Font.BOLD, 16);

        JButton btnVehicle = createButton("Add Vehicle", btnFont);
        JButton btnDriver = createButton("Add Driver", btnFont);
        JButton btnManage = createButton("Manage Records", btnFont);
        JButton btnOffense = createButton("Record Offense", btnFont);
        JButton btnSearch = createButton("Search Vehicle", btnFont);
        JButton btnAnalytics = createButton("Analytics", btnFont);
        JButton btnExit = createButton("Exit", btnFont);

        card.add(btnVehicle);
        card.add(btnDriver);
        card.add(btnManage);
        card.add(btnOffense);
        card.add(btnSearch);
        card.add(btnAnalytics);
        card.add(new JLabel());
        card.add(btnExit);

        centerPanel.add(card);
        frame.add(centerPanel, BorderLayout.CENTER);

        // 🔷 FOOTER
        JPanel footer = new JPanel();
        footer.setBackground(new Color(239, 233, 227)); // same as header

        JLabel foot = new JLabel("© Traffic System | SNJB COE");
        foot.setForeground(Color.BLACK);

        footer.add(foot);
        frame.add(footer, BorderLayout.SOUTH);

        // 🔗 ACTIONS
        btnVehicle.addActionListener(e -> new AddVehicleUI());
        btnDriver.addActionListener(e -> new AddDriverUI());
        btnManage.addActionListener(e -> new ManageRecordsUI());
        btnOffense.addActionListener(e -> new RecordOffenseUI());
        btnSearch.addActionListener(e -> new SearchUI());
        btnAnalytics.addActionListener(e -> new AnalyticsUI());

        btnExit.addActionListener(e -> System.exit(0));

        frame.setVisible(true);
    }

    // 🔥 BUTTON DESIGN (#C9B59C)
    private JButton createButton(String text, Font font) {

        JButton button = new JButton(text);
        button.setFont(font);
        button.setPreferredSize(new Dimension(220, 65));

        button.setBackground(new Color(201, 181, 156)); // #C9B59C
        button.setForeground(Color.BLACK);

        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // 🔥 HOVER EFFECT
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(217, 207, 199)); // lighter hover
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(201, 181, 156));
            }
        });

        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DashboardUI());
    }
}