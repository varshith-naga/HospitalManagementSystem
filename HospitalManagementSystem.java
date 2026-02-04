package HospitalManagementSystem;

import java.util.ArrayList;
import java.util.Scanner;

public class HospitalManagementSystem {

    static ArrayList<Patient> patients = new ArrayList<>();
    static ArrayList<Doctor> doctors = new ArrayList<>();
    static ArrayList<String> appointments = new ArrayList<>();

    static int patientIdCounter = 1;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Adding some doctors
        
        doctors.add(new Doctor(1, "Dr. Ramesh", "Cardiology"));
        doctors.add(new Doctor(2, "Dr. Suresh", "Neurology"));
        doctors.add(new Doctor(3, "Dr. Anitha", "Gynecology"));

        while (true) {
            System.out.println("\nHOSPITAL MANAGEMENT SYSTEM");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. View Doctors");
            System.out.println("4. Book Appointment");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> addPatient(scanner);
                case 2 -> viewPatients();
                case 3 -> viewDoctors();
                case 4 -> bookAppointment(scanner);
                case 5 -> {
                    System.out.println("Thank You!");
                    return;
                }
                default -> System.out.println("Invalid Choice");
            }
        }
    }

    // Add patient
    public static void addPatient(Scanner scanner) {
        System.out.print("Enter Patient Name: ");
        String name = scanner.next();
        System.out.print("Enter Age: ");
        int age = scanner.nextInt();
        System.out.print("Enter Gender: ");
        String gender = scanner.next();

        patients.add(new Patient(patientIdCounter++, name, age, gender));
        System.out.println("Patient Added Successfully");
    }

    // View patients
    public static void viewPatients() {
        System.out.println("\nPatients List");
        for (Patient p : patients) {
            System.out.println(
                    p.getId() + " | " + p.getName() + " | " +
                    p.getAge() + " | " + p.getGender()
            );
        }
    }

    // View doctors
    public static void viewDoctors() {
        System.out.println("\nDoctors List");
        for (Doctor d : doctors) {
            System.out.println(
                    d.getId() + " | " + d.getName() + " | " +
                    d.getSpecialization()
            );
        }
    }

    // Book appointment
    public static void bookAppointment(Scanner scanner) {
        System.out.print("Enter Patient ID: ");
        int patientId = scanner.nextInt();
        System.out.print("Enter Doctor ID: ");
        int doctorId = scanner.nextInt();

        Patient patient = findPatient(patientId);
        Doctor doctor = findDoctor(doctorId);

        if (patient != null && doctor != null) {
            appointments.add("Patient: " + patient.getName() +
                    " -> Doctor: " + doctor.getName());
            System.out.println("Appointment Booked Successfully");
        } else {
            System.out.println("Patient or Doctor not found");
        }
    }

    // Find patient
    public static Patient findPatient(int id) {
        for (Patient p : patients) {
            if (p.getId() == id)
                return p;
        }
        return null;
    }

    // Find doctor
    public static Doctor findDoctor(int id) {
        for (Doctor d : doctors) {
            if (d.getId() == id)
                return d;
        }
        return null;
    }
}

