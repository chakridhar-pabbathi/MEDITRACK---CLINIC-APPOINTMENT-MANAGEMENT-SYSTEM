package com.airtribe.meditrack.test;

import com.airtribe.meditrack.constants.Specialization;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.service.PatientService;
import com.airtribe.meditrack.util.Validator;

public class TestRunner {
    public static void main(String[] args) {
        System.out.println("Running Manual Tests...");

        testValidation();
        testDeepCopy();

        System.out.println("All tests finished.");
    }

    private static void testValidation() {
        System.out.println("\n[Test] Validation Logic");
        try {
            Validator.validateAge(150); // Should fail
            System.out.println("FAIL: Age validation failed to catch invalid age.");
        } catch (InvalidDataException e) {
            System.out.println("PASS: Caught invalid age: " + e.getMessage());
        }

        try {
            Validator.validateEmail("invalid-email"); // Should fail
            System.out.println("FAIL: Email validation failed to catch invalid email.");
        } catch (InvalidDataException e) {
            System.out.println("PASS: Caught invalid email: " + e.getMessage());
        }
    }

    private static void testDeepCopy() {
        System.out.println("\n[Test] Deep Copy (Patient)");
        try {
            PatientService ps = new PatientService();
            Patient p1 = ps.addPatient("John Doe", 30, "Male", "1234567890", "john@example.com");
            p1.addMedicalHistory("Flu");

            Patient p2 = p1.clone();

            System.out.println("Original History before change: " + p1.getMedicalHistory());
            System.out.println("Cloned History before change: " + p2.getMedicalHistory());

            p2.addMedicalHistory("Covid-19");

            System.out.println("Original History after change: " + p1.getMedicalHistory());
            System.out.println("Cloned History after change: " + p2.getMedicalHistory());

            if (p1.getMedicalHistory().size() == 1 && p2.getMedicalHistory().size() == 2) {
                System.out.println("PASS: Deep copy confirmed. Original list not affected by clone modification.");
            } else {
                System.out.println("FAIL: Deep copy failed.");
            }

        } catch (Exception e) {
            System.out.println("FAIL: Exception during deep copy test: " + e.getMessage());
        }
    }
}
