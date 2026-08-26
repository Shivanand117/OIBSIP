-- ============================================================
-- Online Reservation System
-- Database Setup Script
-- ============================================================

CREATE DATABASE IF NOT EXISTS online_reservation;

USE online_reservation;

-- ============================================================
-- USERS TABLE
-- ============================================================

CREATE TABLE IF NOT EXISTS users (
    id INT NOT NULL AUTO_INCREMENT,
    username VARCHAR(45) NOT NULL,
    password VARCHAR(100) NOT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY username_UNIQUE (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ============================================================
-- TRAINS TABLE
-- ============================================================

CREATE TABLE IF NOT EXISTS trains (
    train_number INT NOT NULL,
    train_name VARCHAR(45) NOT NULL,
    source VARCHAR(45) NOT NULL,
    destination VARCHAR(45) NOT NULL,
    departure_time TIME NULL,
    arrival_time TIME NULL,
    PRIMARY KEY (train_number)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ============================================================
-- RESERVATIONS TABLE
-- ============================================================

CREATE TABLE IF NOT EXISTS reservations (
    pnr BIGINT NOT NULL,
    passenger_name VARCHAR(45) NOT NULL,
    train_number INT NOT NULL,
    train_name VARCHAR(45) NOT NULL,
    class_type VARCHAR(45) NOT NULL,
    journey_date DATE NOT NULL,
    source VARCHAR(45) NOT NULL,
    destination VARCHAR(45) NOT NULL,
    PRIMARY KEY (pnr),
    KEY fk_reservation_train_idx (train_number),
    CONSTRAINT fk_reservation_train
        FOREIGN KEY (train_number)
        REFERENCES trains (train_number)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ============================================================
-- SAMPLE USER
-- ============================================================

INSERT IGNORE INTO users (username, password)
VALUES ('admin', 'admin123');

-- ============================================================
-- TRAIN DATA
-- NOTE:
-- The timings below are project/demo timings used in this
-- application. They are not claimed to be current railway
-- schedules.
-- ============================================================

INSERT IGNORE INTO trains
(train_number, train_name, source, destination, departure_time, arrival_time)
VALUES
(12007, 'Shatabdi Express', 'Bengaluru', 'Chennai', '06:00:00', '11:00:00'),
(12627, 'Karnataka Express', 'Bengaluru', 'New Delhi', '19:20:00', '10:30:00'),
(16515, 'Karwar Express', 'Bengaluru', 'Karwar', '07:00:00', '15:30:00'),
(16526, 'Kanyakumari Express', 'Bengaluru', 'Kanyakumari', '20:00:00', '09:30:00'),
(16535, 'Gol Gumbaz Express', 'Bengaluru', 'Vijayapura', '06:00:00', '13:30:00'),
(16589, 'Rani Chennamma Express', 'Bengaluru', 'Belagavi', '09:00:00', '16:30:00'),
(22691, 'Rajdhani Express', 'Bengaluru', 'New Delhi', '20:00:00', '10:30:00');

-- ============================================================
-- VERIFICATION QUERIES
-- ============================================================

SELECT * FROM users;

SELECT
    train_number,
    train_name,
    source,
    destination,
    departure_time,
    arrival_time
FROM trains
ORDER BY train_number;

SELECT * FROM reservations;
