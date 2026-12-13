
import java.sql.*;
import java.util.Scanner;

public class InsertStudent {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/java_internship";
        String username = "root";
        String password = System.getenv("MYSQL_PASSWORD");

        String query = "INSERT INTO students (id, name, age, course) VALUES (?, ?, ?, ?)";

        try (
            Scanner sc = new Scanner(System.in);
            Connection con = DriverManager.getConnection(
                url, username, password);
            PreparedStatement ps = con.prepareStatement(query)
        ) {

            System.out.print("Enter student ID: ");
            ps.setInt(1, sc.nextInt());
            sc.nextLine();

            System.out.print("Enter student name: ");
            ps.setString(2, sc.nextLine());

            System.out.print("Enter student age: ");
            ps.setInt(3, sc.nextInt());
            sc.nextLine();

            System.out.print("Enter student course: ");
            ps.setString(4, sc.nextLine());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student added successfully!");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
