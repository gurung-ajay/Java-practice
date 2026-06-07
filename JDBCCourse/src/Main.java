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

        String url = "jdbc:postgresql://localhost:5432/demo";
        String uname = "postgres";
        String pass = "password";
        String sql = "select sname from student where sid=1";

        try (Connection con = DriverManager.getConnection(url, uname, pass)) {
            System.out.println("Connection established");

            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {

                if (rs.next()) {
                    String name = rs.getString("sname");
                    System.out.println("Name of a student is " + name);
                } else {
                    System.out.println("No student found with sid=1");
                }
            } catch (SQLException e) {
                System.err.println("Failed to execute query: " + e.getMessage());
            }
        } catch (SQLException e) {
            System.err.println("Failed to connect to database: " + e.getMessage());
        }

        System.out.println("Connection closed");
    }
}