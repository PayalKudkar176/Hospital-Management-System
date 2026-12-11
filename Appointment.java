package hospital;

import java.sql.*;
import java.util.Scanner;

public class Appointment {

	Scanner sc = Main.sc;

    // Book Appointment
    public void bookAppointment() throws SQLException {

        System.out.print("Enter Patient ID: ");
        int patientId = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Doctor ID: ");
        int doctorId = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Appointment Date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        String sql = "INSERT INTO Appointment " +
            "(patient_id, doctor_id, appointment_date) " +
            "VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, patientId);
            ps.setInt(2, doctorId);
            ps.setDate(3, Date.valueOf(date));

            ps.executeUpdate();

            System.out.println("Appointment Booked Successfully!");
        }
    }

    // Display Appointments
    public void displayAppointments() throws SQLException {

        String sql = "SELECT a.appointment_id, p.patient_name, " +
            "d.doctor_name, a.appointment_date, a.status " +
            "FROM Appointment a " +
            "INNER JOIN Patient p ON a.patient_id = p.patient_id " +
            "INNER JOIN Doctor d ON a.doctor_id = d.doctor_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                System.out.println(
                    "Appointment ID: " + rs.getInt("appointment_id") +
                    " | Patient: " + rs.getString("patient_name") +
                    " | Doctor: " + rs.getString("doctor_name") +
                    " | Date: " + rs.getDate("appointment_date") +
                    " | Status: " + rs.getString("status")
                );
            }
        }
    }

    // Update Appointment
    public void updateAppointment() throws SQLException {

        System.out.print("Enter Appointment ID: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("Enter New Doctor ID: ");
        int doctorId = Integer.parseInt(sc.nextLine());

        System.out.print("Enter New Appointment Date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        String sql = "UPDATE Appointment SET doctor_id = ?, " +
            "appointment_date = ? " +
            "WHERE appointment_id = ? AND status = 'BOOKED'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, doctorId);
            ps.setDate(2, Date.valueOf(date));
            ps.setInt(3, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Appointment Updated Successfully!");
            } else {
                System.out.println("Appointment Not Found or Already Cancelled!");
            }
        }
    }

    // Cancel Appointment
    public void cancelAppointment() throws SQLException {

        System.out.print("Enter Appointment ID: ");
        int id = Integer.parseInt(sc.nextLine());

        String sql = "UPDATE Appointment SET status = 'CANCELLED' " +
            "WHERE appointment_id = ? AND status = 'BOOKED'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Appointment Cancelled Successfully!");
            } else {
                System.out.println("Appointment Not Found or Already Cancelled!");
            }
        }
    }
}
