package hospital;

import java.util.Scanner;

public class Main {

    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        Patient patient = new Patient();
        Doctor doctor = new Doctor();
        Appointment appointment = new Appointment();
        Billing billing = new Billing();

        try {

            DBConnection.getConnection().close();

            System.out.println("================================");
            System.out.println(" HOSPITAL MANAGEMENT SYSTEM");
            System.out.println("================================");

            int choice;

            do {

                System.out.println("\n===== MAIN MENU =====");
                System.out.println("1. Patient Management");
                System.out.println("2. Doctor Management");
                System.out.println("3. Appointment Management");
                System.out.println("4. Billing Management");
                System.out.println("0. Exit");

                System.out.print("Enter Your Choice: ");
                choice = Integer.parseInt(sc.nextLine());

                try {

                    switch (choice) {

                        case 1:

                            int p;

                            do {
                                System.out.println("\n--- PATIENT MANAGEMENT ---");
                                System.out.println("1. Add Patient");
                                System.out.println("2. Display Patients");
                                System.out.println("3. Search Patient");
                                System.out.println("4. Update Patient");
                                System.out.println("5. Delete Patient");
                                System.out.println("0. Back");

                                System.out.print("Enter Choice: ");
                                p = Integer.parseInt(sc.nextLine());

                                switch (p) {
                                    case 1:
                                        patient.addPatient();
                                        break;

                                    case 2:
                                        patient.displayPatients();
                                        break;

                                    case 3:
                                        patient.searchPatient();
                                        break;

                                    case 4:
                                        patient.updatePatient();
                                        break;

                                    case 5:
                                        patient.deletePatient();
                                        break;

                                    case 0:
                                        break;

                                    default:
                                        System.out.println("Invalid Choice!");
                                }

                            } while (p != 0);

                            break;

                        case 2:

                            int d;

                            do {
                                System.out.println("\n--- DOCTOR MANAGEMENT ---");
                                System.out.println("1. Add Doctor");
                                System.out.println("2. Display Doctors");
                                System.out.println("3. Search by Specialization");
                                System.out.println("4. Update Doctor");
                                System.out.println("5. Delete Doctor");
                                System.out.println("0. Back");

                                System.out.print("Enter Choice: ");
                                d = Integer.parseInt(sc.nextLine());

                                switch (d) {
                                    case 1:
                                        doctor.addDoctor();
                                        break;

                                    case 2:
                                        doctor.displayDoctors();
                                        break;

                                    case 3:
                                        doctor.searchDoctor();
                                        break;

                                    case 4:
                                        doctor.updateDoctor();
                                        break;

                                    case 5:
                                        doctor.deleteDoctor();
                                        break;

                                    case 0:
                                        break;

                                    default:
                                        System.out.println("Invalid Choice!");
                                }

                            } while (d != 0);

                            break;

                        case 3:

                            int a;

                            do {
                                System.out.println("\n--- APPOINTMENT MANAGEMENT ---");
                                System.out.println("1. Book Appointment");
                                System.out.println("2. Display Appointments");
                                System.out.println("3. Update Appointment");
                                System.out.println("4. Cancel Appointment");
                                System.out.println("0. Back");

                                System.out.print("Enter Choice: ");
                                a = Integer.parseInt(sc.nextLine());

                                switch (a) {
                                    case 1:
                                        appointment.bookAppointment();
                                        break;

                                    case 2:
                                        appointment.displayAppointments();
                                        break;

                                    case 3:
                                        appointment.updateAppointment();
                                        break;

                                    case 4:
                                        appointment.cancelAppointment();
                                        break;

                                    case 0:
                                        break;

                                    default:
                                        System.out.println("Invalid Choice!");
                                }

                            } while (a != 0);

                            break;

                        case 4:

                            int b;

                            do {
                                System.out.println("\n--- BILLING MANAGEMENT ---");
                                System.out.println("1. Generate Bill");
                                System.out.println("2. Display Bills");
                                System.out.println("0. Back");

                                System.out.print("Enter Choice: ");
                                b = Integer.parseInt(sc.nextLine());

                                switch (b) {
                                    case 1:
                                        billing.generateBill();
                                        break;

                                    case 2:
                                        billing.displayBills();
                                        break;

                                    case 0:
                                        break;

                                    default:
                                        System.out.println("Invalid Choice!");
                                }

                            } while (b != 0);

                            break;

                        case 0:
                            System.out.println("Thank You!");
                            break;

                        default:
                            System.out.println("Invalid Choice!");
                    }

                } catch (Exception e) {

                    System.out.println("Operation Error: " + e.getMessage());
                }

            } while (choice != 0);

        } catch (Exception e) {

            System.out.println("Database Error: " + e.getMessage());

        } finally {
            sc.close();
        }
    }
}
