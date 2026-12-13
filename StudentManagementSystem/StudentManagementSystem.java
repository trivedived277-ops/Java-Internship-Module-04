
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class StudentManagementSystem {

    private static final Scanner sc = new Scanner(System.in);
    private static final StudentDAO dao = new StudentDAO();

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n================================");
            System.out.println("   STUDENT MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.println("================================");
            System.out.print("Enter your choice: ");

            try {

                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        addStudent();
                        break;

                    case 2:
                        viewStudents();
                        break;

                    case 3:
                        searchStudent();
                        break;

                    case 4:
                        updateStudent();
                        break;

                    case 5:
                        deleteStudent();
                        break;

                    case 6:
                        System.out.println("Thank you! Goodbye.");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");

            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // Add student
    private static void addStudent() throws SQLException {

        System.out.print("Enter student ID: ");
        int id = Integer.parseInt(sc.nextLine());

        Student student = readStudentDetails(id);

        if (dao.addStudent(student)) {
            System.out.println("Student added successfully!");
        }
    }

    // View all students
    private static void viewStudents() throws SQLException {

        List<Student> students = dao.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        System.out.println("\nID | Name | Age | Course");
        System.out.println("--------------------------------");

        for (Student student : students) {
            System.out.println(student);
        }
    }

    // Search student
    private static void searchStudent() throws SQLException {

        System.out.print("Enter student ID: ");
        int id = Integer.parseInt(sc.nextLine());

        Student student = dao.searchStudent(id);

        if (student != null) {
            System.out.println("Student found:");
            System.out.println(student);
        } else {
            System.out.println("Student not found!");
        }
    }

    // Update student
    private static void updateStudent() throws SQLException {

        System.out.print("Enter student ID: ");
        int id = Integer.parseInt(sc.nextLine());

        if (dao.searchStudent(id) == null) {
            System.out.println("Student not found!");
            return;
        }

        Student student = readStudentDetails(id);

        if (dao.updateStudent(student)) {
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("No changes made.");
        }
    }

    // Delete student
    private static void deleteStudent() throws SQLException {

        System.out.print("Enter student ID: ");
        int id = Integer.parseInt(sc.nextLine());

        Student student = dao.searchStudent(id);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.println(student);
        System.out.print("Confirm deletion (yes/no): ");

        if (!sc.nextLine().equalsIgnoreCase("yes")) {
            System.out.println("Deletion cancelled.");
            return;
        }

        if (dao.deleteStudent(id)) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }

    // Input validation
    private static Student readStudentDetails(int id) {

        System.out.print("Enter name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter age: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Enter course: ");
        String course = sc.nextLine().trim();

        if (id <= 0) {
            throw new IllegalArgumentException("Invalid student ID!");
        }

        if (name.isEmpty() || name.length() > 100) {
            throw new IllegalArgumentException("Invalid student name!");
        }

        if (age < 16 || age > 100) {
            throw new IllegalArgumentException("Age must be between 16 and 100!");
        }

        if (course.isEmpty() || course.length() > 50) {
            throw new IllegalArgumentException("Invalid course!");
        }

        return new Student(id, name, age, course);
    }
}
