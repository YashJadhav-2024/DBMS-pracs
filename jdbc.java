package mysqlass;

// Compile: javac -cp ".;mysql-connector-java-8.0.22.jar" jdbc.java
// Run: java -cp ".;mysql-connector-java-8.0.22.jar" mysqlass.jdbc

import java.sql.*;
import java.util.Scanner;

public class jdbc {

    // Database credentials
    static final String URL = "jdbc:mysql://localhost:3306/te31414_db";
    static final String USER = "aditya";
    static final String PASSWORD = "aditya";

    public static void main(String[] args) {
        try (
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            Scanner sc = new Scanner(System.in) ) {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Load MySQL JDBC Driver
            System.out.println("✅ Connected to te31414_db database!");

            int choice;
            do {
                System.out.println("\n--- Student Management ---");
                System.out.println("1. Insert Student");
                System.out.println("2. Update Student");
                System.out.println("3. Delete Student");
                System.out.println("4. View All Students");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");

                choice = sc.nextInt();
                sc.nextLine(); // consume newline

                switch (choice) {
                    case 1:
                        insertStudent(conn, sc);
                        break;
                    case 2:
                        updateStudent(conn, sc);
                        break;
                    case 3:
                        deleteStudent(conn, sc);
                        break;
                    case 4:
                        viewStudents(conn);
                        break;
                    case 5:
                        System.out.println("Exiting...");
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }
            } while (choice != 5);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Insert a new student record
    static void insertStudent(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter age: ");
        int age = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter course: ");
        String course = sc.nextLine();

        String sql = "INSERT INTO students(name, age, course) VALUES (?, ?, ?)";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, name);
            pst.setInt(2, age);
            pst.setString(3, course);
            int rows = pst.executeUpdate();
            System.out.println(rows + " student(s) inserted successfully!");
        }
    }

    // Update an existing student's course
    static void updateStudent(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter student ID to update: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter new course: ");
        String course = sc.nextLine();

        String sql = "UPDATE students SET course = ? WHERE id = ?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, course);
            pst.setInt(2, id);
            int rows = pst.executeUpdate();
            System.out.println(rows + " student(s) updated successfully!");
        }
    }

    // Delete a student by ID
    static void deleteStudent(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter student ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline

        String sql = "DELETE FROM students WHERE id = ?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, id);
            int rows = pst.executeUpdate();
            System.out.println(rows + " student(s) deleted successfully!");
        }
    }

    // View all students
    static void viewStudents(Connection conn) throws SQLException {
        String sql = "SELECT * FROM students";
        try (
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql)
        ) {
            System.out.println("\nID | Name              | Age | Course");
            System.out.println("-------------------------------------------");

            while (rs.next()) {
                System.out.printf(
                    "%d |      %s | %d | %s",
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("course")
                );
            }
        }
    }
}
