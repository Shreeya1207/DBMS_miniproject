package traffic_offense_system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class AnalyticsUI extends JPanel {

    int vehicles = 0;
    int drivers = 0;
    int offenses = 0;

    int paid = 0;
    int unpaid = 0;

    public AnalyticsUI() {

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/traffic_system",
                    "root",
                    "Fortnight#24");

            Statement stmt = con.createStatement();

            ResultSet v = stmt.executeQuery("SELECT COUNT(*) FROM vehicles");
            if (v.next()) vehicles = v.getInt(1);

            ResultSet d = stmt.executeQuery("SELECT COUNT(*) FROM drivers");
            if (d.next()) drivers = d.getInt(1);

            ResultSet o = stmt.executeQuery("SELECT COUNT(*) FROM offense_records");
            if (o.next()) offenses = o.getInt(1);

            ResultSet p1 = stmt.executeQuery("SELECT COUNT(*) FROM offense_records WHERE status='Paid'");
            if (p1.next()) paid = p1.getInt(1);

            ResultSet p2 = stmt.executeQuery("SELECT COUNT(*) FROM offense_records WHERE status='Unpaid'");
            if (p2.next()) unpaid = p2.getInt(1);

        } catch (Exception e) {
            System.out.println(e);
        }

        JFrame frame = new JFrame("Analytics Dashboard");
        frame.setSize(900, 550);
        frame.setLocationRelativeTo(null);
        frame.add(this);
        frame.setVisible(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        setBackground(new Color(245, 247, 250));

        drawBarSection(g);
        drawPieSection(g);
    }

    // 📊 LEFT SIDE BAR CHART
    private void drawBarSection(Graphics g) {

        int sectionX = 50;
        int sectionWidth = 400;

        g.setFont(new Font("Segoe UI", Font.BOLD, 16));
        g.setColor(Color.BLACK);
        g.drawString("System Overview", sectionX + 100, 40);

        int baseY = 400;
        int barWidth = 70;
        int gap = 60;

        int max = Math.max(vehicles, Math.max(drivers, offenses));
        double scale = (max == 0) ? 0 : 200.0 / max;

        int startX = sectionX + 40;

        drawBar(g, startX, baseY, vehicles, scale, barWidth, "Vehicles");
        drawBar(g, startX + barWidth + gap, baseY, drivers, scale, barWidth, "Drivers");
        drawBar(g, startX + 2 * (barWidth + gap), baseY, offenses, scale, barWidth, "Offenses");
    }

    private void drawBar(Graphics g, int x, int baseY, int value, double scale, int width, String label) {

        int height = (int) (value * scale);

        g.setColor(new Color(99, 102, 241));
        g.fillRect(x, baseY - height, width, height);

        g.setColor(Color.BLACK);
        g.drawString(String.valueOf(value), x + 20, baseY - height - 5);
        g.drawString(label, x + 5, baseY + 20);
    }

    // 🥧 RIGHT SIDE PIE CHART
    private void drawPieSection(Graphics g) {

        int centerX = 650;
        int centerY = 250;
        int size = 200;

        g.setFont(new Font("Segoe UI", Font.BOLD, 16));
        g.setColor(Color.BLACK);
        g.drawString("Fine Status", centerX - 50, 50);

        int total = paid + unpaid;

        if (total == 0) {
            g.drawString("No Data", centerX - 30, centerY);
            return;
        }

        int paidAngle = (int) ((paid * 360.0) / total);

        // Paid
        g.setColor(new Color(34, 197, 94));
        g.fillArc(centerX - size / 2, centerY - size / 2, size, size, 0, paidAngle);

        // Unpaid
        g.setColor(new Color(239, 68, 68));
        g.fillArc(centerX - size / 2, centerY - size / 2, size, size, paidAngle, 360 - paidAngle);

        // Legend
        g.setColor(Color.BLACK);
        g.drawString("Paid: " + paid, centerX - 40, centerY + 140);
        g.drawString("Unpaid: " + unpaid, centerX - 40, centerY + 160);

        // Color indicators
        g.setColor(new Color(34, 197, 94));
        g.fillRect(centerX - 70, centerY + 130, 10, 10);

        g.setColor(new Color(239, 68, 68));
        g.fillRect(centerX - 70, centerY + 150, 10, 10);
    }
}