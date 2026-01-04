package com.airtribe.meditrack;

import com.airtribe.meditrack.constants.Specialization;
import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.BillSummary;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.service.AppointmentService;
import com.airtribe.meditrack.service.DoctorService;
import com.airtribe.meditrack.service.PatientService;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final DoctorService doctorService = new DoctorService();
    private static final PatientService patientService = new PatientService();
    private static final AppointmentService appointmentService = new AppointmentService();
    private static final Scanner scanner = new Scanner(System.in);
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static void main(String[] args) {
        System.out.println("Welcome to MediTrack - Clinic Management System");

        // Load data if requested
        boolean loadData = false;
        for (String arg : args) {
            if (arg.equals("--loadData")) {
                loadData = true;
                break;
            }
        }

        if (loadData) {
            System.out.println("Loading data from files...");
            doctorService.loadFromFile();
            patientService.loadFromFile();
            appointmentService.loadFromFile();
        }

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine();
            try {
                switch (choice) {
                    case "1":
                        manageDoctors();
                        break;
                    case "2":
                        managePatients();
                        break;
                    case "3":
                        manageAppointments();
                        break;
                    case "4":
                        generateReports();
                        break; // Bonus D
                    case "5":
                        saveAndExit();
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Manage Doctors");
        System.out.println("2. Manage Patients");
        System.out.println("3. Manage Appointments");
        System.out.println("4. Reports (Analytics)");
        System.out.println("5. Save & Exit");
        System.out.print("Enter choice: ");
    }

    private static void manageDoctors() throws InvalidDataException {
        System.out.println("\n--- Manage Doctors ---");
        System.out.println("1. Add Doctor");
        System.out.println("2. List All Doctors");
        System.out.println("3. Search Doctor");
        System.out.print("Enter choice: ");
        String choice = scanner.nextLine();

        switch (choice) {
            case "1":
                System.out.print("Name: ");
                String name = scanner.nextLine();
                System.out.print("Age: ");
                int age = Integer.parseInt(scanner.nextLine());
                System.out.print("Gender: ");
                String gender = scanner.nextLine();
                System.out.print("Phone: ");
                String phone = scanner.nextLine();
                System.out.print("Email: ");
                String email = scanner.nextLine();
                System.out.print("Availability: ");
                String avail = scanner.nextLine();
                System.out.print("Consultation Fee: ");
                double fee = Double.parseDouble(scanner.nextLine());

                System.out.println("Specializations: ");
                for (Specialization s : Specialization.values()) {
                    System.out.print(s + " ");
                }
                System.out.print("\nEnter Specialization: ");
                Specialization spec = Specialization.valueOf(scanner.nextLine().toUpperCase());

                doctorService.addDoctor(name, age, gender, phone, email, spec, fee, avail);
                System.out.println("Doctor added successfully.");
                break;
            case "2":
                doctorService.getAllDoctors().forEach(System.out::println);
                break;
            case "3":
                System.out.print("Enter query (Name or Specialization): ");
                String query = scanner.nextLine();
                doctorService.searchDoctors(query).forEach(System.out::println);
                break;
        }
    }

    private static void managePatients() throws InvalidDataException {
        System.out.println("\n--- Manage Patients ---");
        System.out.println("1. Add Patient");
        System.out.println("2. List All Patients");
        System.out.println("3. Search Patient");
        System.out.println("4. View Patient Base & Cloned History (Deep Copy Demo)");
        System.out.print("Enter choice: ");
        String choice = scanner.nextLine();

        switch (choice) {
            case "1":
                System.out.print("Name: ");
                String name = scanner.nextLine();
                System.out.print("Age: ");
                int age = Integer.parseInt(scanner.nextLine());
                System.out.print("Gender: ");
                String gender = scanner.nextLine();
                System.out.print("Phone: ");
                String phone = scanner.nextLine();
                System.out.print("Email: ");
                String email = scanner.nextLine();

                Patient p = patientService.addPatient(name, age, gender, phone, email);
                System.out.print("Add medical history? (y/n): ");
                if (scanner.nextLine().equalsIgnoreCase("y")) {
                    System.out.print("Enter history entry: ");
                    p.addMedicalHistory(scanner.nextLine());
                }
                System.out.println("Patient added successfully.");
                break;
            case "2":
                patientService.getAllPatients().forEach(System.out::println);
                break;
            case "3":
                System.out.print("Enter query: ");
                String query = scanner.nextLine();
                patientService.searchPatients(query).forEach(System.out::println);
                break;
            case "4":
                System.out.print("Enter Patient ID to Clone: ");
                long id = Long.parseLong(scanner.nextLine());
                Patient original = patientService.getPatient(id);
                if (original != null) {
                    Patient cloned = original.clone();
                    System.out.println("Original: " + original);
                    System.out.println("Cloned: " + cloned);

                    System.out.println("Modifying Cloned History...");
                    cloned.addMedicalHistory("New Ailment (Cloned only)");

                    System.out.println("Original History: " + original.getMedicalHistory());
                    System.out.println("Cloned History: " + cloned.getMedicalHistory());
                } else {
                    System.out.println("Patient not found.");
                }
                break;
        }
    }

    private static void manageAppointments() throws Exception {
        System.out.println("\n--- Manage Appointments ---");
        System.out.println("1. Book Appointment");
        System.out.println("2. List All Appointments");
        System.out.println("3. Cancel Appointment");
        System.out.println("4. Generate Bill");
        System.out.print("Enter choice: ");
        String choice = scanner.nextLine();

        switch (choice) {
            case "1":
                System.out.print("Doctor ID: ");
                long docId = Long.parseLong(scanner.nextLine());
                System.out.print("Patient ID: ");
                long patId = Long.parseLong(scanner.nextLine());
                System.out.print("Date (yyyy-MM-dd HH:mm): ");
                LocalDateTime date = LocalDateTime.parse(scanner.nextLine(), DATE_FORMATTER);

                if (doctorService.getDoctor(docId) == null) {
                    System.out.println("Invalid Doctor ID");
                    return;
                }
                if (patientService.getPatient(patId) == null) {
                    System.out.println("Invalid Patient ID");
                    return;
                }

                appointmentService.bookAppointment(docId, patId, date);
                System.out.println("Appointment booked.");
                break;
            case "2":
                appointmentService.getAllAppointments().forEach(System.out::println);
                break;
            case "3":
                System.out.print("Appointment ID: ");
                appointmentService.cancelAppointment(Long.parseLong(scanner.nextLine()));
                System.out.println("Appointment cancelled.");
                break;
            case "4":
                System.out.print("Appointment ID: ");
                long appId = Long.parseLong(scanner.nextLine());
                Appointment appt = appointmentService.getAppointment(appId);
                Doctor doc = doctorService.getDoctor(appt.getDoctorId());
                Patient pat = patientService.getPatient(appt.getPatientId());

                BillSummary summary = appointmentService.generateBill(appId, doc.getConsultationFee(), pat.getName());
                System.out.println("--- BILL SUMMARY ---");
                System.out.println(summary);
                break;
        }
    }

    private static void generateReports() {
        System.out.println("\n--- Analytics Reports (Java Streams) ---");
        System.out.println("1. Doctors by Specialization");
        System.out.println("2. Total Patients Count");
        System.out.println("3. Appointments per Doctor");
        System.out.print("Enter choice: ");
        String choice = scanner.nextLine();

        switch (choice) {
            case "1":
                System.out.print("Enter Specialization: ");
                try {
                    Specialization s = Specialization.valueOf(scanner.nextLine().toUpperCase());
                    doctorService.getDoctorsBySpecialization(s).forEach(System.out::println);
                } catch (IllegalArgumentException e) {
                    System.out.println("Invalid Specialization.");
                }
                break;
            case "2":
                System.out.println("Total Patients: " + patientService.getAllPatients().stream().count());
                break;
            case "3":
                doctorService.getAllDoctors().forEach(d -> {
                    long count = appointmentService.getAppointmentsForDoctor(d.getId()).size();
                    System.out.println("Dr. " + d.getName() + ": " + count + " appointments");
                });
                break;
        }
    }

    private static void saveAndExit() {
        System.out.println("Saving data...");
        doctorService.saveToFile();
        patientService.saveToFile();
        appointmentService.saveToFile();
        System.out.println("Goodbye!");
    }
}
