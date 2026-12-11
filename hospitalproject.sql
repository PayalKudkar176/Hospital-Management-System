CREATE DATABASE Hospital_DB1;

USE Hospital_DB1;

-- Patient Table
CREATE TABLE Patient (
    patient_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_name VARCHAR(50),
    age INT,
    gender VARCHAR(10),
    contact VARCHAR(15)
);

-- Doctor Table
CREATE TABLE Doctor (
    doctor_id INT PRIMARY KEY AUTO_INCREMENT,
    doctor_name VARCHAR(50),
    specialization VARCHAR(50),
    contact VARCHAR(15),
    consultation_fee DECIMAL(10,2)
);

-- Appointment Table
CREATE TABLE Appointment (
    appointment_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_id INT,
    doctor_id INT,
    appointment_date DATE,
    status VARCHAR(20) DEFAULT 'BOOKED',

    FOREIGN KEY (patient_id)
    REFERENCES Patient(patient_id),

    FOREIGN KEY (doctor_id)
    REFERENCES Doctor(doctor_id)
);

-- Billing Table
CREATE TABLE Billing (
    bill_id INT PRIMARY KEY AUTO_INCREMENT,
    appointment_id INT UNIQUE,
    consultation_fee DECIMAL(10,2),
    medicine_charges DECIMAL(10,2),
    total_amount DECIMAL(10,2),

    FOREIGN KEY (appointment_id)
    REFERENCES Appointment(appointment_id)
);

-- Check all tables
SHOW TABLES;
