import collegeapplication.common.DataBaseConnection;
import java.sql.Connection;

public class ConnectionTester {
    public static void main(String[] args) {
        System.out.println("Starting Connection Test...");

        if (DataBaseConnection.checkconnection()) {
            System.out.println("--------------------------------------------");
            System.out.println("SUCCESS: Java is talking to your MySQL CMD!");
            System.out.println("Database 'college_erp' is CONNECTED.");
            System.out.println("--------------------------------------------");
        } else {
            System.out.println("--------------------------------------------");
            System.out.println("FAILURE: Connection Failed.");
            System.out.println("REASON: Is MySQL running in your CMD?");
            System.out.println("Check: 'mysql -u root' should work in CMD.");
            System.out.println("--------------------------------------------");
        }
    }
}