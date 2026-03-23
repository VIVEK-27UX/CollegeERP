package collegeapplication.common;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataBaseConnection {
    private static Connection con;

    public static Connection getConnection() {
        try {
            // Check if connection is already active
            if (con != null && !con.isClosed()) {
                return con;
            }

            // Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connection URL with all fixes for SSL and Timezone
            String url = "jdbc:mysql://localhost:3306/college_erp?" +
                    "useSSL=false&" +
                    "allowPublicKeyRetrieval=true&" +
                    "serverTimezone=UTC";

            // Establish connection with your verified password
            con = DriverManager.getConnection(url, "root", "Btech2028@");

        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Database Connection Failed: " + e.getMessage());
            e.printStackTrace();
        }
        return con;
    }

    public static boolean checkconnection() {
        return getConnection() != null;
    }
}