
package hospital;

import java.sql.*;
import java.util.Scanner;

public class Patient {

	Scanner sc = Main.sc;

    // Add Patient
    public void addPatient() throws SQLException {

        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Gender: ");
        String gender = sc.nextLine();

        System.out.print("Enter Contact: ");
        String contact = sc.nextLine();

        String sql = "INSERT INTO Patient " +
            "(patient_name, age, gender, contact) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);
            ps.setString(4, contact);

            ps.executeUpdate();

            System.out.println("Patient Added Successfully!");
        }
    }

    // Display Patients
    public void displayPatients() throws SQLException {

        String sql = "SELECT * FROM Patient";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                System.out.println(
                    "ID: " + rs.getInt("patient_id") +
                    " | Name: " + rs.getString("patient_name") +
                    " | Age: " + rs.getInt("age") +
                    " | Gender: " + rs.getString("gender") +
                    " | Contact: " + rs.getString("contact")
                );
            }
        }
    }

    // Search Patient
    public void searchPatient() throws SQLException {

        System.out.print("Enter Patient ID: ");
        int id = Integer.parseInt(sc.nextLine());

        String sql = "SELECT * FROM Patient WHERE patient_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    System.out.println("Patient Name: " +
                        rs.getString("patient_name"));

                    System.out.println("Age: " +
                        rs.getInt("age"));

                    System.out.println("Contact: " +
                        rs.getString("contact"));

                } else {
                    System.out.println("Patient Not Found!");
                }
            }
        }
    }

    // Update Patient
    public void updatePatient() throws SQLException {

        System.out.print("Enter Patient ID: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("Enter New Contact: ");
        String contact = sc.nextLine();

        String sql = "UPDATE Patient SET contact = ? WHERE patient_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, contact);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Patient Updated Successfully!");
            } else {
                System.out.println("Patient Not Found!");
            }
        }
    }

    // Delete Patient
    public void deletePatient() throws SQLException {

        System.out.print("Enter Patient ID: ");
        int id = Integer.parseInt(sc.nextLine());

        String sql = "DELETE FROM Patient WHERE patient_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Patient Deleted Successfully!");
            } else {
                System.out.println("Patient Not Found!");
            }
        }
    }
}

