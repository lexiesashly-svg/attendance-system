package view;

import javax.swing.*;

public class LoginView extends JFrame {

    public LoginView() {

        setTitle("Attendance System");

        setSize(400,300);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        JPanel panel = new JPanel();

        JLabel label = new JLabel("LOGIN FORM");

        JTextField username = new JTextField(15);

        JPasswordField password = new JPasswordField(15);

        JButton loginButton = new JButton("Login");

        panel.add(label);
        panel.add(username);
        panel.add(password);
        panel.add(loginButton);

        add(panel);
    }
}