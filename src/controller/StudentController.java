package controller;

import database.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class StudentController {

    public void saveStudent(String studentNumber,
                            String fullName,
                            String course) {

        try {

            Connection conn =
                    DatabaseConnection.getConnection();

            String sql =
                    "INSERT INTO students(student_number, full_name, course) VALUES (?, ?, ?)";

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setString(1, studentNumber);
            pst.setString(2, fullName);
            pst.setString(3, course);

            pst.executeUpdate();

            System.out.println("STUDENT SAVED!");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}