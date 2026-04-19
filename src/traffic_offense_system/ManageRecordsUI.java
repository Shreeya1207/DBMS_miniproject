package traffic_offense_system;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ManageRecordsUI {

    JFrame frame;

    JTable vehicleTable, driverTable, offenseTable;

    DefaultTableModel vehicleModel, driverModel, offenseModel;

    public ManageRecordsUI() {

        frame = new JFrame("Manage Records");
        frame.setSize(1000, 650);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setBounds(10, 10, 960, 580);

        tabs.add("Vehicles", vehiclePanel());
        tabs.add("Drivers", driverPanel());
        tabs.add("Offenses", offensePanel());

        frame.add(tabs);
        frame.setVisible(true);
    }

    // ================= VEHICLES =================
    JPanel vehiclePanel() {

        JPanel panel = new JPanel(null);

        vehicleModel = new DefaultTableModel(new String[]{
                "ID", "Number", "Owner", "Phone", "Address", "Type"
        }, 0);

        vehicleTable = new JTable(vehicleModel);
        JScrollPane sp = new JScrollPane(vehicleTable);
        sp.setBounds(20, 20, 900, 350);

        JButton refresh = new JButton("Refresh");
        JButton update = new JButton("Update");
        JButton delete = new JButton("Delete");

        refresh.setBounds(20, 400, 120, 30);
        update.setBounds(160, 400, 120, 30);
        delete.setBounds(300, 400, 120, 30);

        panel.add(sp);
        panel.add(refresh);
        panel.add(update);
        panel.add(delete);

        refresh.addActionListener(e -> loadVehicles());
        update.addActionListener(e -> updateVehicle());
        delete.addActionListener(e -> deleteVehicle());

        loadVehicles();

        return panel;
    }

    void loadVehicles() {
        try {
            vehicleModel.setRowCount(0);

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/traffic_system",
                    "root",
                    "Fortnight#24"
            );

            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM vehicles");

            while (rs.next()) {
                vehicleModel.addRow(new Object[]{
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getString(4),
                        rs.getString(5),
                        rs.getString(6)
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, e.toString());
        }
    }

    void updateVehicle() {
        try {
            int row = vehicleTable.getSelectedRow();
            if (row == -1) return;

            int id = (int) vehicleModel.getValueAt(row, 0);

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/traffic_system",
                    "root",
                    "Fortnight#24"
            );

            PreparedStatement pst = con.prepareStatement(
                    "UPDATE vehicles SET owner_name=?, phone_number=?, address=?, vehicle_type=? WHERE vehicle_id=?"
            );

            pst.setString(1, vehicleModel.getValueAt(row, 2).toString());
            pst.setString(2, vehicleModel.getValueAt(row, 3).toString());
            pst.setString(3, vehicleModel.getValueAt(row, 4).toString());
            pst.setString(4, vehicleModel.getValueAt(row, 5).toString());
            pst.setInt(5, id);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(frame, "Vehicle Updated");
            loadVehicles();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, e.toString());
        }
    }

    void deleteVehicle() {
        try {
            int row = vehicleTable.getSelectedRow();
            if (row == -1) return;

            int id = (int) vehicleModel.getValueAt(row, 0);

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/traffic_system",
                    "root",
                    "Fortnight#24"
            );

            // 🔥 CHILD FIRST
            PreparedStatement pst1 = con.prepareStatement(
                    "DELETE FROM offense_records WHERE vehicle_id=?"
            );
            pst1.setInt(1, id);
            pst1.executeUpdate();

            // 🔥 PARENT
            PreparedStatement pst2 = con.prepareStatement(
                    "DELETE FROM vehicles WHERE vehicle_id=?"
            );
            pst2.setInt(1, id);
            pst2.executeUpdate();

            JOptionPane.showMessageDialog(frame, "Vehicle Deleted");
            loadVehicles();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, e.toString());
        }
    }

    // ================= DRIVERS =================
    JPanel driverPanel() {

        JPanel panel = new JPanel(null);

        driverModel = new DefaultTableModel(new String[]{
                "ID", "Name", "License", "Phone", "Address"
        }, 0);

        driverTable = new JTable(driverModel);
        JScrollPane sp = new JScrollPane(driverTable);
        sp.setBounds(20, 20, 900, 350);

        JButton refresh = new JButton("Refresh");
        JButton update = new JButton("Update");
        JButton delete = new JButton("Delete");

        refresh.setBounds(20, 400, 120, 30);
        update.setBounds(160, 400, 120, 30);
        delete.setBounds(300, 400, 120, 30);

        panel.add(sp);
        panel.add(refresh);
        panel.add(update);
        panel.add(delete);

        refresh.addActionListener(e -> loadDrivers());
        update.addActionListener(e -> updateDriver());
        delete.addActionListener(e -> deleteDriver());

        loadDrivers();

        return panel;
    }

    void loadDrivers() {
        try {
            driverModel.setRowCount(0);

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/traffic_system",
                    "root",
                    "Fortnight#24"
            );

            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM drivers");

            while (rs.next()) {
                driverModel.addRow(new Object[]{
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getString(4),
                        rs.getString(5)
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, e.toString());
        }
    }

    void updateDriver() {
        try {
            int row = driverTable.getSelectedRow();
            if (row == -1) return;

            int id = (int) driverModel.getValueAt(row, 0);

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/traffic_system",
                    "root",
                    "Fortnight#24"
            );

            PreparedStatement pst = con.prepareStatement(
                    "UPDATE drivers SET driver_name=?, license_number=?, phone_number=?, address=? WHERE driver_id=?"
            );

            pst.setString(1, driverModel.getValueAt(row, 1).toString());
            pst.setString(2, driverModel.getValueAt(row, 2).toString());
            pst.setString(3, driverModel.getValueAt(row, 3).toString());
            pst.setString(4, driverModel.getValueAt(row, 4).toString());
            pst.setInt(5, id);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(frame, "Driver Updated");
            loadDrivers();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, e.toString());
        }
    }

    void deleteDriver() {
        try {
            int row = driverTable.getSelectedRow();
            if (row == -1) return;

            int id = (int) driverModel.getValueAt(row, 0);

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/traffic_system",
                    "root",
                    "Fortnight#24"
            );

            PreparedStatement pst1 = con.prepareStatement(
                    "DELETE FROM offense_records WHERE driver_id=?"
            );
            pst1.setInt(1, id);
            pst1.executeUpdate();

            PreparedStatement pst2 = con.prepareStatement(
                    "DELETE FROM drivers WHERE driver_id=?"
            );
            pst2.setInt(1, id);
            pst2.executeUpdate();

            JOptionPane.showMessageDialog(frame, "Driver Deleted");
            loadDrivers();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, e.toString());
        }
    }

    // ================= OFFENSES =================
    JPanel offensePanel() {

        JPanel panel = new JPanel(null);

        offenseModel = new DefaultTableModel(new String[]{
                "Offense ID", "Vehicle ID", "Driver ID", "Violation ID", "Date", "Status"
        }, 0);

        offenseTable = new JTable(offenseModel);
        JScrollPane sp = new JScrollPane(offenseTable);
        sp.setBounds(20, 20, 900, 350);

        JButton refresh = new JButton("Refresh");
        JButton markPaid = new JButton("Mark Paid");

        refresh.setBounds(20, 400, 120, 30);
        markPaid.setBounds(160, 400, 150, 30);

        panel.add(sp);
        panel.add(refresh);
        panel.add(markPaid);

        refresh.addActionListener(e -> loadOffenses());
        markPaid.addActionListener(e -> markPaid());

        loadOffenses();

        return panel;
    }

    void loadOffenses() {
        try {
            offenseModel.setRowCount(0);

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/traffic_system",
                    "root",
                    "Fortnight#24"
            );

            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM offense_records");

            while (rs.next()) {
                offenseModel.addRow(new Object[]{
                        rs.getInt(1),
                        rs.getInt(2),
                        rs.getInt(3),
                        rs.getInt(4),
                        rs.getDate(5),
                        rs.getString(6)
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, e.toString());
        }
    }

    void markPaid() {
        try {
            int row = offenseTable.getSelectedRow();
            if (row == -1) return;

            int id = (int) offenseModel.getValueAt(row, 0);

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/traffic_system",
                    "root",
                    "Fortnight#24"
            );

            PreparedStatement pst = con.prepareStatement(
                    "UPDATE offense_records SET status='Paid' WHERE offense_id=?"
            );

            pst.setInt(1, id);
            pst.executeUpdate();

            JOptionPane.showMessageDialog(frame, "Marked as Paid");
            loadOffenses();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, e.toString());
        }
    }
}