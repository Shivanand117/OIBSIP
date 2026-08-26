package gui;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import dao.ReservationDAO;
import dao.TrainDAO;
import model.Reservation;
import model.Train;
import util.PNRGenerator;

public class ReservationFrame extends JFrame {

    private JTextField passengerNameField;
    private JTextField trainNumberField;
    private JTextField trainNameField;

    private JComboBox<String> classTypeComboBox;

    private JTextField journeyDateField;
    private JTextField sourceField;
    private JTextField destinationField;

    private JTextField departureTimeField;
    private JTextField arrivalTimeField;

    private JButton searchTrainButton;
    private JButton bookButton;
    private JButton clearButton;

    public ReservationFrame() {

        setTitle("Online Reservation System - Book Ticket");

        setSize(650, 600);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        // =====================================================
        // TITLE
        // =====================================================

        JLabel titleLabel =
                new JLabel(
                        "BOOK TRAIN TICKET",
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
        // MAIN FORM PANEL
        // =====================================================

        JPanel formPanel =
                new JPanel(
                        new GridLayout(11, 2, 10, 10)
                );

        formPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        15, 40, 15, 40
                )
        );

        // =====================================================
        // PASSENGER NAME
        // =====================================================

        JLabel passengerNameLabel =
                new JLabel("Passenger Name:");

        passengerNameField =
                new JTextField();

        formPanel.add(passengerNameLabel);
        formPanel.add(passengerNameField);

        // =====================================================
        // TRAIN NUMBER
        // =====================================================

        JLabel trainNumberLabel =
                new JLabel("Train Number:");

        trainNumberField =
                new JTextField();

        formPanel.add(trainNumberLabel);

        JPanel trainSearchPanel =
                new JPanel(
                        new BorderLayout(5, 0)
                );

        searchTrainButton =
                new JButton("SEARCH TRAIN");

        trainSearchPanel.add(
                trainNumberField,
                BorderLayout.CENTER
        );

        trainSearchPanel.add(
                searchTrainButton,
                BorderLayout.EAST
        );

        formPanel.add(trainSearchPanel);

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
        // DEPARTURE TIME
        // =====================================================

        JLabel departureTimeLabel =
                new JLabel("Departure Time:");

        departureTimeField =
                new JTextField();

        departureTimeField.setEditable(false);

        formPanel.add(departureTimeLabel);
        formPanel.add(departureTimeField);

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

        // =====================================================
        // EXPECTED ARRIVAL
        // =====================================================

        JLabel arrivalTimeLabel =
                new JLabel("Expected Arrival:");

        arrivalTimeField =
                new JTextField();

        arrivalTimeField.setEditable(false);

        formPanel.add(arrivalTimeLabel);
        formPanel.add(arrivalTimeField);

        // =====================================================
        // CLASS TYPE
        // =====================================================

        JLabel classTypeLabel =
                new JLabel("Class Type:");

        classTypeComboBox =
                new JComboBox<>(
                        new String[]{
                                "Sleeper",
                                "AC 3 Tier",
                                "AC 2 Tier",
                                "AC 1 Tier"
                        }
                );

        formPanel.add(classTypeLabel);
        formPanel.add(classTypeComboBox);

        // =====================================================
        // JOURNEY DATE
        // =====================================================

        JLabel journeyDateLabel =
                new JLabel(
                        "Journey Date (YYYY-MM-DD):"
                );

        journeyDateField =
                new JTextField();

        formPanel.add(journeyDateLabel);
        formPanel.add(journeyDateField);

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

        bookButton =
                new JButton("BOOK TICKET");

        // Booking disabled until a valid train is searched
        bookButton.setEnabled(false);

        buttonPanel.add(clearButton);
        buttonPanel.add(bookButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // =====================================================
        // BUTTON ACTIONS
        // =====================================================

        searchTrainButton.addActionListener(
                e -> searchTrain()
        );

        bookButton.addActionListener(
                e -> bookTicket()
        );

        clearButton.addActionListener(
                e -> clearForm()
        );
    }

    // =========================================================
    // SEARCH TRAIN
    // =========================================================

    private void searchTrain() {

        String trainNumberText =
                trainNumberField.getText().trim();

        if (trainNumberText.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter train number."
            );

            return;
        }

