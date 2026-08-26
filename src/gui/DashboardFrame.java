package gui;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class DashboardFrame extends JFrame {

    private JButton bookButton;
    private JButton cancelButton;
    private JButton logoutButton;

    public DashboardFrame(String username) {

        setTitle("Online Reservation System - Dashboard");

        setSize(450, 350);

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
        // Welcome Message
        // -------------------------

        JLabel welcomeLabel =
                new JLabel(
                        "Welcome, " + username + "!",
                        JLabel.CENTER
                );

        welcomeLabel.setFont(
                new Font("Arial", Font.PLAIN, 16)
        );

        add(welcomeLabel, BorderLayout.CENTER);

        // -------------------------
        // Buttons
        // -------------------------

        JPanel buttonPanel =
                new JPanel(
                        new GridLayout(3, 1, 10, 10)
                );

        buttonPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        10, 80, 20, 80
                )
        );

        bookButton =
                new JButton("BOOK TICKET");

        cancelButton =
                new JButton("CANCEL TICKET");

        logoutButton =
                new JButton("LOGOUT");

        buttonPanel.add(bookButton);
        buttonPanel.add(cancelButton);
        buttonPanel.add(logoutButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // -------------------------
        // Button Actions
        // -------------------------

        bookButton.addActionListener(
                e -> openReservation()
        );

        cancelButton.addActionListener(
                e -> openCancellation()
        );

        logoutButton.addActionListener(
                e -> logout()
        );
    }

    private void openReservation() {

        ReservationFrame reservationFrame =
                new ReservationFrame();

        reservationFrame.setVisible(true);
    }

    private void openCancellation() {

        CancellationFrame cancellationFrame =
                new CancellationFrame();

        cancellationFrame.setVisible(true);
    }

    private void logout() {

        dispose();

        LoginFrame loginFrame =
                new LoginFrame();

        loginFrame.setVisible(true);
    }
}