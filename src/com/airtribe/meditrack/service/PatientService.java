package com.airtribe.meditrack.service;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.CSVUtil;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.IdGenerator;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

public class PatientService {
    private final DataStore<Patient> patientStore;

    public PatientService() {
        this.patientStore = new DataStore<>();
    }

    public Patient addPatient(String name, int age, String gender, String phone, String email)
            throws InvalidDataException {
        long id = IdGenerator.getInstance().generatePatientId();
        Patient patient = new Patient(id, name, age, gender, phone, email);
        patientStore.add(id, patient);
        return patient;
    }

    public Patient getPatient(long id) {
        return patientStore.get(id).orElse(null);
    }

    public List<Patient> getAllPatients() {
        return patientStore.getAll();
    }

    public List<Patient> searchPatients(String query) {
        return patientStore.getAll().stream()
                .filter(p -> p.matches(query))
                .collect(Collectors.toList());
    }

    // Demonstrate deep copy usage
    public Patient getPatientClone(long id) {
        Patient p = getPatient(id);
        if (p != null) {
            return p.clone();
        }
        return null;
    }

    public void saveToFile() {
        List<String> lines = patientStore.getAll().stream()
                .map(Patient::toCSV)
                .collect(Collectors.toList());
        try {
            CSVUtil.writeLines(Constants.PATIENT_FILE_PATH, lines);
            System.out.println("Patients saved to " + Constants.PATIENT_FILE_PATH);
        } catch (IOException e) {
            System.err.println("Error saving patients: " + e.getMessage());
        }
    }

    public void loadFromFile() {
        try {
            List<String> lines = CSVUtil.readLines(Constants.PATIENT_FILE_PATH);
            for (String line : lines) {
                try {
                    Patient p = Patient.fromCSV(line);
                    patientStore.add(p.getId(), p);
                } catch (Exception e) {
                    System.err.println("Skipping invalid patient record: " + line);
                }
            }
            System.out.println("Patients loaded: " + patientStore.getAll().size());
        } catch (IOException e) {
            System.out.println("No existing patient data found.");
        }
    }
}
