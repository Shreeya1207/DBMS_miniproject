package traffic_offense_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class SearchUI {

    public SearchUI() {

        JFrame frame = new JFrame("Search Vehicle");
        frame.setSize(650, 520);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);

        // 🎨 BACKGROUND
        frame.getContentPane().setBackground(Theme.BACKGROUND);

        // 🔲 CARD PANEL
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(20, 20, 600, 450);
        panel.setBackground(Theme.CARD);
        panel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        frame.add(panel);

        // 🔤 INPUT
        JLabel l1 = new JLabel("Enter Vehicle Number:");
        l1.setBounds(30, 20, 200, 25);
        l1.setFont(Theme.LABEL_FONT);

        JTextField t1 = new JTextField();
        t1.setBounds(230, 20, 200, 25);
        t1.setFont(Theme.FIELD_FONT);

        // 🔘 BUTTON
        JButton searchBtn = new JButton("Search");
        searchBtn.setBounds(250, 60, 120, 35);
        Theme.styleButton(searchBtn);

        // 📄 RESULT AREA
        JTextArea area = new JTextArea();
        area.setFont(new Font("Consolas", Font.PLAIN, 13));
        area.setEditable(false);
        area.setBackground(Color.WHITE);
        area.setForeground(Color.BLACK);

        JScrollPane pane = new JScrollPane(area);
        pane.setBounds(30, 110, 540, 300);

        // ADD COMPONENTS
        panel.add(l1);
        panel.add(t1);
        panel.add(searchBtn);
        panel.add(pane);

        // 🔥 SEARCH LOGIC (UNCHANGED)
        searchBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    Connection con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/traffic_system",
                        "root",
                        "Fortnight#24"
                    );

                    Statement stmt = con.createStatement();

                    String vno = t1.getText();

                    ResultSet rs = stmt.executeQuery(
                        "SELECT v.*, d.driver_name, vi.violation_type, vi.fine_amount, o.date, o.status " +
                        "FROM vehicles v " +
                        "LEFT JOIN offense_records o ON v.vehicle_id=o.vehicle_id " +
                        "LEFT JOIN drivers d ON o.driver_id=d.driver_id " +
                        "LEFT JOIN violations vi ON o.violation_id=vi.violation_id " +
                        "WHERE v.vehicle_number='" + vno + "'");

                    area.setText("");

                    boolean found = false;
                    boolean headerPrinted = false;

                    while (rs.next()) {
                        found = true;

                        if (!headerPrinted) {
                            area.append("=== VEHICLE DETAILS ===\n");
                            area.append("Owner: " + rs.getString("owner_name") + "\n");
                            area.append("Phone: " + rs.getString("phone_number") + "\n");
                            area.append("Blacklist: " + (rs.getBoolean("blacklist_status") ? "YES" : "NO") + "\n\n");
                            area.append("--- OFFENSES ---\n");
                            headerPrinted = true;
                        }

                        if (rs.getString("violation_type") != null) {
                            area.append(
                                rs.getString("driver_name") + " | " +
                                rs.getString("violation_type") + " | ₹" +
                                rs.getDouble("fine_amount") + " | " +
                                rs.getDate("date") + " | " +
                                rs.getString("status") + "\n"
                            );
                        }
                    }

                    if (!found) {
                        area.setText("Vehicle not found!");
                        return;
                    }

                    // 🔹 TOTAL FINE
                    ResultSet total = stmt.executeQuery(
                        "SELECT SUM(vi.fine_amount) FROM offense_records o " +
                        "JOIN violations vi ON o.violation_id=vi.violation_id " +
                        "JOIN vehicles v ON o.vehicle_id=v.vehicle_id " +
                        "WHERE v.vehicle_number='" + vno + "'");

                    if (total.next()) {
                        area.append("\nTotal Fine: ₹" + total.getDouble(1));
                    }

                } catch (Exception ex) {
                    area.setText(ex.toString());
                }
            }
        });

        frame.setVisible(true);
    }
}