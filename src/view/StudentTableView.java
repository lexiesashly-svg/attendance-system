package view;

import java.awt.*;

import database.DatabaseConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class StudentTableView extends JFrame {

    JTable table;

    public StudentTableView() {

        setTitle("Student List");

        setSize(600, 400);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        String[] columns = {
                "Student Number",
                "Full Name",
                "Course"
        };

        DefaultTableModel model =
                new DefaultTableModel(columns, 0);

        table = new JTable(model);

        JScrollPane scrollPane =
                new JScrollPane(table);

        JPanel topPanel = new JPanel();

        JTextField searchField =
                new JTextField(15);

        JButton searchButton =
                new JButton("Search");

        topPanel.add(new JLabel("Search"));
        topPanel.add(searchField);
        topPanel.add(searchButton);

        add(topPanel, BorderLayout.NORTH);

        add(scrollPane);

        searchButton.addActionListener(e -> {

            model.setRowCount(0);

            searchStudents(model,
                    searchField.getText());
        });

        loadStudents(model);
    }


    public void loadStudents(DefaultTableModel model) {

        try {

            Connection conn =
                    DatabaseConnection.getConnection();

            Statement stmt =
                    conn.createStatement();

            ResultSet rs =
                    stmt.executeQuery("SELECT * FROM students");

            while(rs.next()) {

                String studentNumber =
                        rs.getString("student_number");

                String fullName =
                        rs.getString("full_name");

                String course =
                        rs.getString("course");

                model.addRow(new Object[] {
                        studentNumber,
                        fullName,
                        course
                });
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

        public void searchStudents(DefaultTableModel model,
                String keyword) {

            try {

                Connection conn =
                        DatabaseConnection.getConnection();

                String sql =
                        "SELECT * FROM students " +
                                "WHERE full_name ILIKE '%" +
                                keyword + "%'";

                Statement stmt =
                        conn.createStatement();

                ResultSet rs =
                        stmt.executeQuery(sql);

                while(rs.next()) {

                    model.addRow(new Object[] {

                            rs.getString("student_number"),

                            rs.getString("full_name"),

                            rs.getString("course")
                    });
                }

            } catch (Exception e) {

                e.printStackTrace();
            }
        }

    }


