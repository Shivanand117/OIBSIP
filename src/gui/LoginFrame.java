package gui;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import dao.UserDAO;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    private JButton loginButton;
    private JButton registerButton;

    public LoginFrame() {

        setTitle("Online Reservation System - Login");

        setSize(450, 300);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        // -------------------------
        // Title
        // -------------------------

        JLabel titleLabel =
                new JLabel(
                        "ONLINE RESERVATION SYSTEM",
                        JLabel.CENTER
                );

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 20)
        );

        add(titleLabel, BorderLayout.NORTH);

        // -------------------------
        // Form Panel
        // -------------------------

        JPanel formPanel =
                new JPanel(
                        new GridLayout(2, 2, 10, 10)
                );

        formPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        20, 40, 10, 40
                )
        );

        JLabel usernameLabel =
                new JLabel("Username:");

        usernameField =
                new JTextField();

        JLabel passwordLabel =
                new JLabel("Password:");

        passwordField =
                new JPasswordField();

        formPanel.add(usernameLabel);
        formPanel.add(usernameField);

        formPanel.add(passwordLabel);
        formPanel.add(passwordField);

        add(formPanel, BorderLayout.CENTER);

        // -------------------------
        // Button Panel
        // -------------------------

        JPanel buttonPanel =
                new JPanel(
                        new GridLayout(1, 2, 10, 10)
                );

        loginButton =
                new JButton("LOGIN");

        registerButton =
                new JButton("CREATE ACCOUNT");

        buttonPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        5, 40, 20, 40
                )
        );

        buttonPanel.add(loginButton);
        buttonPanel.add(registerButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // -------------------------
        // Button Actions
        // -------------------------

        loginButton.addActionListener(
                e -> login()
        );

        registerButton.addActionListener(
                e -> openRegistration()
        );
    }

    private void login() {

        String username =
                usernameField.getText().trim();

        String password =
                new String(
                        passwordField.getPassword()
                );

        if (username.isEmpty()
                || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Username and password are required."
            );

            return;
        }

        UserDAO userDAO =
                new UserDAO();

        boolean valid =
                userDAO.validateUser(
                        username,
                        password
                );

        if (valid) {

            JOptionPane.showMessageDialog(
                    this,
                    "Login successful!"
            );

            dispose();

            DashboardFrame dashboard =
                    new DashboardFrame(username);

            dashboard.setVisible(true);

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid username or password."
            );
        }
    }

    private void openRegistration() {

        dispose();

        RegistrationFrame registrationFrame =
                new RegistrationFrame();

        registrationFrame.setVisible(true);
    }
}