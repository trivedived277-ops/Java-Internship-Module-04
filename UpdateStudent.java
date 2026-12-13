
import java.sql.*;
import java.util.Scanner;

public class UpdateStudent {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/java_internship";
        String username = "root";
        String password = System.getenv("MYSQL_PASSWORD");

        String query = "UPDATE students SET course = ? WHERE id = ?";

        try (
            Scanner sc = new Scanner(System.in);
            Connection con = DriverManager.getConnection(
                url, username, password);
            PreparedStatement ps = con.prepareStatement(query)
        ) {

            System.out.print("Enter student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter new course: ");
            String course = sc.nextLine();

            ps.setString(1, course);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student updated successfully!");
            } else {
                System.out.println("No student record updated!");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
