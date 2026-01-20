package practice_program;

import java.sql.*;
import java.util.Scanner;

public class StudentManagementSystem {

    // Database details
    static final String URL = "jdbc:mysql://localhost:3306/demo_db";
    static final String USER = "root";
    static final String PASS = "root";

    static Connection con;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USER, PASS);

            while (true) {
                System.out.println("\n********** Welcome To Student Management System **********");
                System.out.println("1. Get all student data");
                System.out.println("2. Get student by ID");
                System.out.println("3. Save student");
                System.out.println("4. Update student name, age & marks");
                System.out.println("5. Delete student");
                System.out.println("6. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        getAllStudents();
                        break;
                    case 2:
                        getStudentById();
                        break;
                    case 3:
                        saveStudent();
                        break;
                    case 4:
                        updateStudent();
                        break;
                    case 5:
                        deleteStudent();
                        break;
                    case 6:
                        System.out.println("Thank You!");
                        con.close();
                        System.exit(0);
                    default:
                        System.out.println("Invalid Choice");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 1. Get all students
    static void getAllStudents() throws Exception {

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM student");

        System.out.println("ID\tName\tAge\tMarks");
        System.out.println("-----------------------------------");

        while (rs.next()) {
            System.out.println(
                rs.getInt("id") + "\t" +
                rs.getString("name") + "\t" +
                rs.getInt("age") + "\t" +
                rs.getDouble("marks")
            );
        }
    }

    // 2. Get student by ID
    static void getStudentById() throws Exception {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM student WHERE id=?"
        );
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("\nID: " + rs.getInt("id"));
            System.out.println("Name: " + rs.getString("name"));
            System.out.println("Age: " + rs.getInt("age"));
            System.out.println("Marks: " + rs.getDouble("marks"));
        } else {
            System.out.println("Student Not Found");
        }
    }

    // 3. Save student
    static void saveStudent() throws Exception {

        sc.nextLine(); // clear buffer

        System.out.print("Enter Student Full Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO student(name, age, marks) VALUES (?, ?, ?)"
        );

        ps.setString(1, name);
        ps.setInt(2, age);
        ps.setDouble(3, marks);

        ps.executeUpdate();
        System.out.println("Student Saved Successfully");
    }

    // 4. Update student NAME, AGE & MARKS
    static void updateStudent() throws Exception {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        sc.nextLine(); // clear buffer

        System.out.print("Enter New Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Age: ");
        int age = sc.nextInt();

        System.out.print("Enter New Marks: ");
        double marks = sc.nextDouble();

        PreparedStatement ps = con.prepareStatement(
            "UPDATE student SET name=?, age=?, marks=? WHERE id=?"
        );

        ps.setString(1, name);
        ps.setInt(2, age);
        ps.setDouble(3, marks);
        ps.setInt(4, id);

        int result = ps.executeUpdate();

        if (result > 0)
            System.out.println("Student Updated Successfully");
        else
            System.out.println("Student Not Found");
    }

    // 5. Delete student
    static void deleteStudent() throws Exception {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        PreparedStatement ps = con.prepareStatement(
            "DELETE FROM student WHERE id=?"
        );

        ps.setInt(1, id);

        int result = ps.executeUpdate();

        if (result > 0)
            System.out.println("Student Deleted Successfully");
        else
            System.out.println("Student Not Found");
    }
}
