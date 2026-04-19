package traffic_offense_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AddVehicleUI {

    public AddVehicleUI() {

        JFrame frame = new JFrame("Add Vehicle");
        frame.setSize(480, 420);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);

        // 🎨 BACKGROUND
        frame.getContentPane().setBackground(Theme.BACKGROUND);

        // 🔲 CARD PANEL
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(30, 30, 400, 320);
        panel.setBackground(Theme.CARD);
        panel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        frame.add(panel);

        // 🔤 LABELS + FIELDS
        JLabel l1 = new JLabel("Vehicle Number:");
        l1.setBounds(20, 20, 130, 25);
        l1.setFont(Theme.LABEL_FONT);

        JTextField t1 = new JTextField();
        t1.setBounds(170, 20, 180, 25);
        t1.setFont(Theme.FIELD_FONT);

        JLabel l2 = new JLabel("Owner Name:");
        l2.setBounds(20, 60, 130, 25);
        l2.setFont(Theme.LABEL_FONT);

        JTextField t2 = new JTextField();
        t2.setBounds(170, 60, 180, 25);
        t2.setFont(Theme.FIELD_FONT);

        JLabel l3 = new JLabel("Phone:");
        l3.setBounds(20, 100, 130, 25);
        l3.setFont(Theme.LABEL_FONT);

        JTextField t3 = new JTextField();
        t3.setBounds(170, 100, 180, 25);
        t3.setFont(Theme.FIELD_FONT);

        JLabel l4 = new JLabel("Address:");
        l4.setBounds(20, 140, 130, 25);
        l4.setFont(Theme.LABEL_FONT);

        JTextField t4 = new JTextField();
        t4.setBounds(170, 140, 180, 25);
        t4.setFont(Theme.FIELD_FONT);

        JLabel l5 = new JLabel("Vehicle Type:");
        l5.setBounds(20, 180, 130, 25);
        l5.setFont(Theme.LABEL_FONT);

        JTextField t5 = new JTextField();
        t5.setBounds(170, 180, 180, 25);
        t5.setFont(Theme.FIELD_FONT);

        // 🔘 BUTTON
        JButton submit = new JButton("Add Vehicle");
        submit.setBounds(120, 240, 160, 35);
        Theme.styleButton(submit);

        // ADD COMPONENTS
        panel.add(l1); panel.add(t1);
        panel.add(l2); panel.add(t2);
        panel.add(l3); panel.add(t3);
        panel.add(l4); panel.add(t4);
        panel.add(l5); panel.add(t5);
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

                    String query = "INSERT INTO vehicles (vehicle_number, owner_name, phone_number, address, vehicle_type, blacklist_status) VALUES (?, ?, ?, ?, ?, false)";

                    PreparedStatement pst = con.prepareStatement(query);
                    pst.setString(1, t1.getText());
                    pst.setString(2, t2.getText());
                    pst.setString(3, t3.getText());
                    pst.setString(4, t4.getText());
                    pst.setString(5, t5.getText());

                    pst.executeUpdate();

                    JOptionPane.showMessageDialog(frame, "Vehicle Added Successfully!");

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, ex.toString());
                }
            }
        });

        frame.setVisible(true);
    }
}