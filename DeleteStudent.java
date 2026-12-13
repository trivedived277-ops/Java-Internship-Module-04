
import java.sql.*;
import java.util.Scanner;

public class DeleteStudent {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/java_internship";
        String username = "root";
        String password = System.getenv("MYSQL_PASSWORD");

        String query = "DELETE FROM students WHERE id = ?";

        try (
            Scanner sc = new Scanner(System.in);
            Connection con = DriverManager.getConnection(
                url, username, password);
            PreparedStatement ps = con.prepareStatement(query)
        ) {

            System.out.print("Enter student ID to delete: ");
            int id = sc.nextInt();

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Student not found!");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