        int trainNumber;

        try {

            trainNumber =
                    Integer.parseInt(trainNumberText);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Train number must be numeric."
            );

            return;
        }

        TrainDAO trainDAO =
                new TrainDAO();

        Train train =
                trainDAO.getTrainByNumber(
                        trainNumber
                );

        if (train == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Train not found."
            );

            clearTrainDetails();

            return;
        }

        trainNameField.setText(
                train.getTrainName()
        );

        sourceField.setText(
                train.getSource()
        );

        destinationField.setText(
                train.getDestination()
        );

        departureTimeField.setText(
                train.getDepartureTime().toString()
        );

        arrivalTimeField.setText(
                train.getArrivalTime().toString()
        );

        // Enable booking after successful search
        bookButton.setEnabled(true);
    }

    // =========================================================
    // BOOK TICKET
    // =========================================================

    private void bookTicket() {

        String passengerName =
                passengerNameField.getText().trim();

        String trainNumberText =
                trainNumberField.getText().trim();

        String trainName =
                trainNameField.getText().trim();

        String classType =
                (String)
                classTypeComboBox.getSelectedItem();

        String journeyDateText =
                journeyDateField.getText().trim();

        String source =
                sourceField.getText().trim();

        String destination =
                destinationField.getText().trim();

        // Validate empty fields
        if (passengerName.isEmpty()
                || trainNumberText.isEmpty()
                || trainName.isEmpty()
                || journeyDateText.isEmpty()
                || source.isEmpty()
                || destination.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please search for a train and fill all required fields."
            );

            return;
        }

        // Validate passenger name
        if (!passengerName.matches(
                "[a-zA-Z ]+")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Passenger name must contain only letters."
            );

            return;
        }

        // Validate train number
        int trainNumber;

        try {

            trainNumber =
                    Integer.parseInt(
                            trainNumberText
                    );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Train number must be numeric."
            );

            return;
        }

        // Validate source and destination
        if (source.equalsIgnoreCase(
                destination)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Source and destination cannot be the same."
            );

            return;
        }

        // Validate journey date
        LocalDate journeyDate;

        try {

            journeyDate =
                    LocalDate.parse(
                            journeyDateText
                    );

        } catch (DateTimeParseException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid date. Use YYYY-MM-DD."
            );

            return;
        }

        // Prevent past date
        if (journeyDate.isBefore(
                LocalDate.now())) {

            JOptionPane.showMessageDialog(
                    this,
                    "Journey date cannot be in the past."
            );

            return;
        }

        // Generate unique PNR
        ReservationDAO reservationDAO =
                new ReservationDAO();

        long pnr;

        do {

            pnr =
                    PNRGenerator.generatePNR();

        } while (
                reservationDAO.pnrExists(pnr)
        );

        // Create Reservation object
        Reservation reservation =
                new Reservation(
                        pnr,
                        passengerName,
                        trainNumber,
                        trainName,
                        classType,
                        journeyDate,
                        source,
                        destination
                );

        // Save reservation
        boolean success =
                reservationDAO.saveReservation(
                        reservation
                );

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Booking Successful!\n\n"
                    + "PNR: " + pnr
                    + "\nPassenger: "
                    + passengerName
                    + "\nTrain: "
                    + trainName
                    + "\nFrom: "
                    + source
                    + "\nTo: "
                    + destination
                    + "\nJourney Date: "
                    + journeyDate
            );

            clearForm();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Booking failed. Please try again."
            );
        }
    }

    // =========================================================
    // CLEAR TRAIN DETAILS
    // =========================================================

    private void clearTrainDetails() {

        trainNameField.setText("");

        departureTimeField.setText("");

        arrivalTimeField.setText("");

        sourceField.setText("");

        destinationField.setText("");

        // Disable booking until another valid train is searched
        bookButton.setEnabled(false);
    }

    // =========================================================
    // CLEAR FORM
    // =========================================================

    private void clearForm() {

        passengerNameField.setText("");

        trainNumberField.setText("");

        journeyDateField.setText("");

        classTypeComboBox.setSelectedIndex(0);

        clearTrainDetails();
    }
}