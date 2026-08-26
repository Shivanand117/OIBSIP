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

public class RegistrationFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    private JButton registerButton;
    private JButton backButton;

    public RegistrationFrame() {

        setTitle("Online Reservation System - Create Account");

        setSize(450, 300);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        // -------------------------
        // Title
        // -------------------------

        JLabel titleLabel =
                new JLabel(
                        "CREATE ACCOUNT",
                        JLabel.CENTER
                );

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 20)
        );

        add(titleLabel, BorderLayout.NORTH);

        // -------------------------
        // Form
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
        // Buttons
        // -------------------------

        JPanel buttonPanel =
                new JPanel(
                        new GridLayout(1, 2, 10, 10)
                );

        buttonPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        5, 40, 20, 40
                )
        );

        registerButton =
                new JButton("REGISTER");

        backButton =
                new JButton("BACK TO LOGIN");

        buttonPanel.add(registerButton);
        buttonPanel.add(backButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // -------------------------
        // Actions
        // -------------------------

        registerButton.addActionListener(
                e -> registerUser()
        );

        backButton.addActionListener(
                e -> backToLogin()
        );
    }

    private void registerUser() {

        String username =
                usernameField.getText().trim();

        String password =
                new String(
                        passwordField.getPassword()
                );

        // Validate empty fields

        if (username.isEmpty()
                || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Username and password are required."
            );

            return;
        }

        // Validate username

        if (!username.matches("[a-zA-Z0-9_]+")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Username can contain only letters, numbers and underscore."
            );

            return;
        }

        // Validate password length

        if (password.length() < 6) {

            JOptionPane.showMessageDialog(
                    this,
                    "Password must contain at least 6 characters."
            );

            return;
        }

        UserDAO userDAO =
                new UserDAO();

        boolean success =
                userDAO.registerUser(
                        username,
                        password
                );

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Account created successfully!"
            );

            dispose();

            LoginFrame loginFrame =
                    new LoginFrame();

            loginFrame.setVisible(true);

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Registration failed. Username may already exist."
            );
        }
    }

    private void backToLogin() {

        dispose();

        LoginFrame loginFrame =
                new LoginFrame();

        loginFrame.setVisible(true);
    }
}