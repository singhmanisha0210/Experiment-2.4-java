package view;
import controller.StudentController;
import java.sql.*;
import java.util.*;

public class StudentView {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String password = "yourpassword";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Scanner sc = new Scanner(System.in)) {

            StudentController controller = new StudentController(conn);

            while (true) {
                System.out.println("\n--- Student Management System ---");
                System.out.println("1. Add Student");
                System.out.println("2. View All Students");
                System.out.println("3. Exit");
                System.out.print("Enter choice: ");
                int ch = sc.nextInt();

                switch (ch) {
                    case 1 -> {
                        System.out.print("Enter name: ");
                        String name = sc.next();
                        System.out.print("Enter marks: ");
                        double marks = sc.nextDouble();
                        controller.addStudent(name, marks);
                    }
                    case 2 -> controller.showStudents();
                    case 3 -> System.exit(0);
                    default -> System.out.println("❌ Invalid choice!");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}