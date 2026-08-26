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
import javax.swing.JTextField;

import dao.ReservationDAO;
import model.Reservation;

public class CancellationFrame extends JFrame {

    private JTextField pnrField;

    private JTextField passengerField;
    private JTextField trainNumberField;
    private JTextField trainNameField;
    private JTextField classTypeField;
    private JTextField journeyDateField;
    private JTextField sourceField;
    private JTextField destinationField;

    private JButton fetchButton;
    private JButton cancelButton;
    private JButton clearButton;

    private Reservation currentReservation;

    public CancellationFrame() {

        setTitle("Online Reservation System - Cancel Ticket");

        setSize(600, 550);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        // =====================================================
        // TITLE
        // =====================================================

        JLabel titleLabel =
                new JLabel(
                        "CANCEL TRAIN TICKET",
                        JLabel.CENTER
                );

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 22)
        );

        titleLabel.setBorder(
                BorderFactory.createEmptyBorder(
                        15, 10, 10, 10
                )
        );

        add(titleLabel, BorderLayout.NORTH);

        // =====================================================
        // MAIN FORM
        // =====================================================

        JPanel formPanel =
                new JPanel(
                        new GridLayout(9, 2, 10, 10)
                );

        formPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        15, 40, 15, 40
                )
        );

        // =====================================================
        // PNR
        // =====================================================

        JLabel pnrLabel =
                new JLabel("PNR Number:");

        pnrField =
                new JTextField();

        formPanel.add(pnrLabel);
        formPanel.add(pnrField);

        // =====================================================
        // FETCH BUTTON
        // =====================================================

        JLabel fetchLabel =
                new JLabel();

        fetchButton =
                new JButton("FETCH BOOKING");

        formPanel.add(fetchLabel);
        formPanel.add(fetchButton);

        // =====================================================
        // PASSENGER
        // =====================================================

        JLabel passengerLabel =
                new JLabel("Passenger Name:");

        passengerField =
                new JTextField();

        passengerField.setEditable(false);

        formPanel.add(passengerLabel);
        formPanel.add(passengerField);

        // =====================================================
        // TRAIN NUMBER
        // =====================================================

        JLabel trainNumberLabel =
                new JLabel("Train Number:");

        trainNumberField =
                new JTextField();

        trainNumberField.setEditable(false);

        formPanel.add(trainNumberLabel);
        formPanel.add(trainNumberField);

        // =====================================================
        // TRAIN NAME
        // =====================================================

        JLabel trainNameLabel =
                new JLabel("Train Name:");

        trainNameField =
                new JTextField();

        trainNameField.setEditable(false);

        formPanel.add(trainNameLabel);
        formPanel.add(trainNameField);

        // =====================================================
        // CLASS TYPE
        // =====================================================

        JLabel classTypeLabel =
                new JLabel("Class Type:");

        classTypeField =
                new JTextField();

        classTypeField.setEditable(false);

        formPanel.add(classTypeLabel);
        formPanel.add(classTypeField);

        // =====================================================
        // JOURNEY DATE
        // =====================================================

        JLabel journeyDateLabel =
                new JLabel("Journey Date:");

        journeyDateField =
                new JTextField();

        journeyDateField.setEditable(false);

        formPanel.add(journeyDateLabel);
        formPanel.add(journeyDateField);

        // =====================================================
        // SOURCE
        // =====================================================

        JLabel sourceLabel =
                new JLabel("Source:");

        sourceField =
                new JTextField();

        sourceField.setEditable(false);

        formPanel.add(sourceLabel);
        formPanel.add(sourceField);

        // =====================================================
        // DESTINATION
        // =====================================================

        JLabel destinationLabel =
                new JLabel("Destination:");

        destinationField =
                new JTextField();

        destinationField.setEditable(false);

        formPanel.add(destinationLabel);
        formPanel.add(destinationField);

        add(formPanel, BorderLayout.CENTER);

        // =====================================================
        // BUTTON PANEL
        // =====================================================

        JPanel buttonPanel =
                new JPanel(
                        new GridLayout(1, 2, 15, 10)
                );

        buttonPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        5, 100, 20, 100
                )
        );

        clearButton =
                new JButton("CLEAR");

        cancelButton =
                new JButton("CANCEL TICKET");

        // Disable cancellation until a valid PNR is fetched
        cancelButton.setEnabled(false);

        buttonPanel.add(clearButton);
        buttonPanel.add(cancelButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // =====================================================
        // BUTTON ACTIONS
        // =====================================================

        fetchButton.addActionListener(
                e -> fetchBooking()
        );

        cancelButton.addActionListener(
                e -> cancelTicket()
        );

        clearButton.addActionListener(
                e -> clearForm()
        );
    }

    // =========================================================
    // FETCH BOOKING
    // =========================================================

    private void fetchBooking() {

        String pnrText =
                pnrField.getText().trim();

        if (pnrText.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter PNR number."
            );

            return;
        }

        long pnr;

        try {

            pnr =
                    Long.parseLong(pnrText);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "PNR must be numeric."
            );

            return;
        }

        ReservationDAO reservationDAO =
                new ReservationDAO();

        currentReservation =
                reservationDAO.getReservationByPNR(
                        pnr
                );

        if (currentReservation == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Reservation not found."
            );

            clearBookingDetails();

            return;
        }

        passengerField.setText(
                currentReservation.getPassengerName()
        );

        trainNumberField.setText(
                String.valueOf(
                        currentReservation.getTrainNumber()
                )
        );

        trainNameField.setText(
                currentReservation.getTrainName()
        );

        classTypeField.setText(
                currentReservation.getClassType()
        );

        journeyDateField.setText(
                currentReservation
                        .getJourneyDate()
                        .toString()
        );

        sourceField.setText(
                currentReservation.getSource()
        );

        destinationField.setText(
                currentReservation.getDestination()
        );

        // Enable cancellation after successful fetch
        cancelButton.setEnabled(true);
    }

    // =========================================================
    // CANCEL TICKET
    // =========================================================

    private void cancelTicket() {

        if (currentReservation == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fetch a reservation first."
            );

            return;
        }

        int choice =
                JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to cancel this ticket?",
                        "Confirm Cancellation",
                        JOptionPane.YES_NO_OPTION
                );

        if (choice != JOptionPane.YES_OPTION) {

            return;
        }

        ReservationDAO reservationDAO =
                new ReservationDAO();

        boolean cancelled =
                reservationDAO.cancelReservation(
                        currentReservation.getPnr()
                );

        if (cancelled) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ticket cancelled successfully."
            );

            clearForm();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Cancellation failed."
            );
        }
    }

    // =========================================================
    // CLEAR BOOKING DETAILS
    // =========================================================

    private void clearBookingDetails() {

        currentReservation = null;

        passengerField.setText("");

        trainNumberField.setText("");

        trainNameField.setText("");

        classTypeField.setText("");

        journeyDateField.setText("");

        sourceField.setText("");

        destinationField.setText("");

        cancelButton.setEnabled(false);
    }

    // =========================================================
    // CLEAR FORM
    // =========================================================

    private void clearForm() {

        pnrField.setText("");

        clearBookingDetails();
    }
}