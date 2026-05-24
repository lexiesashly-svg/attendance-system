package view;

import controller.StudentController;

import javax.swing.*;

public class StudentView extends JFrame {

    public StudentView() {

        setTitle("Student Registration");

        setSize(500,400);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        JPanel panel = new JPanel();

        JTextField studentNumber = new JTextField(15);

        JTextField fullName = new JTextField(15);

        JTextField course = new JTextField(15);

        JButton saveButton = new JButton("Save");

        StudentController controller =
                new StudentController();

        saveButton.addActionListener(e -> {

            controller.saveStudent(
                    studentNumber.getText(),
                    fullName.getText(),
                    course.getText()
            );

            JOptionPane.showMessageDialog(null,
                    "Student Saved!");
        });

        panel.add(new JLabel("Student Number"));
        panel.add(studentNumber);

        panel.add(new JLabel("Full Name"));
        panel.add(fullName);

        panel.add(new JLabel("Course"));
        panel.add(course);

        panel.add(saveButton);

        add(panel);
    }
}