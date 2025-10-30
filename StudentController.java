package controller;
import dao.StudentDAO;
import model.Student;
import java.sql.*;
import java.util.*;

public class StudentController {
    private StudentDAO dao;

    public StudentController(Connection conn) {
        dao = new StudentDAO(conn);
    }

    public void addStudent(String name, double marks) throws SQLException {
        dao.addStudent(new Student(name, marks));
        System.out.println("✅ Student added successfully.");
    }

    public void showStudents() throws SQLException {
        List<Student> list = dao.getAllStudents();
        System.out.println("\n--- Student List ---");
        list.forEach(System.out::println);
    }
}