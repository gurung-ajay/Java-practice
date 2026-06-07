import java.sql.*;

public class Main {
    public static void main(String[] args) {
        /*
         import package
         load and register
         create connection
         create statement
         execute statement
         process the results
         close
        */

        String url = System.getenv("DB_URL") != null
                ? System.getenv("DB_URL")
                : "jdbc:postgresql://localhost:5432/demo";
        String uname = System.getenv("DB_USER") != null
                ? System.getenv("DB_USER")
                : "postgres";
        String pass = System.getenv("DB_PASSWORD");
        if (pass == null || pass.isEmpty()) {
            System.err.println("Error: DB_PASSWORD environment variable is not set.");
            System.exit(1);
        }

        String sql = "SELECT sname FROM student WHERE sid = ?";

        try (Connection con = DriverManager.getConnection(url, uname, pass);
             PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.println("Connection established");

            ps.setInt(1, 1);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String name = rs.getString("sname");
                    System.out.println("Name of a student is " + name);
                } else {
                    System.out.println("No student found with sid=1");
                }
            }

        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
            System.exit(1);
        }

        System.out.println("Connection closed");
    }
}