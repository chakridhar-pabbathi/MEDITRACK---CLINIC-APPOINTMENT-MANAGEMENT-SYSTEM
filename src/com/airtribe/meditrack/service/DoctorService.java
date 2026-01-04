package com.airtribe.meditrack.service;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.constants.Specialization;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.CSVUtil;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.IdGenerator;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

public class DoctorService {
    private final DataStore<Doctor> doctorStore;

    public DoctorService() {
        this.doctorStore = new DataStore<>();
    }

    public void addDoctor(String name, int age, String gender, String phone, String email,
            Specialization specialization, double fee, String availability) throws InvalidDataException {
        long id = IdGenerator.getInstance().generateDoctorId();
        Doctor doctor = new Doctor(id, name, age, gender, phone, email, specialization, fee, availability);
        doctorStore.add(id, doctor);
    }

    public List<Doctor> getAllDoctors() {
        return doctorStore.getAll();
    }

    public Doctor getDoctor(long id) { // Returns null if not found (optionally use Optional)
        return doctorStore.get(id).orElse(null);
    }

    public List<Doctor> searchDoctors(String query) {
        return doctorStore.getAll().stream()
                .filter(d -> d.matches(query) || d.getSpecialization().toString().equalsIgnoreCase(query))
                .collect(Collectors.toList());
    }

    // Java Streams Bonus: Filter by Specialization
    public List<Doctor> getDoctorsBySpecialization(Specialization spec) {
        return doctorStore.getAll().stream()
                .filter(d -> d.getSpecialization() == spec)
                .collect(Collectors.toList());
    }

    public void saveToFile() {
        List<String> lines = doctorStore.getAll().stream()
                .map(Doctor::toCSV)
                .collect(Collectors.toList());
        try {
            CSVUtil.writeLines(Constants.DOCTOR_FILE_PATH, lines);
            System.out.println("Doctors saved to " + Constants.DOCTOR_FILE_PATH);
        } catch (IOException e) {
            System.err.println("Error saving doctors: " + e.getMessage());
        }
    }

    public void loadFromFile() {
        try {
            List<String> lines = CSVUtil.readLines(Constants.DOCTOR_FILE_PATH);
            for (String line : lines) {
                try {
                    Doctor d = Doctor.fromCSV(line);
                    doctorStore.add(d.getId(), d);
                } catch (Exception e) {
                    System.err.println("Skipping invalid doctor record: " + line);
                }
            }
            System.out.println("Doctors loaded: " + doctorStore.getAll().size());
        } catch (IOException e) {
            System.out.println("No existing doctor data found.");
        }
    }
}
