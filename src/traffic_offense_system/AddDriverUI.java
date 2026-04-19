package traffic_offense_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AddDriverUI {

    public AddDriverUI() {

        JFrame frame = new JFrame("Add Driver");
        frame.setSize(450, 380);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);

        // 🎨 BACKGROUND
        frame.getContentPane().setBackground(Theme.BACKGROUND);

        // 🔲 CARD PANEL
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(30, 30, 370, 280);
        panel.setBackground(Theme.CARD);
        panel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        frame.add(panel);

        // 🔤 LABELS + FIELDS
        JLabel l1 = new JLabel("Driver Name:");
        l1.setBounds(20, 20, 120, 25);
        l1.setFont(Theme.LABEL_FONT);

        JTextField t1 = new JTextField();
        t1.setBounds(160, 20, 170, 25);
        t1.setFont(Theme.FIELD_FONT);

        JLabel l2 = new JLabel("License Number:");
        l2.setBounds(20, 60, 130, 25);
        l2.setFont(Theme.LABEL_FONT);

        JTextField t2 = new JTextField();
        t2.setBounds(160, 60, 170, 25);
        t2.setFont(Theme.FIELD_FONT);

        JLabel l3 = new JLabel("Phone:");
        l3.setBounds(20, 100, 120, 25);
        l3.setFont(Theme.LABEL_FONT);

        JTextField t3 = new JTextField();
        t3.setBounds(160, 100, 170, 25);
        t3.setFont(Theme.FIELD_FONT);

        JLabel l4 = new JLabel("Address:");
        l4.setBounds(20, 140, 120, 25);
        l4.setFont(Theme.LABEL_FONT);

        JTextField t4 = new JTextField();
        t4.setBounds(160, 140, 170, 25);
        t4.setFont(Theme.FIELD_FONT);

        // 🔘 BUTTON
        JButton submit = new JButton("Add Driver");
        submit.setBounds(100, 200, 150, 35);
        Theme.styleButton(submit);

        // ADD TO PANEL
        panel.add(l1); panel.add(t1);
        panel.add(l2); panel.add(t2);
        panel.add(l3); panel.add(t3);
        panel.add(l4); panel.add(t4);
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

                    String query = "INSERT INTO drivers (driver_name, license_number, phone_number, address) VALUES (?, ?, ?, ?)";

                    PreparedStatement pst = con.prepareStatement(query);
                    pst.setString(1, t1.getText());
                    pst.setString(2, t2.getText());
                    pst.setString(3, t3.getText());
                    pst.setString(4, t4.getText());

                    pst.executeUpdate();

                    JOptionPane.showMessageDialog(frame, "Driver Added Successfully!");

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, ex.toString());
                }
            }
        });

        frame.setVisible(true);
    }
}