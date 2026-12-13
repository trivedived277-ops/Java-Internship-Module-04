
import java.sql.*;

public class ReadStudents {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/java_internship";
        String username = "root";
        String password = System.getenv("MYSQL_PASSWORD");

        String query = "SELECT * FROM students";

        try (
            Connection con = DriverManager.getConnection(
                url, username, password);
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query)
        ) {
            System.out.println("===== STUDENT RECORDS =====");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getInt("age") + " | " +
                    rs.getString("course")
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
