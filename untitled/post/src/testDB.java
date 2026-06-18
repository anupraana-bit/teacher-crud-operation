import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class testDB {

    public static void main(String[] args) {

        String url = "jdbc:postgresql://localhost:5432/mydb"; // Replace mydb
        String username = "postgres";                         // Replace username
        String password = "your_password";                   // Replace password

        try {
            // Connect to PostgreSQL
            Connection conn = DriverManager.getConnection(url, username, password);

            System.out.println("✅ Connected to PostgreSQL successfully!");

            // Execute a test query
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT version()");

            if (rs.next()) {
                System.out.println("PostgreSQL Version:");
                System.out.println(rs.getString(1));
            }

            // Close resources
            rs.close();
            stmt.close();
            conn.close();

            System.out.println("✅ Connection closed.");

        } catch (Exception e) {
            System.out.println("❌ Connection failed!");
            e.printStackTrace();
        }
    }
}

