package hospital;

import java.sql.*;
import java.util.Scanner;

public class Billing {

    Scanner sc = Main.sc;

    // Generate Bill
    public void generateBill() throws SQLException {

        System.out.print("Enter Appointment ID: ");
        int appointmentId = Integer.parseInt(sc.nextLine());

        String checkSql =
            "SELECT d.consultation_fee, a.status " +
            "FROM Appointment a " +
            "JOIN Doctor d ON a.doctor_id = d.doctor_id " +
            "WHERE a.appointment_id = ?";

        double fee;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(checkSql)) {

            ps.setInt(1, appointmentId);

            try (ResultSet rs = ps.executeQuery()) {

                if (!rs.next()) {
                    System.out.println("Appointment Not Found!");
                    return;
                }

                if (!rs.getString("status").equals("BOOKED")) {
                    System.out.println("Cannot Generate Bill for Cancelled Appointment!");
                    return;
                }

                fee = rs.getDouble("consultation_fee");
            }
        }

        System.out.println("Consultation Fee: " + fee);

        System.out.print("Enter Medicine Charges: ");
        double medicine = Double.parseDouble(sc.nextLine());

        if (medicine < 0) {
            System.out.println("Invalid Medicine Charges!");
            return;
        }

        double total = fee + medicine;

        String sql = "INSERT INTO Billing " +
            "(appointment_id, consultation_fee, medicine_charges, total_amount) " +
            "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, appointmentId);
            ps.setDouble(2, fee);
            ps.setDouble(3, medicine);
            ps.setDouble(4, total);

            ps.executeUpdate();

            System.out.println("\nBill Generated Successfully!");
            System.out.println("Consultation Fee: " + fee);
            System.out.println("Medicine Charges: " + medicine);
            System.out.println("Total Amount: " + total);
        }
    }

    // Display Bills
    public void displayBills() throws SQLException {

        String sql = "SELECT b.bill_id, p.patient_name, " +
            "d.doctor_name, b.consultation_fee, " +
            "b.medicine_charges, b.total_amount " +
            "FROM Billing b " +
            "JOIN Appointment a ON b.appointment_id = a.appointment_id " +
            "JOIN Patient p ON a.patient_id = p.patient_id " +
            "JOIN Doctor d ON a.doctor_id = d.doctor_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                System.out.println(
                    "\nBill ID: " + rs.getInt("bill_id") +
                    "\nPatient: " + rs.getString("patient_name") +
                    "\nDoctor: " + rs.getString("doctor_name") +
                    "\nConsultation Fee: " + rs.getDouble("consultation_fee") +
                    "\nMedicine Charges: " + rs.getDouble("medicine_charges") +
                    "\nTotal Amount: " + rs.getDouble("total_amount")
                );
            }
        }
    }
}

