
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/java_internship";
        String username = "root";
        String password = System.getenv("MYSQL_PASSWORD");

        try (Connection connection =
                DriverManager.getConnection(url, username, password)) {

            System.out.println("Database connected successfully!");

        } catch (SQLException e) {
            System.out.println("Connection failed!");
            System.out.println(e.getMessage());
        }
    }
}
