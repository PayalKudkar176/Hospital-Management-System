package hospital;

import java.sql.*;
import java.util.Scanner;

public class Doctor {

	Scanner sc = Main.sc;

    // Add Doctor
    public void addDoctor() throws SQLException {

        System.out.print("Enter Doctor Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Specialization: ");
        String specialization = sc.nextLine();

        System.out.print("Enter Contact: ");
        String contact = sc.nextLine();

        System.out.print("Enter Consultation Fee: ");
        double fee = Double.parseDouble(sc.nextLine());

        String sql = "INSERT INTO Doctor " +
            "(doctor_name, specialization, contact, consultation_fee) " +
            "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, specialization);
            ps.setString(3, contact);
            ps.setDouble(4, fee);

            ps.executeUpdate();

            System.out.println("Doctor Added Successfully!");
        }
    }

    // Display Doctors
    public void displayDoctors() throws SQLException {

        String sql = "SELECT * FROM Doctor";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                System.out.println(
                    "ID: " + rs.getInt("doctor_id") +
                    " | Name: " + rs.getString("doctor_name") +
                    " | Specialization: " + rs.getString("specialization") +
                    " | Contact: " + rs.getString("contact") +
                    " | Fee: " + rs.getDouble("consultation_fee")
                );
            }
        }
    }

    // Search Doctor by Specialization
    public void searchDoctor() throws SQLException {

        System.out.print("Enter Specialization: ");
        String specialization = sc.nextLine();

        String sql = "SELECT * FROM Doctor WHERE specialization = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, specialization);

            try (ResultSet rs = ps.executeQuery()) {

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    System.out.println(
                        "Doctor ID: " + rs.getInt("doctor_id") +
                        " | Name: " + rs.getString("doctor_name") +
                        " | Fee: " + rs.getDouble("consultation_fee")
                    );
                }

                if (!found) {
                    System.out.println("No Doctor Found!");
                }
            }
        }
    }

    // Update Doctor
    public void updateDoctor() throws SQLException {

        System.out.print("Enter Doctor ID: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("Enter New Contact: ");
        String contact = sc.nextLine();

        System.out.print("Enter New Consultation Fee: ");
        double fee = Double.parseDouble(sc.nextLine());

        String sql = "UPDATE Doctor SET contact = ?, " +
            "consultation_fee = ? WHERE doctor_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, contact);
            ps.setDouble(2, fee);
            ps.setInt(3, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Doctor Updated Successfully!");
            } else {
                System.out.println("Doctor Not Found!");
            }
        }
    }

    // Delete Doctor
    public void deleteDoctor() throws SQLException {

        System.out.print("Enter Doctor ID: ");
        int id = Integer.parseInt(sc.nextLine());

        String sql = "DELETE FROM Doctor WHERE doctor_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Doctor Deleted Successfully!");
            } else {
                System.out.println("Doctor Not Found!");
            }
        }
    }
}

