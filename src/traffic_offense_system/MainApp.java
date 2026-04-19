package traffic_offense_system;

import java.sql.Connection;
import java.sql.DriverManager;

public class MainApp {

    // 🔥 GLOBAL CONNECTION (used by all UI screens)
    public static Connection con;

    public static void main(String[] args) {

        try {
            // Load driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to DB
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/traffic_system",
                "root",
                "Fortnight#24"
            );

            System.out.println("Database Connected!");

            // 🚀 START UI
            new DashboardUI();

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}