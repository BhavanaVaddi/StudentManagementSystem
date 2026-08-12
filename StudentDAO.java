package com.student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDAO {

    // Insert Student
    public void insertStudent(Student student) {

        String query = "INSERT INTO student(id, name, age, course, marks) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, student.getId());
            ps.setString(2, student.getName());
            ps.setInt(3, student.getAge());
            ps.setString(4, student.getCourse());
            ps.setInt(5, student.getMarks());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Inserted Successfully.");
            }

        } catch (SQLException e) {
            System.out.println("Error : " + e.getMessage());
        }
    }

    // View All Students
    public void viewStudents() {

        String query = "SELECT * FROM student";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            if (!rs.isBeforeFirst()) {
                System.out.println("No Student Records Found.");
                return;
            }

            while (rs.next()) {

                System.out.println("--------------------------------");
                System.out.println("ID      : " + rs.getInt("id"));
                System.out.println("Name    : " + rs.getString("name"));
                System.out.println("Age     : " + rs.getInt("age"));
                System.out.println("Course  : " + rs.getString("course"));
                System.out.println("Marks   : " + rs.getInt("marks"));
            }

        } catch (SQLException e) {
            System.out.println("Error : " + e.getMessage());
        }
    }

    // Search Student by ID
    public void searchStudent(int id) {

        String query = "SELECT * FROM student WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    System.out.println("--------------------------------");
                    System.out.println("ID      : " + rs.getInt("id"));
                    System.out.println("Name    : " + rs.getString("name"));
                    System.out.println("Age     : " + rs.getInt("age"));
                    System.out.println("Course  : " + rs.getString("course"));
                    System.out.println("Marks   : " + rs.getInt("marks"));

                } else {
                    System.out.println("Student Not Found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error : " + e.getMessage());
        }
    }

    // Update Student
    public void updateStudent(Student student) {

        String query = "UPDATE student SET name=?, age=?, course=?, marks=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, student.getName());
            ps.setInt(2, student.getAge());
            ps.setString(3, student.getCourse());
            ps.setInt(4, student.getMarks());
            ps.setInt(5, student.getId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Updated Successfully.");
            } else {
                System.out.println("Student Not Found.");
            }

        } catch (SQLException e) {
            System.out.println("Error : " + e.getMessage());
        }
    }

    // Delete Student
    public void deleteStudent(int id) {

        String query = "DELETE FROM student WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

           if (rows > 0) {
                System.out.println("Student Deleted Successfully.");
            } else {
                System.out.println("Student Not Found.");
            }

        } catch (SQLException e) {
            System.out.println("Error : " + e.getMessage());
        }
    }
}