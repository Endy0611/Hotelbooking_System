-- Hotel Booking Database Schema

CREATE DATABASE IF NOT EXISTS hotel_booking_db;
USE hotel_booking_db;

-- Table for rooms
        CREATE TABLE IF NOT EXISTS rooms (
            room_id INT PRIMARY KEY AUTO_INCREMENT,
            floor_number INT NOT NULL,
            room_number INT NOT NULL,
            room_type VARCHAR(50) DEFAULT 'Standard',
            price_per_night DECIMAL(10, 2) DEFAULT 100.00,
            status VARCHAR(20) DEFAULT 'Available',
            UNIQUE KEY unique_room (floor_number, room_number)
        );

-- Table for guests
CREATE TABLE IF NOT EXISTS guests (
    guest_id VARCHAR(20) PRIMARY KEY,
    guest_name VARCHAR(100) NOT NULL,
    phone_number VARCHAR(20),
    email VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Table for bookings
CREATE TABLE IF NOT EXISTS bookings (
    booking_id INT PRIMARY KEY AUTO_INCREMENT,
    guest_id VARCHAR(20) NOT NULL,
    room_id INT NOT NULL,
    session VARCHAR(20) NOT NULL,
    check_in_date DATE NOT NULL,
    check_out_date DATE,
    total_amount DECIMAL(10, 2),
    booking_status VARCHAR(20) DEFAULT 'Active',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (guest_id) REFERENCES guests(guest_id) ON DELETE CASCADE,
    FOREIGN KEY (room_id) REFERENCES rooms(room_id) ON DELETE CASCADE
);

-- Table for booking history
CREATE TABLE IF NOT EXISTS booking_history (
    history_id INT PRIMARY KEY AUTO_INCREMENT,
    action_type VARCHAR(50) NOT NULL,
    guest_name VARCHAR(100),
    guest_id VARCHAR(20),
    room_info VARCHAR(100),
    session VARCHAR(20),
    action_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    description TEXT
);

-- Insert sample rooms (3 floors, 5 rooms per floor)
INSERT INTO rooms (floor_number, room_number, room_type, price_per_night) VALUES
(0, 0, 'Standard', 25.00),
(0, 1, 'Standard', 25.00),
(0, 2, 'Deluxe', 50.00),
(0, 3, 'Deluxe', 50.00),
(0, 4, 'Suite', 100.00),
(1, 0, 'Standard', 25.00),
(1, 1, 'Standard', 25.00),
(1, 2, 'Deluxe', 50.00),
(1, 3, 'Deluxe', 50.00),
(1, 4, 'Suite', 100.00),
(2, 0, 'Standard', 25.00),
(2, 1, 'Standard', 25.00),
(2, 2, 'Deluxe', 50.00),
(2, 3, 'Deluxe', 50.00),
(2, 4, 'Suite', 100.00);
