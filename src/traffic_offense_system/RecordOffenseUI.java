package traffic_offense_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class RecordOffenseUI {

    public RecordOffenseUI() {

        JFrame frame = new JFrame("Record Offense");
        frame.setSize(480, 340);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);

        // 🎨 BACKGROUND
        frame.getContentPane().setBackground(Theme.BACKGROUND);

        // 🔲 CARD PANEL
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(30, 30, 400, 240);
        panel.setBackground(Theme.CARD);
        panel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        frame.add(panel);

        // 🔤 LABELS + FIELDS
        JLabel l1 = new JLabel("Vehicle Number:");
        l1.setBounds(20, 20, 140, 25);
        l1.setFont(Theme.LABEL_FONT);

        JTextField t1 = new JTextField();
        t1.setBounds(170, 20, 180, 25);
        t1.setFont(Theme.FIELD_FONT);

        JLabel l2 = new JLabel("Driver License:");
        l2.setBounds(20, 70, 140, 25);
        l2.setFont(Theme.LABEL_FONT);

        JTextField t2 = new JTextField();
        t2.setBounds(170, 70, 180, 25);
        t2.setFont(Theme.FIELD_FONT);

        JLabel l3 = new JLabel("Violation Type:");
        l3.setBounds(20, 120, 140, 25);
        l3.setFont(Theme.LABEL_FONT);

        JTextField t3 = new JTextField();
        t3.setBounds(170, 120, 180, 25);
        t3.setFont(Theme.FIELD_FONT);

        // 🔘 BUTTON
        JButton submit = new JButton("Record Offense");
        submit.setBounds(120, 170, 170, 35);
        Theme.styleButton(submit);

        // ADD COMPONENTS
        panel.add(l1); panel.add(t1);
        panel.add(l2); panel.add(t2);
        panel.add(l3); panel.add(t3);
        panel.add(submit);

        // 🔥 BUTTON LOGIC (UNCHANGED)
        submit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    Connection con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/traffic_system",
                        "root",
                        "Fortnight#24"
                    );

                    Statement stmt = con.createStatement();

                    // 🔹 Get vehicle_id
                    ResultSet vrs = stmt.executeQuery(
                        "SELECT vehicle_id FROM vehicles WHERE vehicle_number='" + t1.getText() + "'");
                    if (!vrs.next()) {
                        JOptionPane.showMessageDialog(frame, "Vehicle not found!");
                        return;
                    }
                    int vid = vrs.getInt(1);

                    // 🔹 Get driver_id
                    ResultSet drs = stmt.executeQuery(
                        "SELECT driver_id FROM drivers WHERE license_number='" + t2.getText() + "'");
                    if (!drs.next()) {
                        JOptionPane.showMessageDialog(frame, "Driver not found!");
                        return;
                    }
                    int did = drs.getInt(1);

                    // 🔹 Get violation_id
                    ResultSet virs = stmt.executeQuery(
                        "SELECT violation_id FROM violations WHERE violation_type='" + t3.getText() + "'");
                    if (!virs.next()) {
                        JOptionPane.showMessageDialog(frame, "Violation not found!");
                        return;
                    }
                    int viid = virs.getInt(1);

                    String date = java.time.LocalDate.now().toString();

                    // 🔹 Insert offense
                    stmt.executeUpdate(
                        "INSERT INTO offense_records (vehicle_id, driver_id, violation_id, date, status) VALUES (" +
                        vid + "," + did + "," + viid + ",'" + date + "','Unpaid')");

                    // 🔥 BLACKLIST LOGIC
                    ResultSet r = stmt.executeQuery(
                        "SELECT COUNT(*) FROM offense_records WHERE vehicle_id=" + vid + " AND status='Unpaid'");

                    if (r.next() && r.getInt(1) >= 3) {
                        stmt.executeUpdate(
                            "UPDATE vehicles SET blacklist_status=true WHERE vehicle_id=" + vid);
                        JOptionPane.showMessageDialog(frame, "🚫 Vehicle BLACKLISTED!");
                    } else {
                        JOptionPane.showMessageDialog(frame, "Offense Recorded!");
                    }

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, ex.toString());
                }
            }
        });

        frame.setVisible(true);
    }
}